package com.android.systemui.shade;

import com.android.keyguard.KeyguardViewController;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BaseShadeControllerImpl implements ShadeController {
    private final Lazy assistManagerLazy;
    private final CommandQueue commandQueue;
    private final KeyguardViewController keyguardViewController;
    public NotificationPresenter notifPresenter;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private final ArrayList<Runnable> postCollapseActions = new ArrayList<>();

    public BaseShadeControllerImpl(CommandQueue commandQueue, KeyguardViewController keyguardViewController, NotificationShadeWindowController notificationShadeWindowController, Lazy lazy) {
        this.commandQueue = commandQueue;
        this.keyguardViewController = keyguardViewController;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.assistManagerLazy = lazy;
    }

    @Override // com.android.systemui.shade.ShadeController
    public final void addPostCollapseAction(Runnable runnable) {
        this.postCollapseActions.add(runnable);
    }

    public final void animateExpandQs() {
        if (isShadeEnabled()) {
            expandToQs();
        }
    }

    public final void animateExpandShade() {
        if (isShadeEnabled()) {
            expandToNotifications();
        }
    }

    public abstract void expandToNotifications();

    public abstract void expandToQs();

    public final Lazy getAssistManagerLazy() {
        return this.assistManagerLazy;
    }

    public final CommandQueue getCommandQueue() {
        return this.commandQueue;
    }

    public final KeyguardViewController getKeyguardViewController() {
        return this.keyguardViewController;
    }

    public final NotificationPresenter getNotifPresenter() {
        NotificationPresenter notificationPresenter = this.notifPresenter;
        if (notificationPresenter != null) {
            return notificationPresenter;
        }
        return null;
    }

    public final NotificationShadeWindowController getNotificationShadeWindowController() {
        return this.notificationShadeWindowController;
    }

    public final void onClosingFinished() {
        runPostCollapseActions();
        if (!((StatusBarNotificationPresenter) getNotifPresenter()).mPanelExpansionInteractor.isFullyCollapsed() || isExpandedVisible()) {
            this.notificationShadeWindowController.setNotificationShadeFocusable(true);
        }
    }

    public final void onLaunchAnimationEnd(boolean z) {
        if (!((StatusBarNotificationPresenter) getNotifPresenter()).isCollapsing()) {
            onClosingFinished();
        }
        if (z) {
            this.notificationShadeWindowController.setPanelVisible(false);
            this.notificationShadeWindowController.setForceHideAfterActivityLaunch(true);
            instantCollapseShade();
        }
    }

    public final void runPostCollapseActions() {
        ArrayList arrayList = new ArrayList(this.postCollapseActions);
        this.postCollapseActions.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((StatusBarKeyguardViewManager) this.keyguardViewController).readyForKeyguardDone();
    }

    @Override // com.android.systemui.shade.ShadeController
    public /* bridge */ /* synthetic */ void setBrightnessMirrorController(BrightnessMirrorController brightnessMirrorController) {
        super.setBrightnessMirrorController(brightnessMirrorController);
    }

    @Override // com.android.systemui.shade.ShadeController
    public /* bridge */ /* synthetic */ void setBrightnessMirrorVisible(boolean z) {
        super.setBrightnessMirrorVisible(z);
    }

    public final void setNotifPresenter(NotificationPresenter notificationPresenter) {
        this.notifPresenter = notificationPresenter;
    }

    @Override // com.android.systemui.shade.ShadeController
    public void setNotificationPresenter(NotificationPresenter notificationPresenter) {
        setNotifPresenter(notificationPresenter);
    }

    @Override // com.android.systemui.shade.ShadeController
    public /* bridge */ /* synthetic */ void setVisibilityListener(ShadeController.ShadeVisibilityListener shadeVisibilityListener) {
        super.setVisibilityListener(shadeVisibilityListener);
    }

    @Override // com.android.systemui.CoreStartable
    public void start() {
    }
}
