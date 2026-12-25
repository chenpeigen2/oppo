package com.oplus.systemui.keyguard.helper;

import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusKeyguardBottomAreaColorHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1(OplusKeyguardBottomAreaColorHelper oplusKeyguardBottomAreaColorHelper, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardBottomAreaColorHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1 oplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1 = new OplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1(this.this$0, continuation);
        oplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1.L$0 = obj;
        return oplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardBottomAreaColorHelper$startNotificationExtStateEventObserver$1) create((ILockScreenExtStateController.ExtStateEvent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusKeyguardBottomAreaColorHelper.access$handleExtStateEvent(this.this$0, extStateEvent);
        return Unit.INSTANCE;
    }
}
