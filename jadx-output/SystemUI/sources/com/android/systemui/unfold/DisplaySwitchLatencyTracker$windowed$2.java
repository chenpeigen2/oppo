package com.android.systemui.unfold;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DisplaySwitchLatencyTracker$windowed$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $size;
    final /* synthetic */ Flow $this_windowed;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$windowed$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ ArrayDeque $result;
        public /* synthetic */ int $size;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ArrayDeque arrayDeque = this.$result;
            if (arrayDeque.getSize() == this.$size) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(obj);
            Object objEmit = this.$$this$flow.emit(CollectionsKt___CollectionsKt.toList(arrayDeque), continuation);
            return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaySwitchLatencyTracker$windowed$2(int i, Flow flow, Continuation continuation) {
        super(2, continuation);
        this.$size = i;
        this.$this_windowed = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplaySwitchLatencyTracker$windowed$2 displaySwitchLatencyTracker$windowed$2 = new DisplaySwitchLatencyTracker$windowed$2(this.$size, this.$this_windowed, continuation);
        displaySwitchLatencyTracker$windowed$2.L$0 = obj;
        return displaySwitchLatencyTracker$windowed$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplaySwitchLatencyTracker$windowed$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayDeque arrayDeque = new ArrayDeque(this.$size);
            Flow flow = this.$this_windowed;
            int i2 = this.$size;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$result = arrayDeque;
            anonymousClass1.$size = i2;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayDeque);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
