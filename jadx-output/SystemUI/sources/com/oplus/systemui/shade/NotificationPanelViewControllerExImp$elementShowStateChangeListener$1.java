package com.oplus.systemui.shade;

import android.view.ViewGroup;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.PanelType;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationPanelViewControllerExImp$elementShowStateChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ NotificationPanelViewControllerExImp this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
        ViewGroup npv;
        CentralSurfaces centralSurfaces;
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        if (notificationPanelViewControllerExImp.panelAnimationEx.isElementShowing()) {
            return;
        }
        NotificationPanelViewController base = notificationPanelViewControllerExImp.getBase();
        Float fValueOf = null;
        OplusSeparateNotificationAndQSEx separateNotificationAndQS = (base == null || (centralSurfaces = base.mCentralSurfaces) == null) ? null : centralSurfaces.getSeparateNotificationAndQS();
        if (separateNotificationAndQS == null || !separateNotificationAndQS.enableSeparateNotificationAndQS()) {
            return;
        }
        NotificationPanelViewController notificationPanelViewController = notificationPanelViewControllerExImp.panelViewController;
        if (notificationPanelViewController != null && (npv = notificationPanelViewController.getNpv()) != null) {
            fValueOf = Float.valueOf(npv.getTranslationX());
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            separateNotificationAndQS.stopHorizontalSlideSwitchOnCollapse(PanelType.NOTIFICATION_PANEL);
        }
    }
}
