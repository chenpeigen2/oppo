package com.coe.expr;

import com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository;
import com.coe.expr.internal.Evaluator;
import com.coe.expr.internal.Expr;
import com.coe.expr.internal.Function;
import com.coe.expr.internal.Parser;
import com.coe.expr.internal.Scanner;
import java.lang.invoke.VarHandle;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Expressions {
    private final HashMap<String, Expr> cacheExpr;
    private final Evaluator evaluator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$1, reason: invalid class name */
    public final class AnonymousClass1 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).abs();
            }
            throw new ExpressionException("abs requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$10, reason: invalid class name */
    public final class AnonymousClass10 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.cos(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("cos requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$11, reason: invalid class name */
    public final class AnonymousClass11 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.cosh(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("cosh requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$12, reason: invalid class name */
    public final class AnonymousClass12 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.exp(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("exp requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$13, reason: invalid class name */
    public final class AnonymousClass13 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.expm1(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("expm1 requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$14, reason: invalid class name */
    public final class AnonymousClass14 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).setScale(0, RoundingMode.FLOOR);
            }
            throw new ExpressionException("floor requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$15, reason: invalid class name */
    public final class AnonymousClass15 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.log(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("ln requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$16, reason: invalid class name */
    public final class AnonymousClass16 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.log10(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("log10 requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$17, reason: invalid class name */
    public final class AnonymousClass17 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.log(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()) / Math.log(2.0d));
            }
            throw new ExpressionException("log2 requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$18, reason: invalid class name */
    public final class AnonymousClass18 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.log1p(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("log1p requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$19, reason: invalid class name */
    public final class AnonymousClass19 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() != 1) {
                throw new ExpressionException("not requires one argument");
            }
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
            BigDecimal bigDecimal = BigDecimal.ZERO;
            return Intrinsics.areEqual(objFirst, bigDecimal) ? BigDecimal.ONE : bigDecimal;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$2, reason: invalid class name */
    public final class AnonymousClass2 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.acos(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("acos requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$20, reason: invalid class name */
    public final class AnonymousClass20 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(list.size()))) {
                return ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).setScale(list.size() == 2 ? ((BigDecimal) CollectionsKt___CollectionsKt.last((List) list)).intValue() : 0, RoundingMode.HALF_UP);
            }
            throw new ExpressionException("round requires either one or two arguments");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$21, reason: invalid class name */
    public final class AnonymousClass21 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() != 1) {
                throw new ExpressionException("sign requires one argument");
            }
            BigDecimal bigDecimal = (BigDecimal) CollectionsKt___CollectionsKt.first((List) list);
            BigDecimal bigDecimal2 = BigDecimal.ZERO;
            return bigDecimal.compareTo(bigDecimal2) > 0 ? BigDecimal.ONE : ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).compareTo(bigDecimal2) < 0 ? new BigDecimal(-1) : bigDecimal2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$22, reason: invalid class name */
    public final class AnonymousClass22 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.sin(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("sin requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$23, reason: invalid class name */
    public final class AnonymousClass23 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.sinh(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("sinh requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$24, reason: invalid class name */
    public final class AnonymousClass24 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.sqrt(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("sqrt requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$25, reason: invalid class name */
    public final class AnonymousClass25 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.tan(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("tan requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$26, reason: invalid class name */
    public final class AnonymousClass26 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.tanh(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("tanh requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$27, reason: invalid class name */
    public final class AnonymousClass27 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).setScale(0, RoundingMode.DOWN);
            }
            throw new ExpressionException("trunc requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$28, reason: invalid class name */
    public final class AnonymousClass28 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.isEmpty()) {
                throw new ExpressionException("sum requires at least one argument");
            }
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Empty collection can't be reduced.");
                return null;
            }
            Object next = it.next();
            while (it.hasNext()) {
                next = ((BigDecimal) next).add((BigDecimal) it.next());
            }
            return (BigDecimal) next;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$29, reason: invalid class name */
    public final class AnonymousClass29 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.isEmpty()) {
                throw new ExpressionException("min requires at least one argument");
            }
            Comparable comparableMinOrNull = CollectionsKt___CollectionsKt.minOrNull((Iterable<? extends Comparable>) list);
            comparableMinOrNull.getClass();
            return (BigDecimal) comparableMinOrNull;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$3, reason: invalid class name */
    public final class AnonymousClass3 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() != 1) {
                throw new ExpressionException("acosh requires one argument");
            }
            return new BigDecimal(Math.log(Math.sqrt(Math.pow(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue(), 2.0d) - 1.0d) + ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$30, reason: invalid class name */
    public final class AnonymousClass30 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.isEmpty()) {
                throw new ExpressionException("max requires at least one argument");
            }
            Comparable comparableMaxOrNull = CollectionsKt___CollectionsKt.maxOrNull((Iterable<? extends Comparable>) list);
            comparableMaxOrNull.getClass();
            return (BigDecimal) comparableMaxOrNull;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$31, reason: invalid class name */
    public final class AnonymousClass31 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            return !Intrinsics.areEqual(list.get(0), BigDecimal.ZERO) ? list.get(1) : list.get(2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$32, reason: invalid class name */
    public final class AnonymousClass32 extends Function {
        public /* synthetic */ Expressions this$0;

        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            Expressions expressions = this.this$0;
            return new BigDecimal(Math.random()).multiply((list.isEmpty() || ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).compareTo(BigDecimal.ZERO) == 0) ? BigDecimal.ONE : (BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).setScale(expressions.evaluator.getMathContext$coeexpr_1_3_0_release().getPrecision(), expressions.evaluator.getMathContext$coeexpr_1_3_0_release().getRoundingMode());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$4, reason: invalid class name */
    public final class AnonymousClass4 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.asin(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("asin requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$5, reason: invalid class name */
    public final class AnonymousClass5 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() != 1) {
                throw new ExpressionException("asinh requires one argument");
            }
            return new BigDecimal(Math.log(Math.sqrt(Math.pow(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue(), 2.0d) + 1.0d) + ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$6, reason: invalid class name */
    public final class AnonymousClass6 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.atan(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("atan requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$7, reason: invalid class name */
    public final class AnonymousClass7 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.log((((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue() + 1.0d) / (1.0d - ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue())) * 0.5d);
            }
            throw new ExpressionException("atanh requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$8, reason: invalid class name */
    public final class AnonymousClass8 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return new BigDecimal(Math.cbrt(((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).doubleValue()));
            }
            throw new ExpressionException("cbrt requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$9, reason: invalid class name */
    public final class AnonymousClass9 extends Function {
        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            if (list.size() == 1) {
                return ((BigDecimal) CollectionsKt___CollectionsKt.first((List) list)).setScale(0, RoundingMode.CEILING);
            }
            throw new ExpressionException("ceil requires one argument");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.expr.Expressions$addFunction$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class C19251 extends Function {
        public /* synthetic */ Function1 $func;

        @Override // com.coe.expr.internal.Function
        public BigDecimal call(List<? extends BigDecimal> list) {
            return (BigDecimal) this.$func.invoke(list);
        }
    }

    public Expressions() {
        Evaluator evaluator = new Evaluator();
        this.evaluator = evaluator;
        this.cacheExpr = new HashMap<>();
        define("pi", 3.141592653589793d);
        define("e", 2.718281828459045d);
        evaluator.addFunction("abs", new AnonymousClass1());
        evaluator.addFunction("acos", new AnonymousClass2());
        evaluator.addFunction("acosh", new AnonymousClass3());
        evaluator.addFunction("asin", new AnonymousClass4());
        evaluator.addFunction("asinh", new AnonymousClass5());
        evaluator.addFunction("atan", new AnonymousClass6());
        evaluator.addFunction("atanh", new AnonymousClass7());
        evaluator.addFunction("cbrt", new AnonymousClass8());
        evaluator.addFunction("ceil", new AnonymousClass9());
        evaluator.addFunction("cos", new AnonymousClass10());
        evaluator.addFunction("cosh", new AnonymousClass11());
        evaluator.addFunction("exp", new AnonymousClass12());
        evaluator.addFunction("expm1", new AnonymousClass13());
        evaluator.addFunction("floor", new AnonymousClass14());
        evaluator.addFunction("ln", new AnonymousClass15());
        evaluator.addFunction("log10", new AnonymousClass16());
        evaluator.addFunction("log2", new AnonymousClass17());
        evaluator.addFunction("log1p", new AnonymousClass18());
        evaluator.addFunction("not", new AnonymousClass19());
        evaluator.addFunction("round", new AnonymousClass20());
        evaluator.addFunction("sign", new AnonymousClass21());
        evaluator.addFunction("sin", new AnonymousClass22());
        evaluator.addFunction("sinh", new AnonymousClass23());
        evaluator.addFunction("sqrt", new AnonymousClass24());
        evaluator.addFunction("tan", new AnonymousClass25());
        evaluator.addFunction("tanh", new AnonymousClass26());
        evaluator.addFunction("trunc", new AnonymousClass27());
        evaluator.addFunction("sum", new AnonymousClass28());
        evaluator.addFunction(ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MIN, new AnonymousClass29());
        evaluator.addFunction(ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MAX, new AnonymousClass30());
        evaluator.addFunction("if", new AnonymousClass31());
        AnonymousClass32 anonymousClass32 = new AnonymousClass32();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        evaluator.addFunction("random", anonymousClass32);
    }

    public final Expressions addFunction(String str, Function1 function1) {
        Evaluator evaluator = this.evaluator;
        C19251 c19251 = new C19251();
        c19251.$func = function1;
        VarHandle.storeStoreFence();
        evaluator.addFunction(str, c19251);
        return this;
    }

    public final Expressions define(String str, String str2) {
        this.evaluator.define(str, parse(str2));
        return this;
    }

    public final BigDecimal eval(String str) {
        return this.evaluator.eval(parse(str));
    }

    public final String evalToString(String str) {
        String message;
        try {
            String engineeringString = this.evaluator.eval(parse(str)).round(this.evaluator.getMathContext$coeexpr_1_3_0_release()).stripTrailingZeros().toEngineeringString();
            engineeringString.getClass();
            return engineeringString;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null && (message = cause.getMessage()) != null) {
                return message;
            }
            String message2 = th.getMessage();
            return message2 == null ? "unknown error" : message2;
        }
    }

    public final BigDecimal evalWithCache(String str) {
        Expr expr;
        if (this.cacheExpr.get(str) != null) {
            Expr expr2 = this.cacheExpr.get(str);
            expr2.getClass();
            expr = expr2;
        } else {
            Expr expr3 = parse(str);
            this.cacheExpr.put(str, expr3);
            expr = expr3;
        }
        return this.evaluator.eval(expr);
    }

    public final int getPrecision() {
        return this.evaluator.getMathContext$coeexpr_1_3_0_release().getPrecision();
    }

    public final RoundingMode getRoundingMode() {
        return this.evaluator.getMathContext$coeexpr_1_3_0_release().getRoundingMode();
    }

    public final Expr parse(String str) {
        return new Parser(new Scanner(str, this.evaluator.getMathContext$coeexpr_1_3_0_release()).scanTokens()).parse();
    }

    public final Expressions setPrecision(int i) {
        this.evaluator.setMathContext$coeexpr_1_3_0_release(new MathContext(i, getRoundingMode()));
        return this;
    }

    public final Expressions setRoundingMode(RoundingMode roundingMode) {
        this.evaluator.setMathContext$coeexpr_1_3_0_release(new MathContext(getPrecision(), roundingMode));
        return this;
    }

    public final Expressions define(String str, double d) {
        define(str, String.valueOf(d));
        return this;
    }

    public final Expressions define(String str, BigDecimal bigDecimal) {
        define(str, bigDecimal.toPlainString());
        return this;
    }

    public final Expressions define(String str, long j) {
        define(str, String.valueOf(j));
        return this;
    }

    public final Expressions addFunction(String str, Function function) {
        this.evaluator.addFunction(str, function);
        return this;
    }
}
