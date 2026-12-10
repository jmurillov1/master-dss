Add-Type -AssemblyName System.Windows.Forms, System.Drawing
Add-Type -Namespace W -Name U -MemberDefinition '[DllImport("user32.dll")] public static extern bool SetProcessDPIAware();'
[W.U]::SetProcessDPIAware() | Out-Null
Start-Sleep -Seconds ([int]$env:ESPERA)
$a = ([System.Windows.Forms.Screen]::AllScreens | Where-Object { -not $_.Primary } | Select-Object -First 1).Bounds
$img = New-Object System.Drawing.Bitmap $a.Width, $a.Height
$g = [System.Drawing.Graphics]::FromImage($img)
$g.CopyFromScreen($a.Location, [System.Drawing.Point]::Empty, $a.Size)
$texto = (Get-Date).ToString('yyyy-MM-dd HH:mm:ss zzz')
$fuente = New-Object System.Drawing.Font 'Consolas', 20, ([System.Drawing.FontStyle]::Bold)
$t = $g.MeasureString($texto, $fuente)
$x = $a.Width - $t.Width - 20; $y = 20
$g.FillRectangle([System.Drawing.Brushes]::Black, $x, $y, $t.Width, $t.Height)
$g.DrawString($texto, $fuente, [System.Drawing.Brushes]::Yellow, $x, $y)
$img.Save($env:SALIDA, [System.Drawing.Imaging.ImageFormat]::Png)
$g.Dispose(); $img.Dispose()
