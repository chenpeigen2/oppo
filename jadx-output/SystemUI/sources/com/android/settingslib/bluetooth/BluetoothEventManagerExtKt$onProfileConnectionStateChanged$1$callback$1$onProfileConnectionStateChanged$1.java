package com.android.settingslib.bluetooth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1$onProfileConnectionStateChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ProducerScope $$this$callbackFlow;
    final /* synthetic */ int $bluetoothProfile;
    final /* synthetic */ CachedBluetoothDevice $cachedDevice;
    final /* synthetic */ int $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1$onProfileConnectionStateChanged$1(ProducerScope producerScope, CachedBluetoothDevice cachedBluetoothDevice, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.$$this$callbackFlow = producerScope;
        this.$cachedDevice = cachedBluetoothDevice;
        this.$state = i;
        this.$bluetoothProfile = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1$onProfileConnectionStateChanged$1(this.$$this$callbackFlow, this.$cachedDevice, this.$state, this.$bluetoothProfile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothEventManagerExtKt$onProfileConnectionStateChanged$1$callback$1$onProfileConnectionStateChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = this.$$this$callbackFlow;
            ProfileConnectionState profileConnectionState = new ProfileConnectionState(this.$cachedDevice, this.$state, this.$bluetoothProfile);
            this.label = 1;
            if (producerScope.send(profileConnectionState, this) == coroutine_suspended) {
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
