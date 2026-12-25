package com.oplus.systemui.notification.utlils;

import android.content.Context;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceStateUtils {
    public static final DeviceStateUtils INSTANCE = new DeviceStateUtils();

    public static final boolean isLandInSmallScreen(Context context, boolean z) {
        if (z) {
            DeviceStateController deviceStateController = DeviceStateController.getInstance();
            deviceStateController.getClass();
            FeatureOption.INSTANCE.getClass();
            boolean z2 = FeatureOption.isLargeScreenFolding() && !deviceStateController.isFolding();
            if (!FeatureOption.isTablet() && !z2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isPortraitInSmallScreen(Context context, boolean z) {
        if (z) {
            DeviceStateController deviceStateController = DeviceStateController.getInstance();
            deviceStateController.getClass();
            FeatureOption.INSTANCE.getClass();
            boolean z2 = FeatureOption.isLargeScreenFolding() && !deviceStateController.isFolding();
            if (!FeatureOption.isTablet() && !z2) {
                return true;
            }
        }
        return false;
    }
}
