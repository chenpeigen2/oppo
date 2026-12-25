package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.os.Bundle;
import android.util.Log;
import com.android.settingslib.bluetooth.devicesettings.DeviceInfo;
import com.android.settingslib.bluetooth.devicesettings.DeviceSetting;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ IDeviceSettingsProviderService $service;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceSettingServiceConnection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1(DeviceSettingServiceConnection deviceSettingServiceConnection, IDeviceSettingsProviderService iDeviceSettingsProviderService, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceSettingServiceConnection;
        this.$service = iDeviceSettingsProviderService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1 deviceSettingServiceConnection$getDeviceSettingsFromService$1$1 = new DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1(this.this$0, this.$service, continuation);
        deviceSettingServiceConnection$getDeviceSettingsFromService$1$1.L$0 = obj;
        return deviceSettingServiceConnection$getDeviceSettingsFromService$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener, com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$listener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            ?? r1 = new IDeviceSettingsListener.Stub() { // from class: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$listener$1
                @Override // com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener
                public void onDeviceSettingsChanged(List<DeviceSetting> list) {
                    List<DeviceSetting> list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((DeviceSetting) it.next()).getSettingId()));
                    }
                    Log.i(DeviceSettingServiceConnection.TAG, "Receive setting ids " + arrayList);
                    ProducerScope producerScope2 = producerScope;
                    BuildersKt.launch$default(producerScope2, null, null, new DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$listener$1$onDeviceSettingsChanged$2(producerScope2, list, null), 3);
                }
            };
            DeviceSettingServiceConnection deviceSettingServiceConnection = this.this$0;
            DeviceInfo.Builder builder = new DeviceInfo.Builder();
            builder.setBluetoothAddress(deviceSettingServiceConnection.cachedDevice.getAddress());
            Bundle bundle = new Bundle();
            bundle.putLong("connection_failure_time", deviceSettingServiceConnection.cachedDevice.getConnectionFailureTimeMillis());
            builder.setExtras(bundle);
            DeviceInfo deviceInfo = new DeviceInfo(builder.mBluetoothAddress, builder.mExtras);
            this.$service.registerDeviceSettingsListener(deviceInfo, r1);
            IDeviceSettingsProviderService iDeviceSettingsProviderService = this.$service;
            DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0 deviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0 = new DeviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0();
            deviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0.f$0 = iDeviceSettingsProviderService;
            deviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0.f$1 = deviceInfo;
            deviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0.f$2 = r1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceSettingServiceConnection$getDeviceSettingsFromService$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
