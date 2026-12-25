package com.oplus.systemui.notification.lockscreen.dagger;

import com.android.systemui.shade.NotificationPanelView;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class LockScreenNotificationModule_Companion_ProviderKeyguardNotificationCapsuleViewFactory implements Factory {
    public static NotificationCapsuleContainer providerKeyguardNotificationCapsuleView(NotificationPanelView notificationPanelView) {
        NotificationCapsuleContainer notificationCapsuleContainerProviderKeyguardNotificationCapsuleView = LockScreenNotificationModule.Companion.providerKeyguardNotificationCapsuleView(notificationPanelView);
        notificationCapsuleContainerProviderKeyguardNotificationCapsuleView.getClass();
        return notificationCapsuleContainerProviderKeyguardNotificationCapsuleView;
    }
}
