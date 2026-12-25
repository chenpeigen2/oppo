package com.android.systemui.statusbar.policy;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.shared.utils.DeviceUtils;
import com.android.systemui.util.SeparateModeHelper;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SplitShadeStateControllerImpl implements SplitShadeStateController {
    private final FeatureFlags featureFlags;

    public SplitShadeStateControllerImpl(FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
    }

    @Override // com.android.systemui.statusbar.policy.SplitShadeStateController
    @Deprecated
    public boolean shouldUseSplitNotificationShade(Resources resources) {
        if (SeparateModeHelper.INSTANCE.getSeparateMode()) {
            return false;
        }
        DeviceUtils.INSTANCE.getClass();
        if (DeviceUtils.isTablet()) {
            return false;
        }
        if (resources.getBoolean(R.bool.config_use_split_notification_shade)) {
            return true;
        }
        return this.featureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE) && resources.getBoolean(R.bool.force_config_use_split_notification_shade);
    }
}
