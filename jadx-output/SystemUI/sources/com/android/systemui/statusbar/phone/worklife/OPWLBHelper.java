package com.android.systemui.statusbar.phone.worklife;

import android.app.NotificationChannel;
import android.service.notification.StatusBarNotification;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OPWLBHelper {
    public static final Companion Companion = new Companion();
    public static final String FEATURE_WLB = "oplus.software.wlb";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IStatusBarIconChange {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface IWLBModeChangeListener {
    }

    public abstract void checkAndIncludeWLBTile();

    public boolean isApplicationBlocked(StatusBarNotification statusBarNotification, NotificationChannel notificationChannel) {
        return false;
    }

    public abstract void processWifiConnectivity(boolean z);

    public void registerChanges(IWLBModeChangeListener iWLBModeChangeListener) {
    }

    public void registerStatusBarObserver(IStatusBarIconChange iStatusBarIconChange) {
    }
}
