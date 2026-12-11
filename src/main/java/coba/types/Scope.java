package coba.types;

import coba.ast.Type;

import java.util.HashMap;
import java.util.Map;

//dient als Variablentabelle mit Name->Typ mit verweis aus Scope, also Sichtbarkeit
public class Scope {
    private final Map<String, Type> vars = new HashMap<>();
    private final Scope parent;

    public Scope(Scope parent) {
        this.parent = parent;
    }

    // Legt eine Variable in genau diesem Scope an. Gibt false zurück, wenn der Name hier schon existiert
    public boolean declare(String name, Type type) {
        if (vars.containsKey(name)) return false;
        vars.put(name, type);
        return true;
    }

    //Sucht zuerst hier, dann in den äußeren Scopes. Gibt null zurück, wenn nichts gefunden wird
    public Type lookup(String name) {
        Type t = vars.get(name);
        if (t != null) return t;
        return parent != null ? parent.lookup(name) : null;
    }
}
