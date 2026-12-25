package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.os.IBinder;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final /* synthetic */ class DeviceSettingServiceConnection$settingsProviderServices$1$1$1$1$1 extends FunctionReferenceImpl implements Function1 {
    public static final DeviceSettingServiceConnection$settingsProviderServices$1$1$1$1$1 INSTANCE = new DeviceSettingServiceConnection$settingsProviderServices$1$1$1$1$1();

    public DeviceSettingServiceConnection$settingsProviderServices$1$1$1$1$1() {
        super(1, IDeviceSettingsProviderService.Stub.class, "asInterface", "asInterface(Landroid/os/IBinder;)Lcom/android/settingslib/bluetooth/devicesettings/IDeviceSettingsProviderService;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return IDeviceSettingsProviderService.Stub.asInterface((IBinder) obj);
    }
}
