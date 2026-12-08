package coba.ast;

import java.util.List;
// Methode
public class Method extends Node {
    public final Type returnType;
    public final String name;
    public final boolean isMain;    //falls true -> args[0] erlaubt
    public final List<Param> params;
    public final List<VarDecl> locals;  //Deklarationen am Anfang der Methode
    public final List<Stmt> body;       //Anweisungen

    public Method(int line, Type returnType, String name, boolean isMain,
                  List<Param> params, List<VarDecl> locals, List<Stmt> body) {
        super(line);
        this.returnType = returnType;
        this.name = name;
        this.isMain = isMain;
        this.params = params;
        this.locals = locals;
        this.body = body;
    }
}
