package coba.ast;
//  bed - thenBranch - elseBranch
public class IfStmt extends Stmt {
    public final Expr condition;
    public final Stmt thenBranch;
    public final Stmt elseBranch;   // null wenn es keinen else-Zweig gibt!

    public IfStmt(int line, Expr condition, Stmt thenBranch, Stmt elseBranch) {
        super(line);
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }
}
