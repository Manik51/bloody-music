package app.bbmplay.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import app.bbmplay.*
import app.bbmplay.data.*
import kotlinx.coroutines.flow.*
import kotlin.math.hypot

/** Three ambient lights that melt into the page (album-art reflection + neon crimson/blue/emerald aura). */
@Immutable data class Wash(val ground: Color, val first: Color, val second: Color, val third: Color = second) {
    /** The colour at a point of the page. */
    fun at(x: Float, y: Float): Color = lerp(lerp(lerp(ground, first, fall(hypot(x - A.x, y - A.y) / RA)), second, fall(hypot(x - B.x, y - B.y) / RB)), third, fall(hypot(x - C.x, y - C.y) / RC))
    fun DrawScope.paint() { val w = size.width; drawRect(ground); light(first, A * w, RA * w); light(second, B * w, RB * w); light(third, C * w, RC * w) }
    private fun DrawScope.light(c: Color, at: Offset, r: Float) = drawRect(Brush.radialGradient(*Steps.map { (d, a) -> d to c.copy(a) }.toTypedArray(), center = at, radius = r))
    /** The rim of the page, for what stands above it. */
    fun rim() = Brush.horizontalGradient((0..12).map { at(it / 12f, 0f) })
    private fun fall(d: Float): Float { for (i in 1 until Steps.size) if (d <= Steps[i].first) { val (a, x) = Steps[i - 1]; val (b, y) = Steps[i]; return x + (y - x) * (d - a) / (b - a) }; return 0f }
    companion object { private val A = Offset(0.24f, -0.06f); private const val RA = 0.80f; private val B = Offset(1.02f, 0.02f); private const val RB = 0.62f; private val C = Offset(0.14f, 0.38f); private const val RC = 0.56f
        private val Steps = listOf(0f to 1f, 0.25f to 0.80f, 0.5f to 0.46f, 0.75f to 0.16f, 0.9f to 0.04f, 1f to 0f) } }

/** As much of a colour as the page can take: whatever is written there stays easy to read, in every theme. */
fun washed(p: Paint, c: Color, most: Float): Color { var a = most; while (a > 0.02f) { val x = lerp(p.ground, c, a); if (contrast(p.text, x) >= 7f && contrast(p.soft, x) >= 4.5f && contrast(p.faint, x) >= 3.2f && contrast(p.accent, x) >= 3.2f) return x; a -= 0.03f }; return p.ground }

fun washOf(p: Paint, a: Color, b: Color, c: Color = b): Wash = if (p.pure) Wash(p.ground, p.ground, p.ground, p.ground) else Wash(p.ground, washed(p, a, if (p.dark) 0.74f else 0.48f), washed(p, b, if (p.dark) 0.62f else 0.38f), washed(p, c, if (p.dark) 0.48f else 0.30f))
/** A chosen accent brings a neighbour along, so that the page is not of one tone. */
private fun beside(c: Color): Color { val (h, s, l) = hsl(c); return Color.hsl((h + 32f) % 360f, s.coerceIn(0f, 1f), (l * 0.9f).coerceIn(0f, 1f)) }

/** The ground of the large screens: album-art reflection blended with neon blue/emerald depth, or blood + neon blue + deep emerald when idle. */
@Composable internal fun WashGround(modifier: Modifier = Modifier) { val app = LocalApp.current; val p = paint; val q by app.player.queue.collectAsState()
    val (accent, last) = remember { app.library.data.map { it.settings.accent to it.recent.firstOrNull()?.art }.distinctUntilChanged() }.collectAsState(app.library.data.value.let { it.settings.accent to it.recent.firstOrNull()?.art }).value
    val tones = rememberTones(if (accent == null) q.current?.art ?: last else null)
    // Until the next picture has been looked at, the colours of the one before stay.
    val kept = remember { mutableStateOf<Tones?>(null) }; if (tones != null) SideEffect { kept.value = tones }; val t = tones ?: kept.value
    val to = remember(p, accent, t) {
        val neonBlue = Color(0xFF00B0FF); val neonEmerald = Color(0xFF00C853)
        if (accent != null) Color(accent).let { washOf(p, it, beside(it), neonEmerald) }
        else if (t != null) washOf(p, t.glow, t.second, lerp(t.accent, neonBlue, 0.35f))
        else washOf(p, Color(0xFFD32F2F), neonBlue, neonEmerald)
    }
    val way: AnimationSpec<Color> = if (app.light || LocalStill.current) snap() else tween(700); val first by animateColorAsState(to.first, way, label = "wash"); val second by animateColorAsState(to.second, way, label = "wash2"); val third by animateColorAsState(to.third, way, label = "wash3"); val w = Wash(p.ground, first, second, third)
    if (LocalForm.current == Form.Desk) SideEffect { Chrome.wash = w }
    val light: DrawScope.() -> Unit = { with(w) { paint() } }
    if (p.pure) Box(modifier.fillMaxSize().background(Color.Black)) else if (LocalForm.current == Form.Desk) Box(modifier.fillMaxSize().once(3, light)) else Canvas(modifier.fillMaxSize().thrift()) { light() } }

/** The place one is at, filled with the accent and lit from above. */
@Composable internal fun Modifier.litPill(shape: Shape): Modifier { val p = paint; return background(p.accent, shape).background(Brush.verticalGradient(listOf(Color.White.copy(.16f), Color.Transparent)), shape) }

/** A large picture with its name on it. */
@Composable internal fun PosterTile(c: Card, w: Dp, modifier: Modifier = Modifier) { val app = LocalApp.current; val menu = LocalMenu.current; val sh = RoundedCornerShape(22.dp); val tv = LocalForm.current == Form.Tv
    Box(modifier.padding(vertical = 7.dp).width(w).aspectRatio(if (tv) 0.94f else 0.82f).tap(sh, grow = 1.05f, hold = { menu(Menu.ForCard(c)) }) { app.open(c) }.semantics { contentDescription = c.title }) {
        Art(c.art, Modifier.fillMaxSize(), sh, 640)
        CoverVeil(c.art, sh, 0.54f)
        Column(Modifier.align(Alignment.BottomStart).padding(horizontal = 14.dp, vertical = 12.dp)) { T(c.title, Type.item.copy(fontSize = if (tv) 16.sp else 16.5.sp, lineHeight = 21.sp, fontWeight = FontWeight.Bold), color = Color.White, lines = 2)
            val sub = c.subtitle.removePrefix("Album • ").removePrefix("Playlist • "); if (sub.isNotEmpty()) T(sub, Type.small.copy(fontSize = 13.sp), color = Color.White.copy(.84f)) } } }
