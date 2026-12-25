package com.coe.expr.internal;

import java.math.BigDecimal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LiteralExpr extends Expr {
    private final BigDecimal value;

    public LiteralExpr(BigDecimal bigDecimal) {
        this.value = bigDecimal;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitLiteralExpr(this);
    }

    public final BigDecimal getValue() {
        return this.value;
    }
}
