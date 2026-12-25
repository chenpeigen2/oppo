package com.android.systemui.accessibility.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow[] $flows;
    final /* synthetic */ Function1 $getTargetsBlock$inlined;
    final /* synthetic */ int $shortcutType$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Object[this.$flows.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function1 $getTargetsBlock$inlined;
        final /* synthetic */ int $shortcutType$inlined;
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation, Function1 function1) {
            super(3, continuation);
            this.$getTargetsBlock$inlined = function1;
            this.$shortcutType$inlined = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Function1 function1 = this.$getTargetsBlock$inlined;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$shortcutType$inlined, (Continuation) obj3, function1);
            anonymousClass2.L$0 = (FlowCollector) obj;
            anonymousClass2.L$1 = (Object[]) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object objInvoke = this.$getTargetsBlock$inlined.invoke(Boxing.boxInt(this.$shortcutType$inlined));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.L$2 = SpillingKt.nullOutSpilledVariable(this);
                this.L$3 = SpillingKt.nullOutSpilledVariable(objArr);
                this.L$4 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.I$0 = 0;
                this.label = 1;
                if (flowCollector.emit(objInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1(Flow[] flowArr, Continuation continuation, Function1 function1, int i) {
        super(2, continuation);
        this.$flows = flowArr;
        this.$getTargetsBlock$inlined = function1;
        this.$shortcutType$inlined = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1 accessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1 = new AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1(this.$flows, continuation, this.$getTargetsBlock$inlined, this.$shortcutType$inlined);
        accessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1.L$0 = obj;
        return accessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow[] flowArr = this.$flows;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$flows = flowArr;
            VarHandle.storeStoreFence();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$shortcutType$inlined, null, this.$getTargetsBlock$inlined);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (CombineKt.combineInternal(flowCollector, flowArr, anonymousClass1, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
