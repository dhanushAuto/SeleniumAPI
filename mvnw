#!/usr/bin/env sh
set -e
basedir=$(dirname "$0")
LBLDR="\"$basedir\""
WRAPPER_DIR="$basedir/.mvn/wrapper"
if [ -f "$WRAPPER_DIR/maven-wrapper.jar" ]; then
  java -jar "$WRAPPER_DIR/maven-wrapper.jar" "$@"
  exit $?
fi
echo "Downloading Maven Wrapper..."
mkdir -p "$WRAPPER_DIR"
WRAPPER_URL="https://repo.maven.apache.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar"
curl -s -f -L "$WRAPPER_URL" -o "$WRAPPER_DIR/maven-wrapper.jar" || {
  echo "Failed to download maven-wrapper.jar" >&2
  exit 1
}
java -jar "$WRAPPER_DIR/maven-wrapper.jar" "$@"

