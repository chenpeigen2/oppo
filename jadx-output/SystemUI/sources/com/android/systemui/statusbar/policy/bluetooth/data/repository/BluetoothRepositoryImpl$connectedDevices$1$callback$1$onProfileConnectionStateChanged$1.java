package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1(ProducerScope producerScope, BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$$this$conflatedCallbackFlow = producerScope;
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1(this.$$this$conflatedCallbackFlow, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChannelExt channelExt;
        SendChannel sendChannel;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChannelExt channelExt2 = ChannelExt.INSTANCE;
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
            this.L$0 = channelExt2;
            this.L$1 = producerScope;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(bluetoothRepositoryImpl.bgDispatcher, new BluetoothRepositoryImpl$getCurrentConnectedDevices$2(bluetoothRepositoryImpl, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            channelExt = channelExt2;
            sendChannel = producerScope;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sendChannel = (SendChannel) this.L$1;
            channelExt = (ChannelExt) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        channelExt.trySendWithFailureLogging(sendChannel, obj, "BluetoothRepositoryImpl", "onProfileConnectionStateChanged");
        return Unit.INSTANCE;
    }
}
