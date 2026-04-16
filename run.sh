#!/usr/bin/env bash
set -e
cp="$(cat /home/moritzkraus/src/tictactoe/cp.txt)"
java -cp "$cp:target/tictactoe-1.0-SNAPSHOT.jar" de.tictactoe.MainFXGL "$@"
