package com.coe.expr.internal;

import com.coe.expr.ExpressionException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Evaluator implements ExprVisitor {
    private MathContext mathContext = MathContext.DECIMAL64;
    private final LinkedHashMap<String, BigDecimal> variables = new LinkedHashMap<>();
    private final Map<String, Function> functions = new LinkedHashMap();

    public static BigDecimal toBigDecimal(boolean z) {
        return z ? BigDecimal.ONE : BigDecimal.ZERO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Evaluator addFunction(String str, Function function) {
        Map<String, Function> map = this.functions;
        Pair pair = TuplesKt.to(str.toLowerCase(), function);
        map.put(pair.getFirst(), pair.getSecond());
        return this;
    }

    public final Evaluator define(String str, Expr expr) {
        String lowerCase = str.toLowerCase();
        BigDecimal bigDecimalEval = eval(expr);
        AbstractMap abstractMap = this.variables;
        Pair pair = TuplesKt.to(lowerCase, bigDecimalEval);
        abstractMap.put(pair.getFirst(), pair.getSecond());
        return this;
    }

    public final BigDecimal eval(Expr expr) {
        return (BigDecimal) expr.accept(this);
    }

    public final MathContext getMathContext$coeexpr_1_3_0_release() {
        return this.mathContext;
    }

    public final BigDecimal pow(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        int iSignum = bigDecimal2.signum();
        BigDecimal bigDecimalMultiply = bigDecimal2.multiply(BigDecimal.valueOf(iSignum));
        BigDecimal bigDecimal3 = BigDecimal.ONE;
        BigDecimal bigDecimalRemainder = bigDecimalMultiply.remainder(bigDecimal3);
        BigDecimal bigDecimalMultiply2 = bigDecimal.pow(bigDecimalMultiply.subtract(bigDecimalRemainder).intValueExact(), this.mathContext).multiply(new BigDecimal(Math.pow(bigDecimal.doubleValue(), bigDecimalRemainder.doubleValue())), this.mathContext);
        if (iSignum == -1) {
            bigDecimalMultiply2 = bigDecimal3.divide(bigDecimalMultiply2, this.mathContext.getPrecision(), RoundingMode.HALF_UP);
        }
        bigDecimalMultiply2.getClass();
        return bigDecimalMultiply2;
    }

    public final void setMathContext$coeexpr_1_3_0_release(MathContext mathContext) {
        this.mathContext = mathContext;
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitAssignExpr(AssignExpr assignExpr) {
        BigDecimal bigDecimalEval = eval(assignExpr.getValue());
        String lexeme = assignExpr.getName().getLexeme();
        AbstractMap abstractMap = this.variables;
        Pair pair = TuplesKt.to(lexeme, bigDecimalEval);
        abstractMap.put(pair.getFirst(), pair.getSecond());
        return bigDecimalEval;
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitBinaryExpr(BinaryExpr binaryExpr) {
        BigDecimal bigDecimalEval = eval(binaryExpr.getLeft());
        BigDecimal bigDecimalEval2 = eval(binaryExpr.getRight());
        switch (binaryExpr.getOperator().getType().ordinal()) {
            case 0:
                return bigDecimalEval.add(bigDecimalEval2);
            case 1:
                return bigDecimalEval.subtract(bigDecimalEval2);
            case 2:
                return bigDecimalEval.multiply(bigDecimalEval2);
            case 3:
                return bigDecimalEval.divide(bigDecimalEval2, this.mathContext);
            case 4:
                return bigDecimalEval.remainder(bigDecimalEval2, this.mathContext);
            case 5:
                return pow(bigDecimalEval, bigDecimalEval2);
            case 6:
            case 7:
            default:
                throw new ExpressionException("Invalid binary operator '" + binaryExpr.getOperator().getLexeme() + '\'');
            case 8:
                return toBigDecimal(Intrinsics.areEqual(bigDecimalEval, bigDecimalEval2));
            case 9:
                return toBigDecimal(!Intrinsics.areEqual(bigDecimalEval, bigDecimalEval2));
            case 10:
                return toBigDecimal(bigDecimalEval.compareTo(bigDecimalEval2) > 0);
            case 11:
                return toBigDecimal(bigDecimalEval.compareTo(bigDecimalEval2) >= 0);
            case 12:
                return toBigDecimal(bigDecimalEval.compareTo(bigDecimalEval2) < 0);
            case 13:
                return toBigDecimal(bigDecimalEval.compareTo(bigDecimalEval2) <= 0);
        }
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitCallExpr(CallExpr callExpr) {
        String name = callExpr.getName();
        Function function = this.functions.get(name.toLowerCase());
        if (function == null) {
            throw new ExpressionException("Undefined function '" + name + '\'');
        }
        List<Expr> arguments = callExpr.getArguments();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arguments, 10));
        Iterator<T> it = arguments.iterator();
        while (it.hasNext()) {
            arrayList.add(eval((Expr) it.next()));
        }
        return function.call(arrayList);
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitGroupingExpr(GroupingExpr groupingExpr) {
        return eval(groupingExpr.getExpression());
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitLogicalExpr(LogicalExpr logicalExpr) {
        Expr left = logicalExpr.getLeft();
        Expr right = logicalExpr.getRight();
        int iOrdinal = logicalExpr.getOperator().getType().ordinal();
        if (iOrdinal == 14) {
            return !Intrinsics.areEqual(eval(left), BigDecimal.ZERO) ? BigDecimal.ONE : toBigDecimal(!Intrinsics.areEqual(eval(right), r0));
        }
        if (iOrdinal == 15) {
            BigDecimal bigDecimalEval = eval(left);
            BigDecimal bigDecimal = BigDecimal.ZERO;
            return Intrinsics.areEqual(bigDecimalEval, bigDecimal) ? bigDecimal : toBigDecimal(!Intrinsics.areEqual(eval(right), bigDecimal));
        }
        throw new ExpressionException("Invalid logical operator '" + logicalExpr.getOperator().getLexeme() + '\'');
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitUnaryExpr(UnaryExpr unaryExpr) {
        BigDecimal bigDecimalEval = eval(unaryExpr.getRight());
        int iOrdinal = unaryExpr.getOperator().getType().ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 6) {
                return pow(bigDecimalEval, new BigDecimal(0.5d));
            }
            throw new ExpressionException("Invalid unary operator");
        }
        BigDecimal bigDecimalNegate = bigDecimalEval.negate();
        bigDecimalNegate.getClass();
        return bigDecimalNegate;
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitVariableExpr(VariableExpr variableExpr) {
        String lexeme = variableExpr.getName().getLexeme();
        BigDecimal bigDecimal = this.variables.get(lexeme.toLowerCase());
        if (bigDecimal != null) {
            return bigDecimal;
        }
        throw new ExpressionException("Undefined variable '" + lexeme + '\'');
    }

    @Override // com.coe.expr.internal.ExprVisitor
    public BigDecimal visitLiteralExpr(LiteralExpr literalExpr) {
        return literalExpr.getValue();
    }
}
