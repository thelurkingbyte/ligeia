#!/usr/bin/env sh

# Gradle wrapper script

APP_HOME=$(cd "$(dirname "$0")" && pwd)
APP_NAME="Gradle"
APP_CLASSPATH="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"

# Use JAVA_HOME if set, otherwise java from PATH
if [ -n "$JAVA_HOME" ]; then
    JAVACMD="$JAVA_HOME/bin/java"
else
    JAVACMD=java
fi

exec "$JAVACMD" \
    -Dorg.gradle.appname="$APP_NAME" \
    -classpath "$APP_CLASSPATH" \
    org.gradle.wrapper.GradleWrapperMain "$@"
