#!/usr/bin/env bash
# Monta o .zip da entrega:
#   <relatório>.docx   na raiz (padrão: o Relatório Final, Partes II e III)
#   Codebase/          o que está no GitHub (origin/main): projeto Maven, casos JUnit e
#                      relatórios do EclEmma, do Baduíno e do PITest
#
# Uso: scripts/empacotar-entrega.sh <nome-do-zip> [relatório.docx]
#   ex.: scripts/empacotar-entrega.sh DCC168-T3-Grupo-8-Michel-Charles
#        scripts/empacotar-entrega.sh DCC168-T2-Grupo-8-Michel-Charles docs/Relatorio-Parte-II-Teste-Estrutural.docx
#   (gera entrega/<nome-do-zip>.zip)

set -euo pipefail

if [ $# -lt 1 ] || [ $# -gt 2 ]; then
    echo "Uso: $0 <nome-do-zip> [relatório.docx]   (ex.: DCC168-T3-Grupo-8-Michel-Charles)" >&2
    exit 1
fi

cd "$(dirname "$0")/.."

report="${2:-docs/Relatorio-Final-Partes-II-e-III.docx}"
zip_file="entrega/${1%.zip}.zip"

git fetch --quiet origin

staging="$(mktemp -d)"
trap 'rm -rf "$staging"' EXIT

mkdir "$staging/Codebase"
git archive origin/main | tar -x -C "$staging/Codebase"
cp "$report" "$staging/"

mkdir -p entrega
rm -f "$zip_file"
(cd "$staging" && zip -rq - "$(basename "$report")" Codebase) > "$zip_file"

echo "Gerado: $zip_file ($(du -h "$zip_file" | cut -f1))"
