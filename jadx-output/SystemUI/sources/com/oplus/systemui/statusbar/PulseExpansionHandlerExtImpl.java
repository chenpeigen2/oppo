package com.oplus.systemui.statusbar;

import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.PulseExpansionHandlerExt;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.oplus.systemui.separate.OplusPanelViewPagerController;
import com.oplus.systemui.statusbar.notification.helper.PanelPullHelper;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import dagger.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PulseExpansionHandlerExtImpl extends PulseExpansionHandlerExt {
    private final Lazy panelViewPagerController;
    private final PanelPullHelper pullHelper;
    private final Lazy separateNotificationAndQSEx;

    public PulseExpansionHandlerExtImpl(PanelPullHelper panelPullHelper, Lazy lazy, Lazy lazy2) {
        this.pullHelper = panelPullHelper;
        this.panelViewPagerController = lazy;
        this.separateNotificationAndQSEx = lazy2;
    }

    @Override // com.android.systemui.statusbar.PulseExpansionHandlerExt
    public boolean goToLockedShade(NotificationStackScrollLayoutController notificationStackScrollLayoutController, Function0 function0) {
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = notificationStackScrollLayoutController.getView().mExt;
        notificationStackScrollLayoutExt.updateHasVisibleKeyguardElement(notificationStackScrollLayoutController.getView());
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = (NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt;
        if (!notificationStackScrollLayoutExtImpl.hasVisibleUbiquitousRow && !notificationStackScrollLayoutExtImpl.hasMediaPanelOnKg && !notificationStackScrollLayoutExtImpl.hasVisibleNotificationRow) {
            return false;
        }
        function0.invoke();
        return true;
    }

    @Override // com.android.systemui.statusbar.PulseExpansionHandlerExt
    public final boolean isDisableDragSbWhenInKg() {
        return ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS() ? !((OplusPanelViewPagerController) this.panelViewPagerController.get()).isDownNotificationArea() || this.pullHelper.getDisablePullStatusBar(Boolean.TRUE) : this.pullHelper.getDisablePullStatusBar(Boolean.FALSE);
    }
}
