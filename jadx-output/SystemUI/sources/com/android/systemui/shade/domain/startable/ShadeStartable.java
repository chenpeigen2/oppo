package com.android.systemui.shade.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.shade.transition.ScrimShadeTransitionController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeStartable implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final NotificationShadeDepthController depthController;
    private final NotificationStackScrollLayoutController nsslc;
    private final PulseExpansionHandler pulseExpansionHandler;
    private final Provider sceneInteractorProvider;
    private final ScrimShadeTransitionController scrimShadeTransitionController;
    private final ShadeExpansionStateManager shadeExpansionStateManager;
    private final Provider shadeInteractorProvider;
    private final Provider shadeModeInteractorProvider;
    private final LogBuffer touchLog;

    public ShadeStartable(CoroutineScope coroutineScope, LogBuffer logBuffer, Provider provider, Provider provider2, ScrimShadeTransitionController scrimShadeTransitionController, Provider provider3, ShadeExpansionStateManager shadeExpansionStateManager, PulseExpansionHandler pulseExpansionHandler, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationShadeDepthController notificationShadeDepthController) {
        this.applicationScope = coroutineScope;
        this.touchLog = logBuffer;
        this.shadeInteractorProvider = provider;
        this.shadeModeInteractorProvider = provider2;
        this.scrimShadeTransitionController = scrimShadeTransitionController;
        this.sceneInteractorProvider = provider3;
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.pulseExpansionHandler = pulseExpansionHandler;
        this.nsslc = notificationStackScrollLayoutController;
        this.depthController = notificationShadeDepthController;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        TouchLogger.Companion.logTouchesTo(this.touchLog);
        this.scrimShadeTransitionController.init();
        this.pulseExpansionHandler.setUp(this.nsslc);
    }
}
