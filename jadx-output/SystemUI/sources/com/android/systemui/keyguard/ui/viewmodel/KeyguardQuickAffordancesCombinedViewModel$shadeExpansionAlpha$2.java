package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        KeyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2 keyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2 = new KeyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2(3, (Continuation) obj3);
        keyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2.Z$0 = zBooleanValue;
        keyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2.F$0 = fFloatValue;
        return keyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxFloat(z ? 1.0f - f : 0.0f);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
