package com.oplus.systemui.keyguard.data.quickaffordance;

import android.net.Uri;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.utils.Util;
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
final class OplusCameraQuickAffordanceConfig$childrenModeFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusCameraQuickAffordanceConfig$childrenModeFlow$1 oplusCameraQuickAffordanceConfig$childrenModeFlow$1 = new OplusCameraQuickAffordanceConfig$childrenModeFlow$1(2, continuation);
        oplusCameraQuickAffordanceConfig$childrenModeFlow$1.L$0 = obj;
        return oplusCameraQuickAffordanceConfig$childrenModeFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusCameraQuickAffordanceConfig$childrenModeFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1 oplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1 = new OplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1();
            oplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ChannelExt channelExt = ChannelExt.INSTANCE;
            Uri uri = Util.ROM_UPDATE_CONTENT_URI;
            channelExt.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(ChildrenModeObserver.getInstance().mIsChildrenMode), "OplusCameraQuickAffordanceConfig", "init childrenModeFlow");
            ChildrenModeObserver.getInstance().addListener(oplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1);
            OplusCameraQuickAffordanceConfig$childrenModeFlow$1$$ExternalSyntheticLambda0 oplusCameraQuickAffordanceConfig$childrenModeFlow$1$$ExternalSyntheticLambda0 = new OplusCameraQuickAffordanceConfig$childrenModeFlow$1$$ExternalSyntheticLambda0();
            oplusCameraQuickAffordanceConfig$childrenModeFlow$1$$ExternalSyntheticLambda0.f$0 = oplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusCameraQuickAffordanceConfig$childrenModeFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
