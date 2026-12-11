package coba.types;

import coba.ast.*;
import coba.util.TypeError;

import java.util.HashMap;
import java.util.Map;

public class TypeChecker {
    private final Map<String, MethodSig> methods = new HashMap<>();
    private Scope scope;
    private Method currentMethod;

        //berechnet den Typen eines Ausdrucks und speichert ihn in e
    private Type check(Expr e) {
        Type t = compute(e);
        e.type = t;
        return t;
    }

    //Berechnet den Typen jedes Ausdrucks
    //Literale haben feste Typen, Variablen werde nachgeschlagen in Symboltabelle
    //bei Unary und Binary rek auf Operanden aufgerufen -> berechnet auch ausgabetypen
    private Type compute(Expr e) {
        if (e instanceof IntLit) return Type.INT;
        if (e instanceof DoubleLit) return Type.DOUBLE;
        if (e instanceof StringLit) return Type.STRING;
        if (e instanceof BoolLit) return Type.BOOLEAN;

        if (e instanceof VarExpr v) {
            Type t = scope.lookup(v.name);
            if (t == null) {
                throw new TypeError(v.line, "Variable '" + v.name + "' is not declared");
            }
            return t;
        }

        if (e instanceof UnaryExpr u) {
            Type t = check(u.operand);
            if (u.op.equals("!")) {
                if (t != Type.BOOLEAN) {
                    throw new TypeError(u.line, "Operator '!' needs boolean, found " + t);
                }
                return Type.BOOLEAN;
            }
            if (!isNumeric(t)) {
                throw new TypeError(u.line, "Operator '" + u.op + "' needs int or double, found " + t);
            }
            return t;
        }

        if (e instanceof BinaryExpr b) {
            Type l = check(b.left);
            Type r = check(b.right);
            return switch (b.op) {
                case "+", "-", "*", "/", "%" -> {
                    requireNumeric(b, l, r);
                    yield (l == Type.DOUBLE || r == Type.DOUBLE) ? Type.DOUBLE : Type.INT;
                }
                case "<", ">", "<=", ">=" -> {
                    requireNumeric(b, l, r);
                    yield Type.BOOLEAN;
                }
                case "==", "!=" -> {
                    boolean ok = (isNumeric(l) && isNumeric(r)) || (l == r && l != Type.VOID);
                    if (!ok) {
                        throw new TypeError(b.line, "Cannot compare " + l + " with " + r);
                    }
                    yield Type.BOOLEAN;
                }
                case "&&", "||" -> {
                    if (l != Type.BOOLEAN || r != Type.BOOLEAN) {
                        throw new TypeError(b.line, "Operator '" + b.op
                                + "' needs boolean operands, found " + l + " and " + r);
                    }
                    yield Type.BOOLEAN;
                }
                default -> throw new TypeError(b.line, "Unknown operator " + b.op);
            };
        }

        if (e instanceof CallExpr c) {
            Type ret = checkCall(c.line, c.name, c.args);
            return ret;
        }

        if (e instanceof ArgsAccess a) {
            if (!a.arrayName.equals("args")) {
                throw new TypeError(a.line, "Unknown array '" + a.arrayName + "'");
            }
            if (currentMethod == null || !currentMethod.isMain) {
                throw new TypeError(a.line, "args[" + a.index + "] is only allowed in main");
            }
            return Type.STRING;
        }

        if (e instanceof ParseIntExpr p) {
            Type t = check(p.operand);
            if (t != Type.STRING) {
                throw new TypeError(p.line, "Integer.parseInt needs String, found " + t);
            }
            return Type.INT;
        }

        throw new TypeError(e.line, "Unknown expression");
    }

    private boolean isNumeric(Type t) {
        return t == Type.INT || t == Type.DOUBLE;
    }

    //prüft ob beide Operanden numerisch sind
    private void requireNumeric(BinaryExpr b, Type l, Type r) {
        if (!isNumeric(l) || !isNumeric(r)) {
            throw new TypeError(b.line, "Operator '" + b.op
                    + "' needs int or double operands, found " + l + " and " + r);
        }
    }

    private Type checkCall(int line, String name, java.util.List<Expr> args) {
        MethodSig sig = methods.get(name);
        if (sig == null) {
            throw new TypeError(line, "Unknown method '" + name + "'");
        }
        if (sig.paramTypes.size() != args.size()) {
            throw new TypeError(line, "Method '" + name + "' expects "
                    + sig.paramTypes.size() + " arguments, found " + args.size());
        }
        for (int i = 0; i < args.size(); i++) {
            Type actual = check(args.get(i));
            Type expected = sig.paramTypes.get(i);
            if (!assignable(expected, actual)) {
                throw new TypeError(line, "Argument " + (i + 1) + " of '" + name
                        + "': expected " + expected + ", found " + actual);
            }
        }
        return sig.returnType;
    }

    //prüft ob Wet vom Typen from in Typen to umgewandelt sein darf
    private boolean assignable(Type to, Type from) {
        return to == from || (to == Type.DOUBLE && from == Type.INT);
    }


    private void check(Stmt s) {
        if (s instanceof BlockStmt b) {
            for (Stmt inner : b.stmts) check(inner);
        } else if (s instanceof IfStmt i) {
            requireBoolean(i.condition, "if");
            check(i.thenBranch);
            if (i.elseBranch != null) check(i.elseBranch);
        } else if (s instanceof WhileStmt w) {
            requireBoolean(w.condition, "while");
            check(w.body);
        } else if (s instanceof AssignStmt a) {
            Type target = scope.lookup(a.name);
            if (target == null) {
                throw new TypeError(a.line, "Variable '" + a.name + "' is not declared");
            }
            Type actual = check(a.value);
            if (!assignable(target, actual)) {
                throw new TypeError(a.line, "Cannot assign " + actual
                        + " to variable '" + a.name + "' of type " + target);
            }
        } else if (s instanceof CallStmt c) {
            checkCall(c.line, c.name, c.args);
        } else if (s instanceof PrintStmt p) {
            Type t = check(p.value);
            if (t == Type.VOID) {
                throw new TypeError(p.line, "Cannot print a void value");
            }
        } else if (s instanceof ReturnStmt r) {
            Type expected = currentMethod.returnType;
            if (r.value == null) {
                if (expected != Type.VOID) {
                    throw new TypeError(r.line, "Method '" + currentMethod.name
                            + "' must return " + expected);
                }
            } else {
                Type actual = check(r.value);
                if (expected == Type.VOID) {
                    throw new TypeError(r.line, "Void method '" + currentMethod.name
                            + "' cannot return a value");
                }
                if (!assignable(expected, actual)) {
                    throw new TypeError(r.line, "Cannot return " + actual
                            + " from method of type " + expected);
                }
            }
        }
    }

    private void requireBoolean(Expr cond, String where) {
        Type t = check(cond);
        if (t != Type.BOOLEAN) {
            throw new TypeError(cond.line, "Condition of " + where
                    + " must be boolean, found " + t);
        }
    }


    public void check(Program p) {
        // 1. Alle Methodensignaturen sammeln (Aufruf vor Definition erlaubt)
        for (Method m : p.methods) {
            if (methods.containsKey(m.name)) {
                throw new TypeError(m.line, "Method '" + m.name + "' is declared twice");
            }
            java.util.List<Type> ptypes = new java.util.ArrayList<>();
            for (Param pa : m.params) ptypes.add(pa.type);
            methods.put(m.name, new MethodSig(m.name, m.returnType, ptypes));
        }

        // 2. Klassenvariablen
        Scope global = new Scope(null);
        scope = global;
        for (VarDecl f : p.fields) {
            Type init = check(f.init);
            if (!assignable(f.type, init)) {
                throw new TypeError(f.line, "Cannot assign " + init
                        + " to variable '" + f.name + "' of type " + f.type);
            }
            if (!global.declare(f.name, f.type)) {
                throw new TypeError(f.line, "Variable '" + f.name + "' is declared twice");
            }
        }

        // 3. Methoden prüfen
        for (Method m : p.methods) check(m, global);
    }

    private void check(Method m, Scope global) {
        currentMethod = m;
        scope = new Scope(global);
        for (Param pa : m.params) {
            if (!scope.declare(pa.name, pa.type)) {
                throw new TypeError(pa.line, "Parameter '" + pa.name + "' is declared twice");
            }
        }
        for (VarDecl l : m.locals) {
            if (l.init != null) {
                Type init = check(l.init);
                if (!assignable(l.type, init)) {
                    throw new TypeError(l.line, "Cannot assign " + init
                            + " to variable '" + l.name + "' of type " + l.type);
                }
            }
            if (!scope.declare(l.name, l.type)) {
                throw new TypeError(l.line, "Variable '" + l.name + "' is declared twice");
            }
        }
        for (Stmt s : m.body) check(s);

        if (m.returnType != Type.VOID) {
            boolean returns = false;
            for (Stmt s : m.body) {
                if (alwaysReturns(s)) { returns = true; break; }
            }
            if (!returns) {
                throw new TypeError(m.line, "Method '" + m.name
                        + "' does not return a value on all paths");
            }
        }
    }

    private boolean alwaysReturns(Stmt s) {
        if (s instanceof ReturnStmt) return true;
        if (s instanceof BlockStmt b) {
            for (Stmt inner : b.stmts) {
                if (alwaysReturns(inner)) return true;
            }
            return false;
        }
        if (s instanceof IfStmt i) {
            return i.elseBranch != null
                    && alwaysReturns(i.thenBranch)
                    && alwaysReturns(i.elseBranch);
        }
        return false;
    }
}
