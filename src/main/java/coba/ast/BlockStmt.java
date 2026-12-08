package coba.ast;

import java.util.List;

public class BlockStmt extends Stmt {
    public final List<Stmt> stmts;  //Block hat Liste von weiteren Stmts -> verschachtelung mögl.

    public BlockStmt(int line, List<Stmt> stmts) {
        super(line);
        this.stmts = stmts;
    }
}
