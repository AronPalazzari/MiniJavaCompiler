# MiniJavaCompiler
Compiler für eine Teilmenge von Java für Jasmin Assembler

Voraussichtlich fertig: spätestens 05.02.2027

<<<<<<< HEAD
Phase 1 - Aron Palazzari - 3343340

## Versionen
=======
## Tech-Stack
>>>>>>> db9b8198244346d769ef5c1cf891c5e8893ecba3
- Java 25.0.1
- ANTLR 4.13.2
- Gradle 9.1.0 (Wrapper)
- Jasmin

## Build
.\gradlew build

## Gramatik Code generieren
.\gradlew generateGrammarSource

## Aufruf
<<<<<<< HEAD
Die ANTLR-Runtime (antlr-4.13.2-complete.jar) muss im Classpath liegen.
(Die Jar von antlr.org herunterladen und nach tools/ legen)

Windows:
java -cp "build/classes/java/main;tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>

Linux/macOS:
java -cp "build/classes/java/main:tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>
=======
java -cp "build/classes/java/main;<...>" StupsCompiler -compile <Datei.java>
>>>>>>> db9b8198244346d769ef5c1cf891c5e8893ecba3
