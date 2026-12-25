package com.oplus.systemui.qs.scenario.domain.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class PrivacyScenarioCapsuleViewModelImpl$capsuleState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        PrivacyScenarioCapsuleViewModelImpl$capsuleState$1 privacyScenarioCapsuleViewModelImpl$capsuleState$1 = new PrivacyScenarioCapsuleViewModelImpl$capsuleState$1(4, (Continuation) obj4);
        privacyScenarioCapsuleViewModelImpl$capsuleState$1.Z$0 = zBooleanValue;
        privacyScenarioCapsuleViewModelImpl$capsuleState$1.Z$1 = zBooleanValue2;
        privacyScenarioCapsuleViewModelImpl$capsuleState$1.Z$2 = zBooleanValue3;
        return privacyScenarioCapsuleViewModelImpl$capsuleState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z2) {
            return "SCENARIO_CAPSULE";
        }
        if (z || z3) {
            return "PRIVACY_CAPSULE";
        }
        return null;
    }
}
