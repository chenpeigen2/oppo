package com.coe.expr.internal;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CallExpr extends Expr {
    private final List<Expr> arguments;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public CallExpr(String str, List<? extends Expr> list) {
        this.name = str;
        this.arguments = list;
    }

    @Override // com.coe.expr.internal.Expr
    public <R> R accept(ExprVisitor exprVisitor) {
        return (R) ((Evaluator) exprVisitor).visitCallExpr(this);
    }

    public final List<Expr> getArguments() {
        return this.arguments;
    }

    public final String getName() {
        return this.name;
    }
}
