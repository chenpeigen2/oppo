package com.android.systemui.unfold.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, Continuation continuation) {
        super(1, continuation);
        this.this$0 = foldableDisplaySwitchTrackingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor = this.this$0;
            this.label = 1;
            if (FoldableDisplaySwitchTrackingInteractor.access$waitForGoToSleepWithScreenOff(foldableDisplaySwitchTrackingInteractor, this) == coroutine_suspended) {
                return coroutine_suspended;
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
