package coba.ast;

import java.util.List;
//root des Trees
public class Program extends Node {
    public final String className;
    public final List<VarDecl> fields;  //Klassenfelder, also Variablen
    public final List<Method> methods;  //alle Methoden

    public Program(int line, String className, List<VarDecl> fields, List<Method> methods) {
        super(line);
        this.className = className;
        this.fields = fields;
        this.methods = methods;
    }
}
