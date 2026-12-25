package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class StatusBarVisibilityInteractor$currentKeyguardState$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StatusBarVisibilityInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarVisibilityInteractor$currentKeyguardState$1(StatusBarVisibilityInteractor statusBarVisibilityInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarVisibilityInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarVisibilityInteractor$currentKeyguardState$1 statusBarVisibilityInteractor$currentKeyguardState$1 = new StatusBarVisibilityInteractor$currentKeyguardState$1(this.this$0, continuation);
        statusBarVisibilityInteractor$currentKeyguardState$1.L$0 = obj;
        return statusBarVisibilityInteractor$currentKeyguardState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StatusBarVisibilityInteractor$currentKeyguardState$1) create((KeyguardState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardState keyguardState = (KeyguardState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.tableLogger.logChange("", StatusBarVisibilityInteractor.COL_KEYGUARD_STATE, keyguardState.name(), false);
        return Unit.INSTANCE;
    }
}
