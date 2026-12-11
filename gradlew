#!/bin/sh
exec java -jar "$0" "$@" 2>/dev/null || 
  exec java -jar "$(dirname "$0")/gradle/wrapper/gradle-wrapper.jar" "$@"
