package com.oplus.systemui.statusbar.notification.stack;

import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1 implements MaterialColorManager.MaterialColorChangeCallback {
    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl this$0;

    @Override // com.oplus.systemui.notification.color.MaterialColorManager.MaterialColorChangeCallback
    public final void onMaterialColorChanged() {
        GroupOverlayContainerView groupOverlayContainerView = this.this$0.overlayContainer;
        if (groupOverlayContainerView != null) {
            groupOverlayContainerView.invalidate();
        }
    }
}
