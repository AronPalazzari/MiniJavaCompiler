package coba.ast;
//Funktionsaufruf
import java.util.List;

public class CallExpr extends Expr {
    public final String name;
    public final List<Expr> args; //nie null, wenn dann leere Liste

    public CallExpr(int line, String name, List<Expr> args) {
        super(line);
        this.name = name;
        this.args = args;
    }
}