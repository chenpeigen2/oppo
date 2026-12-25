package com.android.settingslib.devicestate;

import android.hardware.devicestate.DeviceState;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PostureDeviceStateConverter {
    public Map mPostures;

    public static int toPosture(DeviceState deviceState) {
        if (deviceState.hasProperty(16)) {
            return 3;
        }
        if (deviceState.hasProperty(11)) {
            return 0;
        }
        if (deviceState.hasProperties(new int[]{12, 2})) {
            return 1;
        }
        return deviceState.hasProperty(12) ? 2 : -1;
    }
}
