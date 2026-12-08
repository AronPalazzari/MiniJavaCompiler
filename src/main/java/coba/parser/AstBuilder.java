package coba.parser;

import coba.ast.*;
//Übersetzt ANTLR-Parse Tree in meinen AST
public class AstBuilder extends MiniJavaBaseVisitor<Node> { //von ANTLR erstellt mit visit-Methode pro Label

    //Visit-Methoden bauen jewels rekursiv de passenden AST
    //dabei mit Hilf von Hlifsmethoden um wdh. zu vermeiden


    private static int line(org.antlr.v4.runtime.ParserRuleContext ctx) {
        return ctx.getStart().getLine();
    }

    @Override
    public Node visitIntLiteral(MiniJavaParser.IntLiteralContext ctx) {
        return new IntLit(line(ctx), Integer.parseInt(ctx.INT().getText()));
    }

    @Override
    public Node visitDoubleLiteral(MiniJavaParser.DoubleLiteralContext ctx) {
        return new DoubleLit(line(ctx), Double.parseDouble(ctx.DOUBLE().getText()));
    }

    @Override
    public Node visitStringLiteral(MiniJavaParser.StringLiteralContext ctx) {
        String text = ctx.STRING().getText();
        return new StringLit(line(ctx), text.substring(1, text.length() - 1));
    }

    @Override
    public Node visitBoolLiteral(MiniJavaParser.BoolLiteralContext ctx) {
        return new BoolLit(line(ctx), ctx.op.getText().equals("true"));
    }

    @Override
    public Node visitVariable(MiniJavaParser.VariableContext ctx) {
        return new VarExpr(line(ctx), ctx.ID().getText());
    }

    @Override
    public Node visitUnaerAusdruck(MiniJavaParser.UnaerAusdruckContext ctx) {
        return new UnaryExpr(line(ctx), ctx.op.getText(), (Expr) visit(ctx.ausdruck()));
    }

    @Override
    public Node visitMulAusdruck(MiniJavaParser.MulAusdruckContext ctx) {
        return binary(ctx, ctx.op.getText(), ctx.ausdruck(0), ctx.ausdruck(1));
    }

    @Override
    public Node visitAddAusdruck(MiniJavaParser.AddAusdruckContext ctx) {
        return binary(ctx, ctx.op.getText(), ctx.ausdruck(0), ctx.ausdruck(1));
    }

    @Override
    public Node visitVergleichAusdruck(MiniJavaParser.VergleichAusdruckContext ctx) {
        return binary(ctx, ctx.op.getText(), ctx.ausdruck(0), ctx.ausdruck(1));
    }

    @Override
    public Node visitGleichheitAusdruck(MiniJavaParser.GleichheitAusdruckContext ctx) {
        return binary(ctx, ctx.op.getText(), ctx.ausdruck(0), ctx.ausdruck(1));
    }

    @Override
    public Node visitUndAusdruck(MiniJavaParser.UndAusdruckContext ctx) {
        return binary(ctx, "&&", ctx.ausdruck(0), ctx.ausdruck(1));
    }

    @Override
    public Node visitOderAusdruck(MiniJavaParser.OderAusdruckContext ctx) {
        return binary(ctx, "||", ctx.ausdruck(0), ctx.ausdruck(1));
    }

    @Override
    public Node visitKlammerAusdruck(MiniJavaParser.KlammerAusdruckContext ctx) {
        return visit(ctx.ausdruck());
    }

    private BinaryExpr binary(org.antlr.v4.runtime.ParserRuleContext ctx, String op,
                              MiniJavaParser.AusdruckContext left,
                              MiniJavaParser.AusdruckContext right) {
        return new BinaryExpr(line(ctx), op, (Expr) visit(left), (Expr) visit(right));
    }

    @Override
    public Node visitAufrufAusdruck(MiniJavaParser.AufrufAusdruckContext ctx) {
        return new CallExpr(line(ctx), ctx.ID().getText(), buildArgs(ctx.argumente()));
    }

    @Override
    public Node visitArgsZugriff(MiniJavaParser.ArgsZugriffContext ctx) {
        return new ArgsAccess(line(ctx), ctx.ID().getText(),
                Integer.parseInt(ctx.INT().getText()));
    }

    @Override
    public Node visitParseIntAusdruck(MiniJavaParser.ParseIntAusdruckContext ctx) {
        return new ParseIntExpr(line(ctx), (Expr) visit(ctx.ausdruck()));
    }

    private java.util.List<Expr> buildArgs(MiniJavaParser.ArgumenteContext ctx) {
        java.util.List<Expr> result = new java.util.ArrayList<>();
        if (ctx != null) {
            for (MiniJavaParser.AusdruckContext a : ctx.ausdruck()) {
                result.add((Expr) visit(a));
            }
        }
        return result;
    }

    @Override
    public Node visitBlockStmt(MiniJavaParser.BlockStmtContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public Node visitBlock(MiniJavaParser.BlockContext ctx) {
        return new BlockStmt(line(ctx), buildStmts(ctx.statement()));
    }

    @Override
    public Node visitIfStmt(MiniJavaParser.IfStmtContext ctx) {
        Stmt elseBranch = ctx.statement().size() > 1 ? (Stmt) visit(ctx.statement(1)) : null;
        return new IfStmt(line(ctx), (Expr) visit(ctx.ausdruck()),
                (Stmt) visit(ctx.statement(0)), elseBranch);
    }

    @Override
    public Node visitWhileStmt(MiniJavaParser.WhileStmtContext ctx) {
        return new WhileStmt(line(ctx), (Expr) visit(ctx.ausdruck()),
                (Stmt) visit(ctx.statement()));
    }

    @Override
    public Node visitZuweisungStmt(MiniJavaParser.ZuweisungStmtContext ctx) {
        return new AssignStmt(line(ctx), ctx.ID().getText(), (Expr) visit(ctx.ausdruck()));
    }

    @Override
    public Node visitAufrufStmt(MiniJavaParser.AufrufStmtContext ctx) {
        return new CallStmt(line(ctx), ctx.ID().getText(), buildArgs(ctx.argumente()));
    }

    @Override
    public Node visitPrintStmt(MiniJavaParser.PrintStmtContext ctx) {
        return new PrintStmt(line(ctx), (Expr) visit(ctx.ausdruck()));
    }

    @Override
    public Node visitReturnStmt(MiniJavaParser.ReturnStmtContext ctx) {
        Expr value = ctx.ausdruck() != null ? (Expr) visit(ctx.ausdruck()) : null;
        return new ReturnStmt(line(ctx), value);
    }

    private java.util.List<Stmt> buildStmts(java.util.List<MiniJavaParser.StatementContext> list) {
        java.util.List<Stmt> result = new java.util.ArrayList<>();
        for (MiniJavaParser.StatementContext s : list) {
            result.add((Stmt) visit(s));
        }
        return result;
    }

    @Override
    public Node visitProgramm(MiniJavaParser.ProgrammContext ctx) {
        java.util.List<VarDecl> fields = new java.util.ArrayList<>();
        for (MiniJavaParser.KlassenVariableContext v : ctx.klassenVariable()) {
            fields.add((VarDecl) visit(v));
        }
        java.util.List<Method> methods = new java.util.ArrayList<>();
        for (MiniJavaParser.KlassenMemberContext m : ctx.klassenMember()) {
            methods.add((Method) visit(m));
        }
        return new Program(line(ctx), ctx.ID().getText(), fields, methods);
    }

    @Override
    public Node visitKlassenMember(MiniJavaParser.KlassenMemberContext ctx) {
        return ctx.mainMethode() != null ? visit(ctx.mainMethode()) : visit(ctx.methode());
    }

    @Override
    public Node visitKlassenVariable(MiniJavaParser.KlassenVariableContext ctx) {
        return new VarDecl(line(ctx), Type.fromString(ctx.typ().getText()),
                ctx.ID().getText(), (Expr) visit(ctx.ausdruck()), true);
    }

    @Override
    public Node visitLokaleVariable(MiniJavaParser.LokaleVariableContext ctx) {
        Expr init = ctx.ausdruck() != null ? (Expr) visit(ctx.ausdruck()) : null;
        return new VarDecl(line(ctx), Type.fromString(ctx.typ().getText()),
                ctx.ID().getText(), init, false);
    }

    @Override
    public Node visitParameter(MiniJavaParser.ParameterContext ctx) {
        return new Param(line(ctx), Type.fromString(ctx.typ().getText()), ctx.ID().getText());
    }

    @Override
    public Node visitMainMethode(MiniJavaParser.MainMethodeContext ctx) {
        return buildMethod(ctx, Type.VOID, "main", true,
                new java.util.ArrayList<>(), ctx.methodenRumpf());
    }

    @Override
    public Node visitMethode(MiniJavaParser.MethodeContext ctx) {
        java.util.List<Param> params = new java.util.ArrayList<>();
        if (ctx.parameterListe() != null) {
            for (MiniJavaParser.ParameterContext p : ctx.parameterListe().parameter()) {
                params.add((Param) visit(p));
            }
        }
        return buildMethod(ctx, Type.fromString(ctx.rueckgabeTyp().getText()),
                ctx.ID().getText(), false, params, ctx.methodenRumpf());
    }

    private Method buildMethod(org.antlr.v4.runtime.ParserRuleContext ctx, Type returnType,
                               String name, boolean isMain, java.util.List<Param> params,
                               MiniJavaParser.MethodenRumpfContext rumpf) {
        java.util.List<VarDecl> locals = new java.util.ArrayList<>();
        for (MiniJavaParser.LokaleVariableContext l : rumpf.lokaleVariable()) {
            locals.add((VarDecl) visit(l));
        }
        return new Method(line(ctx), returnType, name, isMain, params, locals,
                buildStmts(rumpf.statement()));
    }
}
