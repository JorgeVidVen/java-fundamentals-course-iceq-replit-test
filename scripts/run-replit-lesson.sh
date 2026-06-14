#!/usr/bin/env bash

set -u

REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
BUILD_ROOT="$REPO_ROOT/.replit-build"

LESSON_IDS=(
  "01"
  "02"
  "03"
  "04"
  "05"
  "06"
)

LESSON_DIRS=(
  "lesson-01-hello-world"
  "lesson-02-variables"
  "lesson-03-if-loops"
  "lesson-04-methods"
  "lesson-05-classes-objects"
  "lesson-06-final-project"
)

LESSON_TITLES=(
  "Primer programa en Java"
  "Variables y tipos de datos"
  "Condiciones y bucles"
  "Metodos y entrada por consola"
  "Clases y objetos"
  "Encapsulacion y proyecto final"
)

print_menu() {
  echo
  echo "Java Fundamentals Course ICEQ"
  echo "Selecciona una leccion para compilar y ejecutar en consola:"
  echo

  for index in "${!LESSON_IDS[@]}"; do
    printf "  %s) %s\n" "${LESSON_IDS[$index]}" "${LESSON_TITLES[$index]}"
  done

  echo
}

normalize_choice() {
  case "$1" in
    1) echo "01" ;;
    2) echo "02" ;;
    3) echo "03" ;;
    4) echo "04" ;;
    5) echo "05" ;;
    6) echo "06" ;;
    01|02|03|04|05|06) echo "$1" ;;
    *) echo "" ;;
  esac
}

find_lesson_index() {
  local choice="$1"

  for index in "${!LESSON_IDS[@]}"; do
    if [[ "${LESSON_IDS[$index]}" == "$choice" ]]; then
      echo "$index"
      return 0
    fi
  done

  return 1
}

if ! command -v javac >/dev/null 2>&1 || ! command -v java >/dev/null 2>&1; then
  echo "No se encontro Java en este entorno."
  echo "En Replit, revisa que replit.nix instale pkgs.jdk17 y vuelve a presionar Run."
  exit 1
fi

choice="${1:-}"

if [[ -z "$choice" ]]; then
  print_menu
  read -r -p "Leccion: " choice
fi

choice="$(normalize_choice "$choice")"

if [[ -z "$choice" ]]; then
  echo "Seleccion invalida. Usa un numero del 01 al 06."
  exit 1
fi

lesson_index="$(find_lesson_index "$choice")"
lesson_dir="${LESSON_DIRS[$lesson_index]}"
lesson_title="${LESSON_TITLES[$lesson_index]}"
source_dir="$REPO_ROOT/starter-files/$lesson_dir"
build_dir="$BUILD_ROOT/$lesson_dir"

if [[ ! -d "$source_dir" ]]; then
  echo "No se encontro la carpeta de la leccion: $source_dir"
  exit 1
fi

rm -rf "$build_dir"
mkdir -p "$build_dir"

echo
echo "Leccion $choice: $lesson_title"
echo "Fuente: starter-files/$lesson_dir"
echo "Compilando..."

mapfile -t java_files < <(find "$source_dir" -maxdepth 1 -type f -name "*.java" | sort)

if [[ "${#java_files[@]}" -eq 0 ]]; then
  echo "No se encontraron archivos .java en $source_dir"
  exit 1
fi

javac -encoding UTF-8 -d "$build_dir" "${java_files[@]}"

echo
echo "Ejecutando Main..."
echo "----------------------------------------"
java -cp "$build_dir" Main
