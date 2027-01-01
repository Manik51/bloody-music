; ISCC /DVersion=1.0.6 /DApp=folder /DCpu=x64|arm64 /DName=file-name /O<out> bloody-music.iss
[Setup]
AppId={{B5E0B6E4-7C1D-4F43-9A35-5D0C6E1B91A7}
AppName=Bloody Music
AppVersion={#Version}
AppVerName=Bloody Music {#Version}
AppPublisher=Manik51
AppPublisherURL=https://github.com/Manik51/bloody-music
VersionInfoVersion={#Version}
DefaultDirName={autopf}\Bloody Music
DisableProgramGroupPage=yes
DisableDirPage=auto
; No administrator needed: it installs for the person who runs it.
PrivilegesRequired=lowest
MinVersion=10.0.17763
#if Cpu == "arm64"
ArchitecturesAllowed=arm64
ArchitecturesInstallIn64BitMode=arm64
#else
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
#endif
UninstallDisplayIcon={app}\Bloody Music.exe
UninstallDisplayName=Bloody Music
SetupIconFile=..\desktop\icons\bloody-music.ico
WizardStyle=modern
Compression=lzma2/ultra64
SolidCompression=yes
CloseApplications=force
OutputBaseFilename={#Name}
LicenseFile=..\LICENSE

[Tasks]
Name: desktopicon; Description: "Put Bloody Music on the desktop"

[InstallDelete]
; libraries of an older version must not stay beside the new ones
Type: filesandordirs; Name: "{app}\app"
Type: filesandordirs; Name: "{app}\runtime"

[Files]
Source: "{#App}\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs

[Icons]
Name: "{autoprograms}\Bloody Music"; Filename: "{app}\Bloody Music.exe"; AppUserModelID: "manik51.bloodymusic"
Name: "{autodesktop}\Bloody Music"; Filename: "{app}\Bloody Music.exe"; AppUserModelID: "manik51.bloodymusic"; Tasks: desktopicon

[Run]
Filename: "{app}\Bloody Music.exe"; Description: "Open Bloody Music"; Flags: nowait postinstall skipifsilent
; an update from inside the app opens it again
Filename: "{app}\Bloody Music.exe"; Flags: nowait; Check: Relaunch

[UninstallDelete]
Type: files; Name: "{app}\crash-*.txt"

[UninstallRun]
; the app may still be playing in the tray
Filename: "{sys}\taskkill.exe"; Parameters: "/f /im ""Bloody Music.exe"""; Flags: runhidden; RunOnceId: "CloseApp"

[Code]
function Relaunch: Boolean;
begin
  Result := ExpandConstant('{param:RELAUNCH|0}') = '1';
end;