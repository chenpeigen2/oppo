package com.android.settingslib.bluetooth;

import com.android.internal.util.ConcurrentUtils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LocalBluetoothLeBroadcastAssistant $this_onSourceConnectedOrRemoved;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1(LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant, Continuation continuation) {
        super(2, continuation);
        this.$this_onSourceConnectedOrRemoved = localBluetoothLeBroadcastAssistant;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1 localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1 = new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1(this.$this_onSourceConnectedOrRemoved, continuation);
        localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1.L$0 = obj;
        return localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1 localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1 = new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1();
            localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_onSourceConnectedOrRemoved.registerServiceCallBack(ConcurrentUtils.DIRECT_EXECUTOR, localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1);
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = this.$this_onSourceConnectedOrRemoved;
            LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0 localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0 = new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0();
            localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0.f$0 = localBluetoothLeBroadcastAssistant;
            localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0.f$1 = localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
