package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.view.View;
import com.android.systemui.statusbar.notification.animation.AlphaState;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateExKt;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RowNotReadyOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "row_not_ready";
    private final NotificationLaunchAnimationInteractor launchAnimationInteractor;

    public RowNotReadyOverlayMenuPolicy(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor) {
        this.launchAnimationInteractor = notificationLaunchAnimationInteractor;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getTrack() == OverlayMenuTrack.NOTIFICATION;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        AlphaState rowAlpha;
        View originView = overlayMenuSessionContext.getOriginView();
        ExpandableNotificationRow expandableNotificationRow = originView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) originView : null;
        if (expandableNotificationRow == null) {
            return new OverlayMenuGateResult.Deny(getId());
        }
        if (overlayMenuSessionContext.getPlacement() == OverlayMenuPlacement.SHADE) {
            if (expandableNotificationRow.isChildInGroup() && !expandableNotificationRow.isGroupExpanded()) {
                return new OverlayMenuGateResult.Deny(getId());
            }
            if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.isGroupExpanded() && expandableNotificationRow.getAttachedChildren().size() > 1) {
                return new OverlayMenuGateResult.Deny(getId());
            }
            RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableNotificationRow);
            if (((rowAnimationStateEx == null || (rowAlpha = ((RowAnimationStateExImpl) rowAnimationStateEx).getRowAlpha(null)) == null) ? 1.0f : rowAlpha.getAlpha()) < 1.0f) {
                return new OverlayMenuGateResult.Deny(getId());
            }
        }
        if (expandableNotificationRow.mExpandAnimationRunning || ((oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) != null && ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isChildrenExpandedAnimating())) {
            return new OverlayMenuGateResult.Deny(getId());
        }
        if (((Boolean) this.launchAnimationInteractor.isLaunchAnimationRunning().getValue()).booleanValue()) {
            return new OverlayMenuGateResult.Deny(getId());
        }
        int[] iArr = new int[2];
        expandableNotificationRow.getLocationInWindow(iArr);
        return (iArr[0] == 0 && iArr[1] == 0) ? new OverlayMenuGateResult.Deny(getId()) : OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public /* bridge */ /* synthetic */ void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        super.startWatching(overlayMenuSessionContext, overlayMenuInterruptSink);
    }
}
