package com.oplus.systemui.notification.mediapanel.aon;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class AodMediaAonNewController$delayDetectForCapsule$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $delay;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AodMediaAonNewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodMediaAonNewController$delayDetectForCapsule$2(long j, AodMediaAonNewController aodMediaAonNewController, Continuation continuation) {
        super(2, continuation);
        this.$delay = j;
        this.this$0 = aodMediaAonNewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AodMediaAonNewController$delayDetectForCapsule$2 aodMediaAonNewController$delayDetectForCapsule$2 = new AodMediaAonNewController$delayDetectForCapsule$2(this.$delay, this.this$0, continuation);
        aodMediaAonNewController$delayDetectForCapsule$2.L$0 = obj;
        return aodMediaAonNewController$delayDetectForCapsule$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodMediaAonNewController$delayDetectForCapsule$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delay;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (AodMediaAonNewController.isCollapseState(this.this$0.curModeAndState) && this.this$0.isAonEnable() && CoroutineScopeKt.isActive(coroutineScope)) {
            this.this$0.detectGaze("delayDetectForCapsule");
        }
        return Unit.INSTANCE;
    }
}
