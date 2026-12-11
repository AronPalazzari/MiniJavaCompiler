# CoBa26

Freischuss Phase 1 - Aron Palazzari - 3343340

Phase 1 - Aron Palazzari - 3343340

## Versionen
- Java 25.0.1
- ANTLR 4.13.2
- Gradle 9.1.0 (Wrapper)
- Jasmin


## Build
.\gradlew build

## Gramatik Code generieren
.\gradlew generateGrammarSource

## Aufruf
Die ANTLR-Runtime (antlr-4.13.2-complete.jar) muss im Classpath liegen.
(Die Jar von antlr.org herunterladen und nach tools/ legen)

Windows:
java -cp "build/classes/java/main;tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>

Linux/macOS:
java -cp "build/classes/java/main:tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>