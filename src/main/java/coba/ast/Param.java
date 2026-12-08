package coba.ast;
// Methodenparam
public class Param extends Node {
    public final Type type;
    public final String name;

    public Param(int line, Type type, String name) {
        super(line);
        this.type = type;
        this.name = name;
    }
}
