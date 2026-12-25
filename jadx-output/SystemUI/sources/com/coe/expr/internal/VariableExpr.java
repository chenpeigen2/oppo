package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VariableExpr extends Expr {
    private final Token name;

    public VariableExpr(Token token) {
        this.name = token;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitVariableExpr(this);
    }

    public final Token getName() {
        return this.name;
    }
}
