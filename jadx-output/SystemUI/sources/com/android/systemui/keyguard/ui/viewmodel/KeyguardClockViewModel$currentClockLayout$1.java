package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardClockViewModel$currentClockLayout$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        KeyguardClockViewModel$currentClockLayout$1 keyguardClockViewModel$currentClockLayout$1 = new KeyguardClockViewModel$currentClockLayout$1(5, (Continuation) obj5);
        keyguardClockViewModel$currentClockLayout$1.Z$0 = zBooleanValue;
        keyguardClockViewModel$currentClockLayout$1.Z$1 = zBooleanValue2;
        keyguardClockViewModel$currentClockLayout$1.Z$2 = zBooleanValue3;
        keyguardClockViewModel$currentClockLayout$1.L$0 = (ClockController) obj4;
        return keyguardClockViewModel$currentClockLayout$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClockConfig config;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        ClockController clockController = (ClockController) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (clockController == null || (config = clockController.getConfig()) == null || !config.getUseCustomClockScene()) ? (z3 || !z2) ? (z3 || !z) ? !z3 ? KeyguardClockViewModel.ClockLayout.SPLIT_SHADE_SMALL_CLOCK : z ? KeyguardClockViewModel.ClockLayout.LARGE_CLOCK : KeyguardClockViewModel.ClockLayout.SMALL_CLOCK : KeyguardClockViewModel.ClockLayout.SPLIT_SHADE_LARGE_CLOCK : KeyguardClockViewModel.ClockLayout.LARGE_CLOCK : (z3 || !z2) ? (z3 || !z) ? !z3 ? KeyguardClockViewModel.ClockLayout.SPLIT_SHADE_SMALL_CLOCK : z ? KeyguardClockViewModel.ClockLayout.WEATHER_LARGE_CLOCK : KeyguardClockViewModel.ClockLayout.SMALL_CLOCK : KeyguardClockViewModel.ClockLayout.SPLIT_SHADE_WEATHER_LARGE_CLOCK : KeyguardClockViewModel.ClockLayout.WEATHER_LARGE_CLOCK;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
