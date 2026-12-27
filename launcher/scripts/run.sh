#!/bin/sh
set -e
cd "$(dirname "$0")"

export JAVA_HOME="$PWD/jdk/linux"
export PATH="$JAVA_HOME/bin:$PATH"

chmod +x "$JAVA_HOME"/bin/* "$JAVA_HOME"/jre/bin/*

exec sh ./gradlew --no-daemon :launcher:run "-Drootproj=$PWD"
