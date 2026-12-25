package com.android.systemui.shared.hardware;

import android.view.InputDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class InputDeviceKt {
    public static final boolean isAnyStylusSource(InputDevice inputDevice) {
        return inputDevice.supportsSource(16386);
    }

    public static final boolean isExternalStylusSource(InputDevice inputDevice) {
        return isAnyStylusSource(inputDevice) && inputDevice.isExternal();
    }

    public static final boolean isInternalStylusSource(InputDevice inputDevice) {
        return isAnyStylusSource(inputDevice) && !inputDevice.isExternal();
    }
}
