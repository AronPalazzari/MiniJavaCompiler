package coba.ast;

public enum Type {
    INT, DOUBLE, STRING, BOOLEAN, VOID;
    //Typechekcer und COdegenerator vergleichen Typen mit ==
    //fromString übersetzt Text in die Tyen
    public static Type fromString(String string) {
        return switch(string){
            case "int" -> INT;
            case "double" -> DOUBLE;
            case "string" -> STRING;
            case "boolean" -> BOOLEAN;
            case "void" -> VOID;
            default -> throw new IllegalArgumentException("Unknown Type: " + string);
        };
    }
}
