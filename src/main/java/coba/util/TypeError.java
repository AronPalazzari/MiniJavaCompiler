package coba.util;

public class TypeError extends RuntimeException {

    public TypeError(int line, String message) {
        super("Line " + line + ": " + message);
    }
}
