#!/bin/sh

#
# Minimal Gradle wrapper script (requires gradle-wrapper.jar).
#

APP_HOME=$(cd "$(dirname "$0")" && pwd)

if [ -z "$JAVA_HOME" ]; then
  JAVA_CMD=java
else
  JAVA_CMD="$JAVA_HOME/bin/java"
fi

CLASSPATH="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"

exec "$JAVA_CMD" -Xmx64m -Xms64m ${JAVA_OPTS} ${GRADLE_OPTS} "-Dorg.gradle.appname=gradlew" -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"

