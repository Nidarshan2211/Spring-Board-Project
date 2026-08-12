@echo off
rem ------------------------------------------------------------------
rem Launch Spring Boot with proper JAVA_HOME
rem ------------------------------------------------------------------
set "JAVA_HOME=C:\Program Files\Java\jdk-17"
"%JAVA_HOME%\bin\java.exe" -Dmaven.multiModuleProjectDirectory=. -classpath ".mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain spring-boot:run

