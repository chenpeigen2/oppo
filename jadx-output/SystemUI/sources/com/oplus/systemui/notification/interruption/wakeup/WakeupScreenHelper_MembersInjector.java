package com.oplus.systemui.notification.interruption.wakeup;

import com.android.systemui.InitController;
import com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProvider;
import com.oplus.systemui.notification.log.OplusNotificationInfoCollection;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard;
import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WakeupScreenHelper_MembersInjector implements MembersInjector {
    public static void injectMDependOnKeyguard(WakeupScreenHelper wakeupScreenHelper, NotificationDependOnKeyguard notificationDependOnKeyguard) {
        wakeupScreenHelper.mDependOnKeyguard = notificationDependOnKeyguard;
    }

    public static void injectMInitController(WakeupScreenHelper wakeupScreenHelper, InitController initController) {
        wakeupScreenHelper.mInitController = initController;
    }

    public static void injectMKeyguardNotificationVisibilityProvider(WakeupScreenHelper wakeupScreenHelper, KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider) {
        wakeupScreenHelper.mKeyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProvider;
    }

    public static void injectMNotifPipeline(WakeupScreenHelper wakeupScreenHelper, Lazy lazy) {
        wakeupScreenHelper.mNotifPipeline = lazy;
    }

    public static void injectMOplusInfoCollection(WakeupScreenHelper wakeupScreenHelper, OplusNotificationInfoCollection oplusNotificationInfoCollection) {
        wakeupScreenHelper.mOplusInfoCollection = oplusNotificationInfoCollection;
    }
}
