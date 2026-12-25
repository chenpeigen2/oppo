package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1 extends SuspendLambda implements Function6 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    float F$3;
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    public KeyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        float fFloatValue = ((Number) obj3).floatValue();
        float fFloatValue2 = ((Number) obj4).floatValue();
        float fFloatValue3 = ((Number) obj5).floatValue();
        KeyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1 keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1 = new KeyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1((Continuation) obj6);
        keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1.L$0 = (FlowCollector) obj;
        keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1.Z$0 = zBooleanValue;
        keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1.F$0 = fFloatValue;
        keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1.F$1 = fFloatValue2;
        keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1.F$2 = fFloatValue3;
        return keyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        boolean z = this.Z$0;
        float f = this.F$0;
        float f2 = this.F$1;
        float f3 = this.F$2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!z) {
                float fConstrainedMap = 1.0f - MathUtils.constrainedMap(0.0f, 1.0f, 0.0f, 0.2f, Math.max(Math.max(f, f2), f3));
                Float fBoxFloat = Boxing.boxFloat(fConstrainedMap);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.Z$0 = z;
                this.F$0 = f;
                this.F$1 = f2;
                this.F$2 = f3;
                this.F$3 = fConstrainedMap;
                this.label = 1;
                if (flowCollector.emit(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
