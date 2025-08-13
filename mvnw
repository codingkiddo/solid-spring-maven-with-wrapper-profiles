#!/bin/sh
# ----------------------------------------------------------------------------
# Apache Maven Wrapper startup script
# ----------------------------------------------------------------------------
set -e
WRAPPER_DIR="$(cd "$(dirname "$0")" && pwd)"/.mvn/wrapper
PROPERTIES_FILE="$WRAPPER_DIR/maven-wrapper.properties"
if [ ! -f "$PROPERTIES_FILE" ]; then
  echo "Missing $PROPERTIES_FILE"
  exit 1
fi
# Load properties
distributionUrl=$(grep -E "^distributionUrl=" "$PROPERTIES_FILE" | cut -d'=' -f2-)
wrapperUrl=$(grep -E "^wrapperUrl=" "$PROPERTIES_FILE" | cut -d'=' -f2-)
JAR="$WRAPPER_DIR/maven-wrapper.jar"
if [ ! -f "$JAR" ]; then
  echo "Downloading Maven Wrapper JAR..."
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL -o "$JAR" "$wrapperUrl"
  elif command -v wget >/dev/null 2>&1; then
    wget -q -O "$JAR" "$wrapperUrl"
  else
    echo "Please install curl or wget to download the Maven Wrapper JAR."
    exit 1
  fi
fi
# Prepare MAVEN_USER_HOME to cache distributions
MAVEN_USER_HOME="${MAVEN_USER_HOME:-$HOME/.m2}"
BASE_DIR="$(cd "$(dirname "$0")" && pwd)"
JAVA_CMD="${JAVA_HOME:+$JAVA_HOME/bin/}java"
exec "$JAVA_CMD"   -classpath "$JAR"   -Dmaven.multiModuleProjectDirectory="$BASE_DIR"   org.apache.maven.wrapper.MavenWrapperMain "$@"
