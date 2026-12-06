#!/bin/sh
set -eu
# Render fornece PORT; localmente usamos 8080.
PORT="${PORT:-8080}"
sed -i "s/port=\"8080\"/port=\"${PORT}\"/" /usr/local/tomcat/conf/server.xml
exec catalina.sh run
