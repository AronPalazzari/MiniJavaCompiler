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

## Gramatik Code generieren
.\gradlew generateGrammarSource

## Aufruf
java -cp "build/classes/java/main;<...>" StupsCompiler -compile <Datei.java>
