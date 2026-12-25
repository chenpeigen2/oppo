package com.oplus.systemui.statusbar.clock;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class ClockSecondsController$showSeconds$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ ClockSecondsController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockSecondsController$showSeconds$1(ClockSecondsController clockSecondsController, Continuation continuation) {
        super(5, continuation);
        this.this$0 = clockSecondsController;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        ClockSecondsController$showSeconds$1 clockSecondsController$showSeconds$1 = new ClockSecondsController$showSeconds$1(this.this$0, (Continuation) obj5);
        clockSecondsController$showSeconds$1.L$0 = (Pair) obj;
        clockSecondsController$showSeconds$1.Z$0 = zBooleanValue;
        clockSecondsController$showSeconds$1.Z$1 = zBooleanValue2;
        clockSecondsController$showSeconds$1.Z$2 = zBooleanValue3;
        return clockSecondsController$showSeconds$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        boolean zIsOplusFiveMinutesActive = this.Z$0;
        boolean z = this.Z$1;
        boolean z2 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iIntValue = ((Number) pair.component1()).intValue();
        long jLongValue = ((Number) pair.component2()).longValue();
        if (z) {
            zIsOplusFiveMinutesActive = false;
        } else if (iIntValue == 1) {
            this.this$0.getClass();
            zIsOplusFiveMinutesActive = ClockSecondsController.isOplusFiveMinutesActive(jLongValue);
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(zIsOplusFiveMinutesActive);
        boolBoxBoolean.getClass();
        if (z2) {
            return null;
        }
        return boolBoxBoolean;
    }
}
