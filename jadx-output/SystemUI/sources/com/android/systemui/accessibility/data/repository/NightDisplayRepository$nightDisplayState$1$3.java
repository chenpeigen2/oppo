package com.android.systemui.accessibility.data.repository;

import com.android.systemui.accessibility.data.model.NightDisplayChangeEvent;
import com.android.systemui.accessibility.data.model.NightDisplayState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NightDisplayRepository$nightDisplayState$1$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NightDisplayRepository$nightDisplayState$1$3 nightDisplayRepository$nightDisplayState$1$3 = new NightDisplayRepository$nightDisplayState$1$3(3, (Continuation) obj3);
        nightDisplayRepository$nightDisplayState$1$3.L$0 = (NightDisplayState) obj;
        nightDisplayRepository$nightDisplayState$1$3.L$1 = (NightDisplayChangeEvent) obj2;
        return nightDisplayRepository$nightDisplayState$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NightDisplayState nightDisplayState = (NightDisplayState) this.L$0;
        NightDisplayChangeEvent nightDisplayChangeEvent = (NightDisplayChangeEvent) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (nightDisplayChangeEvent instanceof NightDisplayChangeEvent.OnActivatedChanged) {
            return NightDisplayState.copy$default(nightDisplayState, 0, ((NightDisplayChangeEvent.OnActivatedChanged) nightDisplayChangeEvent).isActivated, null, null, false, false, 61);
        }
        if (nightDisplayChangeEvent instanceof NightDisplayChangeEvent.OnAutoModeChanged) {
            return NightDisplayState.copy$default(nightDisplayState, ((NightDisplayChangeEvent.OnAutoModeChanged) nightDisplayChangeEvent).getAutoMode(), false, null, null, false, false, 62);
        }
        if (nightDisplayChangeEvent instanceof NightDisplayChangeEvent.OnCustomStartTimeChanged) {
            return NightDisplayState.copy$default(nightDisplayState, 0, false, ((NightDisplayChangeEvent.OnCustomStartTimeChanged) nightDisplayChangeEvent).getStartTime(), null, false, false, 59);
        }
        if (nightDisplayChangeEvent instanceof NightDisplayChangeEvent.OnCustomEndTimeChanged) {
            return NightDisplayState.copy$default(nightDisplayState, 0, false, null, ((NightDisplayChangeEvent.OnCustomEndTimeChanged) nightDisplayChangeEvent).getEndTime(), false, false, 55);
        }
        if (nightDisplayChangeEvent instanceof NightDisplayChangeEvent.OnForceAutoModeChanged) {
            return NightDisplayState.copy$default(nightDisplayState, 0, false, null, null, ((NightDisplayChangeEvent.OnForceAutoModeChanged) nightDisplayChangeEvent).getShouldForceAutoMode(), false, 47);
        }
        if (nightDisplayChangeEvent instanceof NightDisplayChangeEvent.OnLocationEnabledChanged) {
            return NightDisplayState.copy$default(nightDisplayState, 0, false, null, null, false, ((NightDisplayChangeEvent.OnLocationEnabledChanged) nightDisplayChangeEvent).getLocationEnabled(), 31);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
