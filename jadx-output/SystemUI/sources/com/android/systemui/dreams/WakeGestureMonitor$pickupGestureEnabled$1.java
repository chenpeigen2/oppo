package com.android.systemui.dreams;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class WakeGestureMonitor$pickupGestureEnabled$1 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ WakeGestureMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WakeGestureMonitor$pickupGestureEnabled$1(WakeGestureMonitor wakeGestureMonitor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wakeGestureMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WakeGestureMonitor$pickupGestureEnabled$1 wakeGestureMonitor$pickupGestureEnabled$1 = new WakeGestureMonitor$pickupGestureEnabled$1(this.this$0, continuation);
        wakeGestureMonitor$pickupGestureEnabled$1.I$0 = ((Number) obj).intValue();
        return wakeGestureMonitor$pickupGestureEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WakeGestureMonitor$pickupGestureEnabled$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return WakeGestureMonitor.access$isPickupEnabledForUser(this.this$0, i);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
