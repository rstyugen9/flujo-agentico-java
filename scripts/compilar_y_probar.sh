#!/usr/bin/env bash
# Compila todo el proyecto y ejecuta las pruebas automáticas (Linux/macOS).
# Uso: bash scripts/compilar_y_probar.sh
set -e
cd "$(dirname "$0")/.."           # Se ubica en la raíz del proyecto
rm -rf salida && mkdir -p salida  # Carpeta limpia para los .class
javac -encoding UTF-8 -d salida $(find src -name '*.java')
java -cp salida mx.empresa.flujo.PruebasProyecto
