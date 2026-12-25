package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationAodBackgroundChanger {
    private static final Companion Companion = new Companion();
    private OplusAodRowBackgroundDrawable colorBg;
    private OplusAodRowBackgroundDrawable normalBg;
    private final OplusNotificationOverlayInteractor overlayInteractor;
    private OplusAodRowBackgroundDrawable stackFirstBg;
    private Drawable stackSecondBg;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NotificationAodBackgroundChanger(Context context, OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor) {
        this.overlayInteractor = oplusNotificationOverlayInteractor;
        OplusAodRowBackgroundDrawable oplusAodRowBackgroundDrawable = new OplusAodRowBackgroundDrawable(context);
        oplusAodRowBackgroundDrawable.setColor(context.getColor(R.color.notification_panoramic_aod_bg));
        this.normalBg = oplusAodRowBackgroundDrawable;
        OplusAodRowBackgroundDrawable oplusAodRowBackgroundDrawable2 = new OplusAodRowBackgroundDrawable(context);
        oplusAodRowBackgroundDrawable2.setColor(context.getColor(R.color.aod_notification_card_colorized));
        this.colorBg = oplusAodRowBackgroundDrawable2;
        OplusAodRowBackgroundDrawable oplusAodRowBackgroundDrawable3 = new OplusAodRowBackgroundDrawable(context);
        oplusAodRowBackgroundDrawable3.setColor(context.getColor(R.color.notification_panoramic_aod_bg_first_stack));
        this.stackFirstBg = oplusAodRowBackgroundDrawable3;
        Drawable smoothDrawable = SmoothRoundExKt.getSmoothDrawable(context, R.color.notification_panoramic_aod_bg_second_stack);
        this.stackSecondBg = smoothDrawable == null ? new ColorDrawable(0) : smoothDrawable;
    }

    public final void changeAodViewColor(ExpandableNotificationRow expandableNotificationRow, float f) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        NotificationChildrenContainer childrenContainer;
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        NotificationBackgroundViewExt ext = expandableNotificationRow.mBackgroundNormal.getExt();
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext : null;
        if (notificationBackgroundViewExtImp == null) {
            return;
        }
        NotificationOverlayBackgroundView notificationOverlayBackgroundView = this.overlayInteractor.isOverlayShowing(expandableNotificationRow, true) ? (NotificationOverlayBackgroundView) expandableNotificationRow.findViewById(R.id.oplus_notification_overlay_bg) : null;
        int i = (int) (255.0f * f);
        this.normalBg.setAlpha(i);
        this.stackFirstBg.setAlpha(i);
        this.stackSecondBg.setAlpha(i);
        this.colorBg.setAlpha(i);
        if (f == 0.0f) {
            notificationBackgroundViewExtImp.setPanoramicAodDrawable(null);
            if (notificationOverlayBackgroundView != null) {
                notificationOverlayBackgroundView.setAodDrawable(null);
            }
        } else {
            notificationBackgroundViewExtImp.setPanoramicAodDrawable(!notificationBackgroundViewExtImp.noColorized() ? this.colorBg : (notificationBackgroundViewExtImp.getStackedNotificationMaskColor() == 0 || notificationBackgroundViewExtImp.getStackedType() != 1) ? (notificationBackgroundViewExtImp.getStackedNotificationMaskColor() == 0 || notificationBackgroundViewExtImp.getStackedType() != 2) ? this.normalBg : this.stackSecondBg : this.stackFirstBg);
            if (notificationOverlayBackgroundView != null) {
                notificationOverlayBackgroundView.setAodDrawable(this.stackSecondBg);
            }
        }
        if (expandableNotificationRow.mIsSummaryWithChildren && (oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) != null && ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isChildrenExpandedAnimating() && (childrenContainer = expandableNotificationRow.getChildrenContainer()) != null && (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) != null) {
            notificationChildrenContainerOverlayEx.changeAodDrawable(notificationBackgroundViewExtImp.getPanoramicAodDrawable());
        }
        expandableNotificationRow.mBackgroundNormal.invalidate();
    }
}
