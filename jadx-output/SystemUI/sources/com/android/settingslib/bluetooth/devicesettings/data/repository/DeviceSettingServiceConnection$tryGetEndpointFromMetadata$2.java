package com.android.settingslib.bluetooth.devicesettings.data.repository;

import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$tryGetEndpointFromMetadata$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CachedBluetoothDevice $cachedDevice;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$tryGetEndpointFromMetadata$2(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        super(2, continuation);
        this.$cachedDevice = cachedBluetoothDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceSettingServiceConnection$tryGetEndpointFromMetadata$2(this.$cachedDevice, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$tryGetEndpointFromMetadata$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String fastPairCustomizedField;
        String fastPairCustomizedField2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        String fastPairCustomizedField3 = BluetoothUtils.getFastPairCustomizedField(this.$cachedDevice.getDevice(), DeviceSettingServiceConnection.CONFIG_SERVICE_PACKAGE_NAME);
        if (fastPairCustomizedField3 == null || (fastPairCustomizedField = BluetoothUtils.getFastPairCustomizedField(this.$cachedDevice.getDevice(), DeviceSettingServiceConnection.CONFIG_SERVICE_CLASS_NAME)) == null || (fastPairCustomizedField2 = BluetoothUtils.getFastPairCustomizedField(this.$cachedDevice.getDevice(), DeviceSettingServiceConnection.CONFIG_SERVICE_INTENT_ACTION)) == null) {
            return null;
        }
        return new DeviceSettingServiceConnection.EndPoint(fastPairCustomizedField3, fastPairCustomizedField, fastPairCustomizedField2, false);
    }
}
