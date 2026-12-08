package coba.ast;

public class ArgsAccess extends Expr {
    public final String arrayName;   // muss "args" sein, prüft der Typechecker
    public final int index;

    public ArgsAccess(int line, String arrayName, int index) {
        super(line);
        this.arrayName = arrayName;
        this.index = index;
    }
}