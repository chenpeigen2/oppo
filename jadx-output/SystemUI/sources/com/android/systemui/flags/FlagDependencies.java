package com.android.systemui.flags;

import com.android.systemui.flags.FlagDependenciesBase;
import com.android.systemui.shade.shared.flag.DualShadeFlag;
import com.android.systemui.statusbar.notification.shared.NotificationMinimalism;
import com.android.systemui.statusbar.notification.shared.NotificationThrottleHun;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlagDependencies extends FlagDependenciesBase {
    public FlagDependencies(FeatureFlagsClassic featureFlagsClassic, FlagDependenciesBase.Handler handler) {
        super(featureFlagsClassic, handler);
    }

    private final FlagToken getPoliteNotifications() {
        return new FlagToken("com.android.server.notification.polite_notifications", false);
    }

    private final FlagToken getSceneContainer() {
        return new FlagToken("com.android.systemui.scene_container", false);
    }

    private final FlagToken getVibrateWhileUnlockedToken() {
        return new FlagToken("com.android.server.notification.vibrate_while_unlocked", false);
    }

    @Override // com.android.systemui.flags.FlagDependenciesBase
    public final void defineDependencies() {
        dependsOn(new FlagToken("com.android.server.notification.vibrate_while_unlocked", false), new FlagToken("com.android.server.notification.polite_notifications", false));
        dependsOn(NotificationMinimalism.INSTANCE.getToken(), NotificationThrottleHun.INSTANCE.getToken());
        dependsOn(DualShadeFlag.INSTANCE.getToken(), new FlagToken("com.android.systemui.scene_container", false));
    }
}
