package com.android.systemui.statusbar.location;

import android.provider.DeviceConfig;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.settings.SecureSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusLocationControllerEx {
    public boolean getAllAccessesSetting(DeviceConfigProxy deviceConfigProxy) {
        deviceConfigProxy.getClass();
        return DeviceConfig.getBoolean("privacy", "location_indicators_small_enabled", false);
    }

    public boolean getShowSystemFlag(DeviceConfigProxy deviceConfigProxy) {
        deviceConfigProxy.getClass();
        return DeviceConfig.getBoolean("privacy", "location_indicators_show_system", false);
    }

    public boolean getShowSystemSetting(SecureSettings secureSettings) {
        return secureSettings.getIntForUser("locationShowSystemOps", 0, -2) == 1;
    }

    public boolean hadActiveLocationRequests(boolean z, boolean z2) {
        return z;
    }
}
