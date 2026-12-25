package com.android.systemui.log.table;

import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DiffableExtensionsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$10, reason: invalid class name */
    final class AnonymousClass10 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnName;
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
            this.$columnName = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
            anonymousClass10.L$0 = (String) obj;
            anonymousClass10.L$1 = (String) obj2;
            return anonymousClass10.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(str, str2)) {
                this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, str2);
            }
            return str2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$11, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$12, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass12 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnName;
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ float F$0;
        /* synthetic */ float F$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
            this.$columnName = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            float fFloatValue = ((Number) obj).floatValue();
            float fFloatValue2 = ((Number) obj2).floatValue();
            AnonymousClass12 anonymousClass12 = new AnonymousClass12(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
            anonymousClass12.F$0 = fFloatValue;
            anonymousClass12.F$1 = fFloatValue2;
            return anonymousClass12.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            float f2 = this.F$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (f != f2) {
                this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, f2);
            }
            return Boxing.boxFloat(f2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$13, reason: invalid class name */
    final /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$14, reason: invalid class name */
    final class AnonymousClass14 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnName;
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
            this.$columnName = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass14 anonymousClass14 = new AnonymousClass14(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
            anonymousClass14.L$0 = (List) obj;
            anonymousClass14.L$1 = (List) obj2;
            return anonymousClass14.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(list, list2)) {
                this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, list2.toString());
            }
            return list2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TableLogBuffer tableLogBuffer, String str, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$tableLogBuffer, this.$columnPrefix, (Continuation) obj3);
            anonymousClass2.L$0 = (Diffable) obj;
            anonymousClass2.L$1 = (Diffable) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Diffable diffable = (Diffable) this.L$0;
            Diffable diffable2 = (Diffable) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$tableLogBuffer.logDiffs(this.$columnPrefix, diffable, diffable2);
            return diffable2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$3, reason: invalid class name */
    /* loaded from: classes.dex */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$4, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnName;
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
            this.$columnName = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
            anonymousClass4.Z$0 = zBooleanValue;
            anonymousClass4.Z$1 = zBooleanValue2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z != z2) {
                this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, z2);
            }
            return Boxing.boxBoolean(z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$5, reason: invalid class name */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$6, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnName;
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
            this.$columnName = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
            anonymousClass6.I$0 = iIntValue;
            anonymousClass6.I$1 = iIntValue2;
            return anonymousClass6.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            int i2 = this.I$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (i != i2) {
                this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, Boxing.boxInt(i2));
            }
            return Boxing.boxInt(i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$7, reason: invalid class name */
    final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$8, reason: invalid class name */
    final class AnonymousClass8 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $columnName;
        final /* synthetic */ String $columnPrefix;
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.$tableLogBuffer = tableLogBuffer;
            this.$columnPrefix = str;
            this.$columnName = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
            anonymousClass8.L$0 = (Integer) obj;
            anonymousClass8.L$1 = (Integer) obj2;
            return anonymousClass8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num = (Integer) this.L$0;
            Integer num2 = (Integer) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(num, num2)) {
                this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, num2);
            }
            return num2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.table.DiffableExtensionsKt$logDiffsForTable$9, reason: invalid class name */
    final /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Function0) this.receiver).invoke();
        }
    }

    public static final Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, Integer num) {
        DiffableExtensionsKt$$ExternalSyntheticLambda1 diffableExtensionsKt$$ExternalSyntheticLambda1 = new DiffableExtensionsKt$$ExternalSyntheticLambda1(1);
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$2 = str2;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$3 = num;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass7(1, diffableExtensionsKt$$ExternalSyntheticLambda1, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0$7(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass8(tableLogBuffer, str, str2, null));
    }

    public static final Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, boolean z) {
        DiffableExtensionsKt$$ExternalSyntheticLambda0 diffableExtensionsKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKt$$ExternalSyntheticLambda0();
        diffableExtensionsKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKt$$ExternalSyntheticLambda0.f$3 = z;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass3(1, diffableExtensionsKt$$ExternalSyntheticLambda0, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0$3(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass4(tableLogBuffer, str, str2, null));
    }

    public static final Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, int i) {
        DiffableExtensionsKt$$ExternalSyntheticLambda2 diffableExtensionsKt$$ExternalSyntheticLambda2 = new DiffableExtensionsKt$$ExternalSyntheticLambda2();
        diffableExtensionsKt$$ExternalSyntheticLambda2.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda2.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda2.f$2 = str2;
        diffableExtensionsKt$$ExternalSyntheticLambda2.f$3 = i;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass5(1, diffableExtensionsKt$$ExternalSyntheticLambda2, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0$5(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass6(tableLogBuffer, str, str2, null));
    }

    public static final <T extends Diffable> Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, T t) {
        DiffableExtensionsKt$$ExternalSyntheticLambda4 diffableExtensionsKt$$ExternalSyntheticLambda4 = new DiffableExtensionsKt$$ExternalSyntheticLambda4();
        diffableExtensionsKt$$ExternalSyntheticLambda4.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda4.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda4.f$2 = t;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass1(1, diffableExtensionsKt$$ExternalSyntheticLambda4, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass2(tableLogBuffer, str, null));
    }

    public static final Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, String str3) {
        DiffableExtensionsKt$$ExternalSyntheticLambda1 diffableExtensionsKt$$ExternalSyntheticLambda1 = new DiffableExtensionsKt$$ExternalSyntheticLambda1(0);
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$2 = str2;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$3 = str3;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass9(1, diffableExtensionsKt$$ExternalSyntheticLambda1, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0$9(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass10(tableLogBuffer, str, str2, null));
    }

    public static final Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, float f) {
        DiffableExtensionsKt$$ExternalSyntheticLambda5 diffableExtensionsKt$$ExternalSyntheticLambda5 = new DiffableExtensionsKt$$ExternalSyntheticLambda5();
        diffableExtensionsKt$$ExternalSyntheticLambda5.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda5.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda5.f$2 = str2;
        diffableExtensionsKt$$ExternalSyntheticLambda5.f$3 = f;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass11(1, diffableExtensionsKt$$ExternalSyntheticLambda5, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0$11(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass12(tableLogBuffer, str, str2, null));
    }

    public static final <T> Flow logDiffsForTable(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, List<? extends T> list) {
        DiffableExtensionsKt$$ExternalSyntheticLambda1 diffableExtensionsKt$$ExternalSyntheticLambda1 = new DiffableExtensionsKt$$ExternalSyntheticLambda1(2);
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$0 = tableLogBuffer;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$1 = str;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$2 = str2;
        diffableExtensionsKt$$ExternalSyntheticLambda1.f$3 = list;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new AnonymousClass13(1, diffableExtensionsKt$$ExternalSyntheticLambda1, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffsForTable$suspendConversion0$13(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new AnonymousClass14(tableLogBuffer, str, str2, null));
    }
}
