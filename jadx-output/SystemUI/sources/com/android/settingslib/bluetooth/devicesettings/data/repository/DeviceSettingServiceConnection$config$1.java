package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.DeviceInfo;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingConfigOptions;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingsConfig;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingsConfigServiceStatus;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService;
import com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback;
import com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$config$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceSettingServiceConnection this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$config$1$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, IDeviceSettingsConfigProviderService.Stub.class, "asInterface", "asInterface(Landroid/os/IBinder;)Lcom/android/settingslib/bluetooth/devicesettings/IDeviceSettingsConfigProviderService;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return IDeviceSettingsConfigProviderService.Stub.asInterface((IBinder) obj);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$config$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DeviceSettingServiceConnection this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceSettingServiceConnection deviceSettingServiceConnection, Continuation continuation) {
            super(2, continuation);
            this.this$0 = deviceSettingServiceConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ServiceConnectionStatus) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strJoinToString$default;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ServiceConnectionStatus serviceConnectionStatus = (ServiceConnectionStatus) this.L$0;
                if (!(serviceConnectionStatus instanceof ServiceConnectionStatus.Connected)) {
                    if (serviceConnectionStatus instanceof ServiceConnectionStatus.Connecting) {
                        return FlowKt.flowOf((Object[]) new DeviceSettingsConfig[0]);
                    }
                    if (serviceConnectionStatus instanceof ServiceConnectionStatus.Failed) {
                        return FlowKt.flowOf((Object) null);
                    }
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                DeviceSettingServiceConnection deviceSettingServiceConnection = this.this$0;
                DeviceInfo.Builder builder = new DeviceInfo.Builder();
                builder.setBluetoothAddress(deviceSettingServiceConnection.cachedDevice.getAddress());
                DeviceInfo deviceInfo = new DeviceInfo(builder.mBluetoothAddress, builder.mExtras);
                IDeviceSettingsConfigProviderService iDeviceSettingsConfigProviderService = (IDeviceSettingsConfigProviderService) ((ServiceConnectionStatus.Connected) serviceConnectionStatus).getService();
                DeviceSettingConfigOptions.Builder builder2 = new DeviceSettingConfigOptions.Builder();
                builder2.mOptions = new Bundle();
                VarHandle.storeStoreFence();
                DeviceSettingConfigOptions.Builder optionalItemSupported = builder2.setOptionalItemSupported(true);
                optionalItemSupported.getClass();
                DeviceSettingConfigOptions deviceSettingConfigOptions = new DeviceSettingConfigOptions(optionalItemSupported.mOptions);
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                try {
                    iDeviceSettingsConfigProviderService.getDeviceSettingsConfigWithOptions(deviceInfo, new IGetDeviceSettingsConfigCallback.Stub() { // from class: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsConfigFromService$2$1
                        @Override // com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback
                        public void onResult(DeviceSettingsConfigServiceStatus deviceSettingsConfigServiceStatus, DeviceSettingsConfig deviceSettingsConfig) {
                            boolean success = deviceSettingsConfigServiceStatus.getSuccess();
                            CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                            if (success) {
                                cancellableContinuation.resumeWith(Result.m10817constructorimpl(deviceSettingsConfig));
                            } else {
                                cancellableContinuation.resumeWith(Result.m10817constructorimpl(null));
                            }
                        }
                    }, deviceSettingConfigOptions);
                } catch (RemoteException e) {
                    Log.i(DeviceSettingServiceConnection.TAG, "Fail to get config", e);
                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(null));
                }
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            DeviceSettingsConfig deviceSettingsConfig = (DeviceSettingsConfig) obj;
            CachedBluetoothDevice cachedBluetoothDevice = this.this$0.cachedDevice;
            if (deviceSettingsConfig == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) deviceSettingsConfig.getMainContentItems(), (Iterable) deviceSettingsConfig.getMoreSettingsItems()), (Iterable) CollectionsKt__CollectionsKt.listOfNotNull(deviceSettingsConfig.getMoreSettingsHelpItem())), null, null, null, new DeviceSettingServiceConnection$$ExternalSyntheticLambda2(2), 31)) == null) {
                strJoinToString$default = "null";
            }
            Log.i(DeviceSettingServiceConnection.TAG, "device setting config for " + cachedBluetoothDevice + " is " + strJoinToString$default);
            return FlowKt.flowOf(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$config$1(DeviceSettingServiceConnection deviceSettingServiceConnection, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceSettingServiceConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceSettingServiceConnection$config$1 deviceSettingServiceConnection$config$1 = new DeviceSettingServiceConnection$config$1(this.this$0, continuation);
        deviceSettingServiceConnection$config$1.L$0 = obj;
        return deviceSettingServiceConnection$config$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$config$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            DeviceSettingServiceConnection deviceSettingServiceConnection = this.this$0;
            CachedBluetoothDevice cachedBluetoothDevice = deviceSettingServiceConnection.cachedDevice;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = BuildersKt.withContext(deviceSettingServiceConnection.backgroundCoroutineContext, new DeviceSettingServiceConnection$tryGetEndpointFromMetadata$2(cachedBluetoothDevice, null), this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        DeviceSettingServiceConnection.EndPoint endPoint = (DeviceSettingServiceConnection.EndPoint) obj;
        if (endPoint == null || (intent = endPoint.toIntent()) == null) {
            Log.i(DeviceSettingServiceConnection.TAG, "Unable to read device setting metadata from " + this.this$0.cachedDevice);
            return null;
        }
        Flow flowFlatMapConcat = FlowKt.flatMapConcat(DeviceSettingServiceConnection.access$getService(this.this$0, intent, AnonymousClass1.INSTANCE), new AnonymousClass2(this.this$0, null));
        this.L$0 = null;
        this.label = 2;
        Object objFirst = FlowKt.first(flowFlatMapConcat, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
