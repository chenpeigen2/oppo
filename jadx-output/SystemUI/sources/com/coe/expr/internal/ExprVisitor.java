package com.coe.expr.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ExprVisitor {
    Object visitAssignExpr(AssignExpr assignExpr);

    Object visitBinaryExpr(BinaryExpr binaryExpr);

    Object visitCallExpr(CallExpr callExpr);

    Object visitGroupingExpr(GroupingExpr groupingExpr);

    Object visitLiteralExpr(LiteralExpr literalExpr);

    Object visitLogicalExpr(LogicalExpr logicalExpr);

    Object visitUnaryExpr(UnaryExpr unaryExpr);

    Object visitVariableExpr(VariableExpr variableExpr);
}
