package coba.ast;
// Variablendeklaration
public class VarDecl extends Node {
    public final Type type;
    public final String name;
    public final Expr init;        // null bei int x;, also ohne Initialisierung mit Startwert
    public final boolean isField;  // true bei Klassenvariable, false bei lokaler Variable

    public VarDecl(int line, Type type, String name, Expr init, boolean isField) {
        super(line);
        this.type = type;
        this.name = name;
        this.init = init;
        this.isField = isField;
    }
}
