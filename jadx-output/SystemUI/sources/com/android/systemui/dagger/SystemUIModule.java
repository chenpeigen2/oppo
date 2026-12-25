package com.android.systemui.dagger;

import android.app.INotificationManager;
import android.app.backup.BackupManager;
import android.content.Context;
import android.service.dreams.IDreamManager;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLogger;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancesMetricsLoggerImpl;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.model.SysUiState;
import com.android.systemui.process.condition.SystemProcessCondition;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.settings.SettingsProxy;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SystemUIModule {
    public static BackupManager provideBackupManager(Context context) {
        return new BackupManager(context);
    }

    public static Optional<BubblesManager> provideBubblesManager(Context context, Optional<Bubbles> optional, NotificationShadeWindowController notificationShadeWindowController, TopUiController topUiController, KeyguardStateController keyguardStateController, ShadeController shadeController, IStatusBarService iStatusBarService, INotificationManager iNotificationManager, IDreamManager iDreamManager, NotificationVisibilityProvider notificationVisibilityProvider, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider, ZenModeController zenModeController, NotificationLockscreenUserManager notificationLockscreenUserManager, SensitiveNotificationProtectionController sensitiveNotificationProtectionController, CommonNotifCollection commonNotifCollection, NotifPipeline notifPipeline, SysUiState sysUiState, FeatureFlags featureFlags, Executor executor, Executor executor2) {
        return Optional.ofNullable(optional.isPresent() ? new BubblesManager(context, optional.get(), notificationShadeWindowController, topUiController, keyguardStateController, shadeController, iStatusBarService, iNotificationManager, iDreamManager, notificationVisibilityProvider, visualInterruptionDecisionProvider, zenModeController, notificationLockscreenUserManager, sensitiveNotificationProtectionController, commonNotifCollection, notifPipeline, sysUiState, featureFlags, executor, executor2) : null);
    }

    public static SettingsProxy.CurrentUserIdProvider provideCurrentUserId(UserTracker userTracker) {
        Objects.requireNonNull(userTracker);
        SystemUIModule$$ExternalSyntheticLambda0 systemUIModule$$ExternalSyntheticLambda0 = new SystemUIModule$$ExternalSyntheticLambda0();
        systemUIModule$$ExternalSyntheticLambda0.f$0 = userTracker;
        VarHandle.storeStoreFence();
        return systemUIModule$$ExternalSyntheticLambda0;
    }

    public static SysUiState provideSysUiState(PerDisplayRepository perDisplayRepository) {
        return (SysUiState) perDisplayRepository.get(0);
    }

    public static Monitor provideSystemUserMonitor(Executor executor, SystemProcessCondition systemProcessCondition, TableLogBuffer tableLogBuffer) {
        return new Monitor(executor, Collections.singleton(systemProcessCondition), tableLogBuffer);
    }

    public static KeyguardQuickAffordancesMetricsLogger providesKeyguardQuickAffordancesMetricsLogger() {
        return new KeyguardQuickAffordancesMetricsLoggerImpl();
    }

    public static SceneDataSourceDelegator providesSceneDataSourceDelegator(CoroutineScope coroutineScope, SceneContainerConfig sceneContainerConfig) {
        return new SceneDataSourceDelegator(coroutineScope, sceneContainerConfig);
    }
}
