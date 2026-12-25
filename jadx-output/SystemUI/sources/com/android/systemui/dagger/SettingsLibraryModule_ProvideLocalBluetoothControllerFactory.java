package com.android.systemui.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SettingsLibraryModule_ProvideLocalBluetoothControllerFactory implements Factory {
    public static LocalBluetoothManager provideLocalBluetoothController(Context context, Handler handler) {
        return SettingsLibraryModule.provideLocalBluetoothController(context, handler);
    }
}
