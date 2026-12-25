package com.oplus.systemui.statusbar.notification.stack;

import android.view.ViewTreeObserver;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl;
import com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ Ref$ObjectRef $listener;
    public /* synthetic */ ViewTreeObserver $observer;
    public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = this.this$0;
        OplusNotificationChildrenContainerOverlayExImpl.Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
        ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
        if (containingNotification == null || containingNotification.mChildrenExpanded || containingNotification.isGroupExpanded()) {
            if (this.$observer.isAlive()) {
                ViewTreeObserver viewTreeObserver = this.$observer;
                T t = this.$listener.element;
                viewTreeObserver.removeOnPreDrawListener(t != 0 ? (ViewTreeObserver.OnPreDrawListener) t : null);
            }
            this.this$0.collapsedFooterStrokeRecoveryPending = false;
            return true;
        }
        if (!containingNotification.isGroupExpansionChanging() && !((OplusExpandableNotificationRowExImpl) containingNotification.mRowEx).isChildrenExpandedAnimating()) {
            if (this.$observer.isAlive()) {
                ViewTreeObserver viewTreeObserver2 = this.$observer;
                T t2 = this.$listener.element;
                viewTreeObserver2.removeOnPreDrawListener(t2 != 0 ? (ViewTreeObserver.OnPreDrawListener) t2 : null);
            }
            OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl2 = this.this$0;
            oplusNotificationChildrenContainerOverlayExImpl2.collapsedFooterStrokeRecoveryPending = false;
            boolean z = containingNotification.mIsSummaryWithChildren;
            GroupOverlayContainerView groupOverlayContainerView = oplusNotificationChildrenContainerOverlayExImpl2.overlayContainer;
            if (z && groupOverlayContainerView != null) {
                int i = this.this$0.baseClipBottom;
                int height = groupOverlayContainerView.getHeight();
                if (height < 0) {
                    height = 0;
                }
                int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, height);
                if (groupOverlayContainerView.getClipBottomAmount() != iCoerceIn) {
                    groupOverlayContainerView.setClipBottomAmount(iCoerceIn);
                }
                this.this$0.applyOverlayStrokeBounds();
                groupOverlayContainerView.invalidateOutline();
                groupOverlayContainerView.invalidate();
            }
        }
        return true;
    }
}
