package com.oplus.systemui.statusbar.notification.stack;

import android.view.LayoutInflater;
import android.view.View;
import com.android.systemui.statusbar.notification.collection.render.NodeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationSeedingContainerController implements NodeController {
    private NotificationSeedingContainer containerView;
    private final LayoutInflater layoutInflater;
    private final String nodeLabel = "NotificationSeedingContainer";

    public NotificationSeedingContainerController(LayoutInflater layoutInflater) {
        this.layoutInflater = layoutInflater;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void addChildAt(NodeController nodeController, int i) {
        super.addChildAt(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ View getChildAt(int i) {
        return super.getChildAt(i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ int getChildCount() {
        return super.getChildCount();
    }

    public final NotificationSeedingContainer getContainerView() {
        return this.containerView;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public String getNodeLabel() {
        return this.nodeLabel;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public View getView() {
        NotificationSeedingContainer notificationSeedingContainer = this.containerView;
        notificationSeedingContainer.getClass();
        return notificationSeedingContainer;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void moveChildTo(NodeController nodeController, int i) {
        super.moveChildTo(nodeController, i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean offerToKeepInParentForAnimation() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reinflateView(android.view.ViewGroup r6) {
        /*
            r5 = this;
            com.oplus.systemui.statusbar.notification.stack.NotificationSeedingContainer r0 = r5.containerView
            r1 = -1
            if (r0 == 0) goto L16
            r0.removeFromTransientContainer()
            android.view.ViewParent r2 = r0.getParent()
            if (r2 != r6) goto L16
            int r2 = r6.indexOfChild(r0)
            r6.removeView(r0)
            goto L17
        L16:
            r2 = r1
        L17:
            android.view.LayoutInflater r0 = r5.layoutInflater
            r3 = 2131559705(0x7f0d0519, float:1.8744762E38)
            r4 = 0
            android.view.View r0 = r0.inflate(r3, r6, r4)
            com.oplus.systemui.statusbar.notification.stack.NotificationSeedingContainer r0 = (com.oplus.systemui.statusbar.notification.stack.NotificationSeedingContainer) r0
            if (r2 == r1) goto L28
            r6.addView(r0, r2)
        L28:
            r5.containerView = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.NotificationSeedingContainerController.reinflateView(android.view.ViewGroup):void");
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public /* bridge */ /* synthetic */ void removeChild(NodeController nodeController, boolean z) {
        super.removeChild(nodeController, z);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean removeFromParentIfKeptForAnimation() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void resetKeepInParentForAnimation() {
    }
}
