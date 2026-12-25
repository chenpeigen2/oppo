package com.oplus.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.ClockSize;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardClockViewModel$clockSizeStateFlow$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        OplusKeyguardClockViewModel$clockSizeStateFlow$1 oplusKeyguardClockViewModel$clockSizeStateFlow$1 = new OplusKeyguardClockViewModel$clockSizeStateFlow$1(4, (Continuation) obj4);
        oplusKeyguardClockViewModel$clockSizeStateFlow$1.L$0 = (ClockSize) obj;
        oplusKeyguardClockViewModel$clockSizeStateFlow$1.L$1 = (ILockScreenExtStateController.ExtStateEvent) obj2;
        oplusKeyguardClockViewModel$clockSizeStateFlow$1.Z$0 = zBooleanValue;
        return oplusKeyguardClockViewModel$clockSizeStateFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClockSize clockSize = (ClockSize) this.L$0;
        ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) this.L$1;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new Triple(clockSize, extStateEvent, Boxing.boxBoolean(z));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
