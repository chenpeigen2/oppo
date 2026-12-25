package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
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
final class BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothDeviceMetadataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1(CachedBluetoothDevice cachedBluetoothDevice, BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor, Continuation continuation) {
        super(2, continuation);
        this.$cachedBluetoothDevice = cachedBluetoothDevice;
        this.this$0 = bluetoothDeviceMetadataInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1 bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1 = new BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1(this.$cachedBluetoothDevice, this.this$0, continuation);
        bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1.L$0 = obj;
        return bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor = this.this$0;
            CachedBluetoothDevice cachedBluetoothDevice = this.$cachedBluetoothDevice;
            BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1 bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1 = new BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1();
            bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1.$$this$conflatedCallbackFlow = producerScope;
            bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1.this$0 = bluetoothDeviceMetadataInteractor;
            bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1.$cachedBluetoothDevice = cachedBluetoothDevice;
            VarHandle.storeStoreFence();
            cachedBluetoothDevice.registerCallback(bluetoothDeviceMetadataInteractor.executor, bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1);
            CachedBluetoothDevice cachedBluetoothDevice2 = this.$cachedBluetoothDevice;
            BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0 bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0 = new BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0();
            bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0.f$0 = cachedBluetoothDevice2;
            bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0.f$1 = bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, bluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
