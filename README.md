# MiniJavaCompiler
Compiler für eine Teilmenge von Java für Jasmin Assembler

Voraussichtlich fertig: spätestens 05.02.2027

## Tech-Stack
- Java 25.0.1
- ANTLR 4.13.2
- Gradle 9.1.0 (Wrapper)
- Jasmin

## Build
.\gradlew build

## Grammatik Code generieren
.\gradlew generateGrammarSource

## Aufruf
Die ANTLR-Runtime (`antlr-4.13.2-complete.jar`) muss im Classpath liegen.
(Die JAR von antlr.org herunterladen und nach `tools/` legen.)


Windows:
java -cp "build/classes/java/main;tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>

Unix:
java -cp "build/classes/java/main:tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>

Linux/macOS:
java -cp "build/classes/java/main:tools/antlr-4.13.2-complete.jar" StupsCompiler -compile <Datei.java>
=======
java -cp "build/classes/java/main;<...>" StupsCompiler -compile <Datei.java>
>>>>>>> db9b8198244346d769ef5c1cf891c5e8893ecba3
