package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.oplus.systemui.notification.NotificationExtFlag;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StatusBarHeadsUpChangeListener implements OnHeadsUpChangedListener, CoreStartable {
    public final CoroutineScope mApplicationScope;
    public final HeadsUpManager mHeadsUpManager;
    public final KeyguardBypassController mKeyguardBypassController;
    public final NotificationRemoteInputManager mNotificationRemoteInputManager;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final NotificationStackScrollLayoutController mNsslController;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final ShadeDisplaysInteractor mShadeDisplaysInteractor;
    public final ShadeViewController mShadeViewController;
    public final StatusBarStateController mStatusBarStateController;
    public final StatusBarWindowControllerStore mStatusBarWindowControllerStore;

    public static void $r8$lambda$AAS48jqs86fI62DriCtbXhwcDsg(StatusBarHeadsUpChangeListener statusBarHeadsUpChangeListener) {
        if (!statusBarHeadsUpChangeListener.mHeadsUpManager.hasPinnedHeadsUp()) {
            statusBarHeadsUpChangeListener.mNotificationShadeWindowController.setHeadsUpShowing(false);
            statusBarHeadsUpChangeListener.setHeadsAnimatingAway(false);
        }
        NotificationRemoteInputManager.RemoteInputListener remoteInputListener = statusBarHeadsUpChangeListener.mNotificationRemoteInputManager.mRemoteInputListener;
        if (remoteInputListener != null) {
            ((RemoteInputCoordinator) remoteInputListener).onPanelCollapsed();
        }
    }

    public StatusBarHeadsUpChangeListener(NotificationShadeWindowController notificationShadeWindowController, StatusBarWindowControllerStore statusBarWindowControllerStore, ShadeViewController shadeViewController, PanelExpansionInteractor panelExpansionInteractor, NotificationStackScrollLayoutController notificationStackScrollLayoutController, KeyguardBypassController keyguardBypassController, HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController, NotificationRemoteInputManager notificationRemoteInputManager, ShadeDisplaysInteractor shadeDisplaysInteractor, CoroutineScope coroutineScope) {
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mStatusBarWindowControllerStore = statusBarWindowControllerStore;
        this.mShadeViewController = shadeViewController;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mNsslController = notificationStackScrollLayoutController;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mHeadsUpManager = headsUpManager;
        this.mStatusBarStateController = statusBarStateController;
        this.mNotificationRemoteInputManager = notificationRemoteInputManager;
        this.mShadeDisplaysInteractor = shadeDisplaysInteractor;
        this.mApplicationScope = coroutineScope;
    }

    private int getCurrentDisplayId() {
        return ((Integer) this.mShadeDisplaysInteractor.getDisplayId().getValue()).intValue();
    }

    private StatusBarWindowController getStatusBarWindowControllerForCurrentDispplay() {
        return (StatusBarWindowController) this.mStatusBarWindowControllerStore.forDisplay(getCurrentDisplayId());
    }

    private void setHeadsAnimatingAway(boolean z) {
        this.mHeadsUpManager.setHeadsUpAnimatingAway(z);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinnedModeChanged(boolean z) {
        StatusBarWindowController statusBarWindowControllerForCurrentDispplay = getStatusBarWindowControllerForCurrentDispplay();
        NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
        PanelExpansionInteractor panelExpansionInteractor = this.mPanelExpansionInteractor;
        if (z) {
            notificationShadeWindowController.setHeadsUpShowing(true);
            if (statusBarWindowControllerForCurrentDispplay != null) {
                ((StatusBarWindowControllerImpl) statusBarWindowControllerForCurrentDispplay).setForceStatusBarVisible(true, "HeadsUpChangeListener#onHeadsUpPinnedModeChanged");
            }
            if (panelExpansionInteractor.isFullyCollapsed()) {
                this.mShadeViewController.updateTouchableRegion();
                return;
            }
            return;
        }
        boolean z2 = this.mKeyguardBypassController.getBypassEnabled() && this.mStatusBarStateController.getState() == 1;
        if (!panelExpansionInteractor.isFullyCollapsed() || panelExpansionInteractor.isTracking() || z2) {
            notificationShadeWindowController.setHeadsUpShowing(false);
            if (!z2 || statusBarWindowControllerForCurrentDispplay == null) {
                return;
            }
            ((StatusBarWindowControllerImpl) statusBarWindowControllerForCurrentDispplay).setForceStatusBarVisible(false, "HeadsUpChangeListener#onHeadsUpPinnedModeChanged");
            return;
        }
        setHeadsAnimatingAway(true);
        StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda0 statusBarHeadsUpChangeListener$$ExternalSyntheticLambda0 = new StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda0();
        statusBarHeadsUpChangeListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNsslController.runAfterAnimationFinished$1(statusBarHeadsUpChangeListener$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (!NotificationExtFlag.OPLUS_HEADSUP) {
            this.mHeadsUpManager.addListener(this);
        }
        Flow flowPairwise = FlowKt.pairwise(this.mShadeDisplaysInteractor.getDisplayId(), Integer.valueOf(getCurrentDisplayId()));
        StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda1 statusBarHeadsUpChangeListener$$ExternalSyntheticLambda1 = new StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda1();
        statusBarHeadsUpChangeListener$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(this.mApplicationScope, flowPairwise, statusBarHeadsUpChangeListener$$ExternalSyntheticLambda1);
    }
}
