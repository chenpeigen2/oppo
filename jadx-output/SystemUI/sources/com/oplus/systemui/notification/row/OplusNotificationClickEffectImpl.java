package com.oplus.systemui.notification.row;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.oplus.systemui.notification.row.click.NotificationClickEffectControllerImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationClickEffectImpl extends OplusNotificationClickEffect {
    private final NotificationClickEffectControllerImpl clickEffectController;

    public OplusNotificationClickEffectImpl(Context context, NotificationClickEffectControllerImpl notificationClickEffectControllerImpl) {
        this.clickEffectController = notificationClickEffectControllerImpl;
    }

    @Override // com.oplus.systemui.notification.row.OplusNotificationClickEffect
    public View confirmTouchViewClickEffect(View view) {
        if (this.clickEffectController.getEffectingRow() == null || Intrinsics.areEqual(view, this.clickEffectController.getEffectingRow())) {
            return view;
        }
        ExpandableNotificationRow effectingRow = this.clickEffectController.getEffectingRow();
        effectingRow.getClass();
        return effectingRow;
    }

    @Override // com.oplus.systemui.notification.row.OplusNotificationClickEffect
    public void handleClickAnimation(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2, String str, Runnable runnable) {
        this.clickEffectController.startClickAnimation(expandableNotificationRow, z, z2, str, runnable);
    }

    @Override // com.oplus.systemui.notification.row.OplusNotificationClickEffect
    public void resetClickAnimationIfNeed(NotificationContentView notificationContentView, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (notificationContentView.getParent() instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) notificationContentView.getParent();
            boolean zIsChildInGroup = expandableNotificationRow.isChildInGroup();
            boolean z = zIsChildInGroup && expandableNotificationRow.getNotificationParent().isGroupExpanded();
            boolean z2 = expandableNotificationRow.getVisibility() == 0 && expandableNotificationRow.getAlpha() == 1.0f;
            if ((z || !zIsChildInGroup) && z2 && action == 0) {
                this.clickEffectController.startClickAnimation(expandableNotificationRow, false, false, "REASON_NORMAL_ROW_OR_CHILD_ROW_IN_GROUP", null);
            }
        }
    }

    @Override // com.oplus.systemui.notification.row.OplusNotificationClickEffect
    public void resetClickAnimationIfNeedOnShadeTouch(boolean z, MotionEvent motionEvent) {
        if (z || motionEvent.getAction() != 1 || this.clickEffectController.getEffectingRow() == null) {
            return;
        }
        NotificationClickEffectControllerImpl notificationClickEffectControllerImpl = this.clickEffectController;
        notificationClickEffectControllerImpl.startClickAnimation(notificationClickEffectControllerImpl.getEffectingRow(), true, false, "REVERT_NSWV", null);
    }

    @Override // com.oplus.systemui.notification.row.OplusNotificationClickEffect
    public void revertRowClickAnim(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        int childCount = notificationStackScrollLayoutController.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) notificationStackScrollLayoutController.mView.getChildAt(i);
            ExpandableNotificationRow expandableNotificationRow = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
            if (expandableNotificationRow != null) {
                if (expandableNotificationRow.mRowEx.getHasHandleDownEventAnim()) {
                    this.clickEffectController.startClickAnimation(expandableNotificationRow, true, false, "REVERT_NSSLC_1", null);
                    return;
                }
                if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.isGroupExpanded()) {
                    List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
                    int size = attachedChildren.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ExpandableNotificationRow expandableNotificationRow2 = attachedChildren.get(i2);
                        if (expandableNotificationRow2.mRowEx.getHasHandleDownEventAnim()) {
                            this.clickEffectController.startClickAnimation(expandableNotificationRow2, true, false, "REVERT_NSSLC_2", null);
                            return;
                        }
                    }
                }
            }
        }
    }
}
