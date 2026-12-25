package com.oplus.systemui.statusbar.notification.stack;

import android.view.ViewTreeObserver;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationChildrenContainerOverlayExImpl$createPreDrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ExpandableNotificationRow containingNotification;
        GroupOverlayContainerView groupOverlayContainerView;
        GroupOverlayContainerView groupOverlayContainerView2 = this.this$0.overlayContainer;
        if ((groupOverlayContainerView2 == null || groupOverlayContainerView2.isShown()) && ((containingNotification = this.this$0.getChildrenContainer().getContainingNotification()) == null || containingNotification.isShown())) {
            this.this$0.updateOverlayTranslation("pre draw");
            if (this.this$0.shouldDrawStackMask() && (groupOverlayContainerView = this.this$0.overlayContainer) != null) {
                groupOverlayContainerView.invalidate();
            }
        }
        return true;
    }
}
