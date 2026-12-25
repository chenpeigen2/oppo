package com.android.systemui.dagger;

import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SettingsLibraryModule_ProvideHearingAidDeviceManagerFactory implements Factory {
    public static HearingAidDeviceManager provideHearingAidDeviceManager(LocalBluetoothManager localBluetoothManager) {
        return SettingsLibraryModule.provideHearingAidDeviceManager(localBluetoothManager);
    }
}
