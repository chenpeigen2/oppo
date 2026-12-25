package com.oplus.systemui.statusbar.notification.customcard;

import android.content.Intent;
import android.graphics.Bitmap;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.oplus.systemui.statusbar.notification.customcard.guidetips.CustomCardGuideTipsViewController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CustomViewManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CustomViewManager";
    private final OplusCustomRowControllerManager customManager;
    private final CustomCardGuideTipsViewController guideTipsController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CustomViewManager(OplusCustomRowControllerManager oplusCustomRowControllerManager, CustomCardGuideTipsViewController customCardGuideTipsViewController) {
        this.customManager = oplusCustomRowControllerManager;
        this.guideTipsController = customCardGuideTipsViewController;
    }

    public final void dismissPopupMenu(String str) {
        this.customManager.dismissPopupMenu(str);
    }

    public final void onSeedingNotificationDataChange(List<? extends CustomRowEntry> list, boolean z) {
        this.customManager.setCustomContainerControllerList(list, z);
        this.guideTipsController.onDataChanged(list);
    }

    public final void requestImmersiveState(int i, int i2, String str) {
        this.customManager.requestImmersiveState(i, i2, str);
    }

    public final void setNssLController(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        this.customManager.setNssLController(notificationStackScrollLayoutController);
    }

    public final void startPopupMenu(CustomRowEntry customRowEntry) {
        this.customManager.startPopupMenu(customRowEntry);
    }

    public final void startSettingIntent(Intent intent, int i, String str, int i2) {
        this.customManager.startSeedingViewIntent(intent, i, str, i2);
    }

    public final void updateLockWallpaper(Bitmap bitmap) {
    }
}
