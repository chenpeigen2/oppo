package com.oplus.systemui.qs.scenario.domain.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class PrivacyScenarioCapsuleViewModelImpl$showSecurity$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ PrivacyScenarioCapsuleViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyScenarioCapsuleViewModelImpl$showSecurity$2(PrivacyScenarioCapsuleViewModelImpl privacyScenarioCapsuleViewModelImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = privacyScenarioCapsuleViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PrivacyScenarioCapsuleViewModelImpl$showSecurity$2 privacyScenarioCapsuleViewModelImpl$showSecurity$2 = new PrivacyScenarioCapsuleViewModelImpl$showSecurity$2(this.this$0, continuation);
        privacyScenarioCapsuleViewModelImpl$showSecurity$2.Z$0 = ((Boolean) obj).booleanValue();
        return privacyScenarioCapsuleViewModelImpl$showSecurity$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((PrivacyScenarioCapsuleViewModelImpl$showSecurity$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        PrivacyScenarioCapsuleViewModelImpl.updatePrivacyAppName$default(this.this$0, null, z, 1);
        PrivacyScenarioCapsuleViewModelImpl.updatePrivacyPermGroup$default(this.this$0, null, z, 1);
        PrivacyScenarioCapsuleViewModelImpl.updateShowSpacer$default(this.this$0, null, z, 1);
        return Unit.INSTANCE;
    }
}
