package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1 extends SuspendLambda implements Function4 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1 deviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1 = new DeviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1(4, (Continuation) obj4);
        deviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1.Z$0 = zBooleanValue;
        deviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1.F$0 = fFloatValue;
        deviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1.F$1 = fFloatValue2;
        return deviceEntryIconViewModel$alphaMultiplierFromShadeExpansion$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        float f = this.F$0;
        float f2 = this.F$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float f3 = 1.0f;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f2 * 2.0f, 0.0f, 1.0f);
        if (!z) {
            f3 = (1.0f - fCoerceIn) * (1.0f - f);
        }
        return Boxing.boxFloat(f3);
    }
}
