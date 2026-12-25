package com.android.systemui.util;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.shared.utils.DeviceUtils;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LargeScreenUtils {
    public static final LargeScreenUtils INSTANCE = new LargeScreenUtils();

    public static final boolean shouldShowEditOption(Resources resources) {
        if (!shouldUseSplitNotificationShade(resources)) {
            return true;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isTablet();
    }

    public static final boolean shouldUseLargeScreenShadeHeader(Resources resources) {
        return resources.getBoolean(R.bool.config_use_large_screen_shade_header);
    }

    public static final boolean shouldUseSplitNotificationShade(Resources resources) {
        if (SeparateModeHelper.INSTANCE.getSeparateMode()) {
            return false;
        }
        DeviceUtils.INSTANCE.getClass();
        if (DeviceUtils.isTablet()) {
            return false;
        }
        return resources.getBoolean(R.bool.config_use_split_notification_shade);
    }
}
