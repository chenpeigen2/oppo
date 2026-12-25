package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationLoggerViewModel {
    private final Flow activeNotificationRanks;
    private final Flow activeNotifications;
    private final Flow isLockscreenOrShadeInteractive;
    private final Flow isOnLockScreen;

    public NotificationLoggerViewModel(ActiveNotificationsInteractor activeNotificationsInteractor, KeyguardInteractor keyguardInteractor, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor) {
        Flow allRepresentativeNotifications = activeNotificationsInteractor.getAllRepresentativeNotifications();
        NotificationLoggerViewModel$special$$inlined$map$1 notificationLoggerViewModel$special$$inlined$map$1 = new NotificationLoggerViewModel$special$$inlined$map$1();
        notificationLoggerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = allRepresentativeNotifications;
        VarHandle.storeStoreFence();
        this.activeNotifications = notificationLoggerViewModel$special$$inlined$map$1;
        this.activeNotificationRanks = activeNotificationsInteractor.getActiveNotificationRanks();
        this.isLockscreenOrShadeInteractive = windowRootViewVisibilityInteractor.isLockscreenOrShadeVisibleAndInteractive();
        this.isOnLockScreen = keyguardInteractor.isKeyguardShowing();
    }

    public final Flow getActiveNotificationRanks() {
        return this.activeNotificationRanks;
    }

    public final Flow getActiveNotifications() {
        return this.activeNotifications;
    }

    public final Flow isLockscreenOrShadeInteractive() {
        return this.isLockscreenOrShadeInteractive;
    }

    public final Flow isOnLockScreen() {
        return this.isOnLockScreen;
    }
}
