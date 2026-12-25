package com.oplus.systemui.notification.row;

import android.util.Size;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationMenuRowExtImpl$menuItemAnimator$2$1 implements MenuViewInfoProvider {
    public /* synthetic */ NotificationMenuRowExtImpl this$0;

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public int getIconMargin() {
        return this.this$0.getSHorizMarginForIcon();
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public int getIconMarginExtra() {
        return this.this$0.getSHorizMarginForIconExtra();
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public float getIconScale() {
        return this.this$0.menuRowItemViewParam.getIconScale();
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public final Size getIconSize(boolean z) {
        return this.this$0.menuRowItemViewParam.getIconSize(z);
    }

    @Override // com.oplus.systemui.notification.row.MenuViewInfoProvider
    public final void updateMetaBall() {
        NotificationMenuRowMetaBallController notificationMenuRowMetaBallController;
        NotificationMenuRowExtImpl notificationMenuRowExtImpl = this.this$0;
        ExpandableView menuRowParent = notificationMenuRowExtImpl.getMenuRowParent();
        Float fValueOf = menuRowParent != null ? Float.valueOf(menuRowParent.getTranslation()) : null;
        if (fValueOf == null || (notificationMenuRowMetaBallController = notificationMenuRowExtImpl.metaBallController) == null) {
            return;
        }
        notificationMenuRowMetaBallController.updateMetaBallPosition(fValueOf.floatValue());
    }
}
