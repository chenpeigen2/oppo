package com.android.systemui.media.controls.util;

import android.app.StatusBarManager;
import android.os.UserHandle;
import com.android.systemui.flags.FeatureFlagsClassic;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaFlags {
    private final FeatureFlagsClassic featureFlags;

    public MediaFlags(FeatureFlagsClassic featureFlagsClassic) {
        this.featureFlags = featureFlagsClassic;
    }

    public final boolean areMedia3ActionsEnabled(String str, UserHandle userHandle) {
        StatusBarManager.useMedia3ControllerForApp(str, userHandle);
        return false;
    }

    public final boolean areMediaSessionActionsEnabled(String str, UserHandle userHandle) {
        return StatusBarManager.useMediaSessionActionsForApp(str, userHandle);
    }

    public final FeatureFlagsClassic getFeatureFlags() {
        return this.featureFlags;
    }
}
