package coba.types;

import coba.ast.Type;

import java.util.List;

//dient quasi als Steckbrief/Signatur einer Methode, damit typechecker prüfen kann
//sammeln der Attribute um weiter unten erst deklarierte Methoden auch aufrufen zu können
public class MethodSig {
    public final String name;
    public final Type returnType;
    public final List<Type> paramTypes;

    public MethodSig(String name, Type returnType, List<Type> paramTypes) {
        this.name = name;
        this.returnType = returnType;
        this.paramTypes = paramTypes;
    }
}
