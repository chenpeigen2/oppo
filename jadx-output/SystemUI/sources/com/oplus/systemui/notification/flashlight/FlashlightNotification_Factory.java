package com.oplus.systemui.notification.flashlight;

import android.app.NotificationManager;
import android.content.Context;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.policy.FlashlightController;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class FlashlightNotification_Factory implements Factory {
    public static FlashlightNotification newInstance(Context context, FlashlightController flashlightController, NotificationManager notificationManager, StatusBarStateController statusBarStateController, NotifPipeline notifPipeline, FlashlightSeedlingChecker flashlightSeedlingChecker) {
        return new FlashlightNotification(context, flashlightController, notificationManager, statusBarStateController, notifPipeline, flashlightSeedlingChecker);
    }
}
