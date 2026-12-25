package com.oplus.systemui.keyguard;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardBottomAreaController$superPowerChangeFLow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusKeyguardBottomAreaController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardBottomAreaController$superPowerChangeFLow$1(OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardBottomAreaController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusKeyguardBottomAreaController$superPowerChangeFLow$1 oplusKeyguardBottomAreaController$superPowerChangeFLow$1 = new OplusKeyguardBottomAreaController$superPowerChangeFLow$1(this.this$0, continuation);
        oplusKeyguardBottomAreaController$superPowerChangeFLow$1.L$0 = obj;
        return oplusKeyguardBottomAreaController$superPowerChangeFLow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardBottomAreaController$superPowerChangeFLow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1 oplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1 = new OplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1();
            oplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.keyguardUpdateMonitor.registerCallback(oplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState), OplusKeyguardBottomAreaControllerEx.TAG, "initial superPowerChangeFLow");
            OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
            OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 = new OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0(1);
            oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0.f$0 = oplusKeyguardBottomAreaController;
            oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0.f$1 = oplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
