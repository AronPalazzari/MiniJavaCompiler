package coba.ast;
//boolean-Literal aus Quelltxt -> speichert Wert
public class BoolLit extends Expr {
    public boolean value;
    public BoolLit(int line, boolean value) {
        super(line);
        this.value = value;
    }
}
