#!/bin/sh
set -e
cd "$(dirname "$0")"
ROOT="$PWD"
JAVA="$ROOT/jdk/linux/bin/java"

GAMEDATA="${GAMEDATA:-${APPDATA:-$HOME}/.scrapclicker2}"

if [ ! -f wrapper/build/libs/wrapper.jar ] || [ ! -f data/gamejar/game.jar ]; then
    echo "Game is not patched yet. Run 'run.sh' and press 'Patch'"
    exit 1
fi

chmod +x "$ROOT"/jdk/linux/bin/* "$ROOT"/jdk/linux/jre/bin/*

mkdir -p "$GAMEDATA"
cd "$GAMEDATA"
GAMEDATA="$PWD"

exec "$JAVA" -Xverify:none "-Dgamedata=$GAMEDATA" "-Dassets=$ROOT/data/assets" \
    -cp "$ROOT/wrapper/build/libs/wrapper.jar:$ROOT/data/libs/*:$ROOT/data/gamejar/game.jar" Wrapper
