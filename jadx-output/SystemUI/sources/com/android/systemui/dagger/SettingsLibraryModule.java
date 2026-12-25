package com.android.systemui.dagger;

import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.UserHandle;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SettingsLibraryModule {
    @Nullable
    @SuppressLint({"MissingPermission"})
    public static HearingAidDeviceManager provideHearingAidDeviceManager(@Nullable LocalBluetoothManager localBluetoothManager) {
        if (localBluetoothManager == null) {
            return null;
        }
        return localBluetoothManager.getCachedDeviceManager().getHearingAidDeviceManager();
    }

    @Nullable
    @SuppressLint({"MissingPermission"})
    public static LocalBluetoothManager provideLocalBluetoothController(Context context, Handler handler) {
        UserHandle userHandle = UserHandle.ALL;
        LocalBluetoothAdapter localBluetoothAdapter = LocalBluetoothAdapter.getInstance(context, userHandle);
        if (localBluetoothAdapter == null) {
            return null;
        }
        return new LocalBluetoothManager(localBluetoothAdapter, context, handler, userHandle);
    }
}
