# Compila todo el proyecto y ejecuta las pruebas automáticas (Windows PowerShell).
# Uso: powershell -File scripts/compilar_y_probar.ps1
Set-Location (Join-Path $PSScriptRoot "..")                 # Raíz del proyecto
if (Test-Path salida) { Remove-Item -Recurse -Force salida } # Limpia compilaciones previas
New-Item -ItemType Directory salida | Out-Null
$archivos = Get-ChildItem -Recurse src -Filter *.java
javac -encoding UTF-8 -d salida $archivos.FullName
java -cp salida mx.empresa.flujo.PruebasProyecto
