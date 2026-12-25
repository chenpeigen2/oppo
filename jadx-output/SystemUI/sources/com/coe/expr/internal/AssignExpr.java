package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AssignExpr extends Expr {
    private final Token name;
    private final Expr value;

    public AssignExpr(Token token, Expr expr) {
        this.name = token;
        this.value = expr;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitAssignExpr(this);
    }

    public final Token getName() {
        return this.name;
    }

    public final Expr getValue() {
        return this.value;
    }
}
