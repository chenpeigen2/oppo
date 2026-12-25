package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LogicalExpr extends Expr {
    private final Expr left;
    private final Token operator;
    private final Expr right;

    public LogicalExpr(Expr expr, Token token, Expr expr2) {
        this.left = expr;
        this.operator = token;
        this.right = expr2;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitLogicalExpr(this);
    }

    public final Expr getLeft() {
        return this.left;
    }

    public final Token getOperator() {
        return this.operator;
    }

    public final Expr getRight() {
        return this.right;
    }
}
