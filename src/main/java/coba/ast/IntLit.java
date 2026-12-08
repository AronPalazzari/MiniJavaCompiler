package coba.ast;
//int-Literal aus Quelltxt -> speichert Wert
public class IntLit extends Expr {
    public final int value;

    public IntLit(int value, int line) {
        super(line);
        this.value = value;
    }
}
