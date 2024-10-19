#! /bin/sh

cd /data/auto_db &&
java -Xmx128m -Xms64m -Xss16m -jar auto-database-operation.jar --spring.profiles.active=pro --server.port=8081