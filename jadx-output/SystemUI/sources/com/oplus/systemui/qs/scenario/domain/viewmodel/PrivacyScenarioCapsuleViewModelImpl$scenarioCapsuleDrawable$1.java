package com.oplus.systemui.qs.scenario.domain.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class PrivacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1 extends SuspendLambda implements Function5 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ PrivacyScenarioCapsuleViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl, Continuation continuation) {
        super(5, continuation);
        this.this$0 = privacyScenarioCapsuleViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        PrivacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1 privacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1 = new PrivacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1(this.this$0, (Continuation) obj5);
        privacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1.Z$0 = zBooleanValue;
        privacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1.Z$1 = zBooleanValue2;
        privacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1.Z$2 = zBooleanValue3;
        privacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1.Z$3 = zBooleanValue4;
        return privacyScenarioCapsuleViewModelImpl$scenarioCapsuleDrawable$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            return this.this$0.getGlobalThemeBackground();
        }
        if (z3) {
            return FlowKt.flowOf(this.this$0.getNormalDrawable());
        }
        PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl = this.this$0;
        return !z2 ? privacyScenarioCapsuleViewModelImpl.getBlurBackground() : z4 ? privacyScenarioCapsuleViewModelImpl.getLightOsFluidGlassBackground() : FlowKt.flowOf(privacyScenarioCapsuleViewModelImpl.getNormalDrawable());
    }
}
