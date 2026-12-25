package com.oplus.systemui.notification.row;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ExpandableNotificationRowMenuRowProvider extends NotificationMenuRowProvider {
    private final ExpandableNotificationRow notificationRow;

    public ExpandableNotificationRowMenuRowProvider(ExpandableNotificationRow expandableNotificationRow) {
        this.notificationRow = expandableNotificationRow;
    }

    @Override // com.oplus.systemui.notification.row.NotificationMenuRowProvider
    public final int provideCardActualHeight() {
        return this.notificationRow.mBackgroundNormal.getActualHeight() - this.notificationRow.getClipBottomAmount();
    }

    @Override // com.oplus.systemui.notification.row.NotificationMenuRowProvider
    public MetaBallBlurDrawable provideCardMetaBallDrawable() {
        ViewBlurProxy viewBlurProxy = this.notificationRow.mBackgroundNormal.getExt().getViewBlurProxy();
        Drawable blurDrawable = null;
        if (viewBlurProxy != null) {
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            blurDrawable = viewBlurProxy.getBlurDrawable(null);
        }
        return NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable);
    }

    @Override // com.oplus.systemui.notification.row.NotificationMenuRowProvider
    public View provideCardRowAsView() {
        return this.notificationRow;
    }

    @Override // com.oplus.systemui.notification.row.NotificationMenuRowProvider
    public final float provideCardTranslationX() {
        return this.notificationRow.getTranslation();
    }

    @Override // com.oplus.systemui.notification.row.NotificationMenuRowProvider
    public final int provideCardWidth() {
        return this.notificationRow.getWidth();
    }
}
