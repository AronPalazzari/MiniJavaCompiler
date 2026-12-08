package coba.ast;
//String-Literal aus Quelltxt -> speichert Wert
public class StringLit extends Expr{
    public final String value;
    public StringLit(int line, String value) {
        super(line);
        this.value = value;
    }
}
