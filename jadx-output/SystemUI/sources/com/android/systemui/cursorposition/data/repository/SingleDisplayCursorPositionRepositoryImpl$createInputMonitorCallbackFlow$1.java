package com.android.systemui.cursorposition.data.repository;

import android.os.Looper;
import android.view.Choreographer;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $displayId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SingleDisplayCursorPositionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1(SingleDisplayCursorPositionRepositoryImpl singleDisplayCursorPositionRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = singleDisplayCursorPositionRepositoryImpl;
        this.$displayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1 singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1 = new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1(this.this$0, this.$displayId, continuation);
        singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1.L$0 = obj;
        return singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InputMonitorBuilder inputMonitorBuilder = this.this$0.inputMonitorBuilder;
            int i2 = this.$displayId;
            ((SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1) inputMonitorBuilder).getClass();
            InputMonitorCompat inputMonitorCompat = new InputMonitorCompat("CursorPositionPerDisplayRepositoryImpl", i2);
            InputChannelCompat$InputEventReceiver inputReceiver = inputMonitorCompat.getInputReceiver(Looper.myLooper(), Choreographer.getInstance(), ((SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1) this.this$0.listenerBuilder).build(producerScope));
            this.this$0.scope = producerScope;
            SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0 singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0 = new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0();
            singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0.f$0 = inputMonitorCompat;
            singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0.f$1 = inputReceiver;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(inputMonitorCompat);
            this.L$2 = SpillingKt.nullOutSpilledVariable(inputReceiver);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
