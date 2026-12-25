package com.oplus.systemui.statusbar.notification.helper;

import dagger.Lazy;
import dagger.MembersInjector;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationKeyguardHelper_MembersInjector implements MembersInjector {
    public static void injectMAfterSaleModeAlertHelper(NotificationKeyguardHelper notificationKeyguardHelper, Lazy lazy) {
        notificationKeyguardHelper.mAfterSaleModeAlertHelper = lazy;
    }

    public static void injectMBubblesOptional(NotificationKeyguardHelper notificationKeyguardHelper, Optional optional) {
        notificationKeyguardHelper.mBubblesOptional = optional;
    }

    public static void injectMDndAlertHelper(NotificationKeyguardHelper notificationKeyguardHelper, Lazy lazy) {
        notificationKeyguardHelper.mDndAlertHelper = lazy;
    }

    public static void injectMEnvelopeHelper(NotificationKeyguardHelper notificationKeyguardHelper, Lazy lazy) {
        notificationKeyguardHelper.mEnvelopeHelper = lazy;
    }

    public static void injectMNotifPipeline(NotificationKeyguardHelper notificationKeyguardHelper, Lazy lazy) {
        notificationKeyguardHelper.mNotifPipeline = lazy;
    }

    public static void injectMNotificationCenterHelper(NotificationKeyguardHelper notificationKeyguardHelper, Lazy lazy) {
        notificationKeyguardHelper.mNotificationCenterHelper = lazy;
    }
}
