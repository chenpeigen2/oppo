package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnaryExpr extends Expr {
    private final Token operator;
    private final Expr right;

    public UnaryExpr(Token token, Expr expr) {
        this.operator = token;
        this.right = expr;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitUnaryExpr(this);
    }

    public final Token getOperator() {
        return this.operator;
    }

    public final Expr getRight() {
        return this.right;
    }
}
