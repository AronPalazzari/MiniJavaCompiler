package coba.ast;
// FUnktionsaufruf
import java.util.List;

public class CallStmt extends Stmt {
    public final String name;
    public final List<Expr> args;

    public CallStmt(int line, String name, List<Expr> args) {
        super(line);
        this.name = name;
        this.args = args;
    }
}
