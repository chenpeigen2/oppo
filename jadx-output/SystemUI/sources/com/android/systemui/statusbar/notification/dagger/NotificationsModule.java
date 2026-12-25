package com.android.systemui.statusbar.notification.dagger;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.settingslib.notification.data.repository.ZenModeRepository;
import com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl;
import com.android.settingslib.notification.domain.interactor.NotificationsSoundPolicyInteractor;
import com.android.settingslib.notification.modes.ZenModesBackend;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLogger;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLoggerImpl;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import javax.inject.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationsModule {
    static NotificationListContainer provideListContainer(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        return notificationStackScrollLayoutController.getNotificationListContainer();
    }

    static MagneticNotificationRowManager provideMagneticNotificationRowManager(Provider provider) {
        return MagneticNotificationRowManager.getEmpty();
    }

    static NotificationPanelLogger provideNotificationPanelLogger() {
        return new NotificationPanelLoggerImpl();
    }

    static NotificationLaunchAnimatorControllerProvider provideNotificationTransitionAnimatorControllerProvider(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, NotificationListContainer notificationListContainer, HeadsUpManager headsUpManager, InteractionJankMonitor interactionJankMonitor) {
        return new NotificationLaunchAnimatorControllerProvider(notificationLaunchAnimationInteractor, notificationListContainer, headsUpManager, interactionJankMonitor);
    }

    static NotificationsController provideNotificationsController(Context context, Provider provider, Provider provider2) {
        return context.getResources().getBoolean(R.bool.config_renderNotifications) ? (NotificationsController) provider.get() : (NotificationsController) provider2.get();
    }

    static NotificationsSoundPolicyInteractor provideNotificationsSoundPolicyInteractor(ZenModeRepository zenModeRepository) {
        return new NotificationsSoundPolicyInteractor(zenModeRepository);
    }

    static VisualInterruptionDecisionProvider provideVisualInterruptionDecisionProvider(Provider provider) {
        return (VisualInterruptionDecisionProvider) provider.get();
    }

    static ZenModeRepository provideZenModeRepository(Context context, NotificationManager notificationManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Handler handler) {
        if (ZenModesBackend.sInstance == null) {
            Context applicationContext = context.getApplicationContext();
            ZenModesBackend.sInstance = new ZenModesBackend(applicationContext, (NotificationManager) applicationContext.getSystemService(NotificationManager.class));
        }
        return new ZenModeRepositoryImpl(context, notificationManager, ZenModesBackend.sInstance, context.getContentResolver(), coroutineScope, coroutineContext, handler);
    }
}
