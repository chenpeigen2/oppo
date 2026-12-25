package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.bouncer.shared.model.BouncerInputSide;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class BouncerInteractor$preferredBouncerInputSide$1 extends SuspendLambda implements Function3 {
    int label;
    final /* synthetic */ BouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerInteractor$preferredBouncerInputSide$1(BouncerInteractor bouncerInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = bouncerInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new BouncerInteractor$preferredBouncerInputSide$1(this.this$0, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        BouncerInputSide preferredInputSideSetting = this.this$0.repository.getPreferredInputSideSetting();
        if (preferredInputSideSetting != null) {
            return preferredInputSideSetting;
        }
        if (this.this$0.repository.isUserSwitcherEnabledInConfig()) {
            return BouncerInputSide.RIGHT;
        }
        if (this.this$0.repository.isOneHandedBouncerSupportedInConfig()) {
            return BouncerInputSide.LEFT;
        }
        return null;
    }
}
