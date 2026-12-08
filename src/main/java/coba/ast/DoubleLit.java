package coba.ast;
//double-Literal aus Quelltxt -> speichert Wert
public class DoubleLit extends Expr{
    public final double value;

    public DoubleLit(int line, double value) {
        super(line);
        this.value = value;
    }
}
