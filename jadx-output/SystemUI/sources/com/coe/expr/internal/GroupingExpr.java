package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GroupingExpr extends Expr {
    private final Expr expression;

    public GroupingExpr(Expr expr) {
        this.expression = expr;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitGroupingExpr(this);
    }

    public final Expr getExpression() {
        return this.expression;
    }
}
