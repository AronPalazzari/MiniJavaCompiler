package coba.ast;
// x = ...;
public class AssignStmt extends Stmt {
    public final String name;
    public final Expr value;

    public AssignStmt(int line, String name, Expr value) {
        super(line);
        this.name = name;
        this.value = value;
    }
}