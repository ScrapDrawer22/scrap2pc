#!/bin/sh

git update-index --chmod=+x launcher/scripts/run.sh
git update-index --chmod=+x launcher/scripts/run_game.sh
git update-index --chmod=+x gradlew
git update-index --chmod=+x permissionfix.sh
git ls-files -s | grep 100755
