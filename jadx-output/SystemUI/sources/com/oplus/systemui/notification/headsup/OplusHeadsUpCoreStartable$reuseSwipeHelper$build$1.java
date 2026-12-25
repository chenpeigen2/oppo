package com.oplus.systemui.notification.headsup;

import android.service.notification.StatusBarNotification;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.notification.stack.SwipeableView;
import com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpNotificationInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHeadsUpCoreStartable$reuseSwipeHelper$build$1 implements NotificationSwipeHelper.NotificationCallback {
    public /* synthetic */ NotificationSwipeHelper.NotificationCallback $callback;
    public /* synthetic */ OplusHeadsUpCoreStartable this$0;

    @Override // com.android.systemui.SwipeHelper.Callback
    public final boolean canChildBeDismissed(View view) {
        return this.$callback.canChildBeDismissed(view);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final View getChildAtPosition(MotionEvent motionEvent) {
        NotificationEntry notificationEntryHeadsUpEntry = ((OplusHeadsUpNotificationInteractor) this.this$0.headsUpInteractor.get()).headsUpEntry();
        if (notificationEntryHeadsUpEntry != null) {
            return notificationEntryHeadsUpEntry.getRow();
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback, com.android.systemui.SwipeHelper.Callback
    public /* bridge */ /* synthetic */ int getConstrainSwipeStartPosition() {
        return super.getConstrainSwipeStartPosition();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback, com.android.systemui.SwipeHelper.Callback
    public float getFalsingThresholdFactor() {
        return this.$callback.getFalsingThresholdFactor();
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final ExpandableNotificationRow getSwipeTarget(ExpandableNotificationRow expandableNotificationRow) {
        return expandableNotificationRow;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final float getTotalTranslationLength(View view) {
        return this.$callback.getTotalTranslationLength(view);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final void handleChildViewDismissed(View view) {
        this.$callback.handleChildViewDismissed(view);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final boolean handleSwipeableViewTranslation(SwipeableView swipeableView, float f) {
        return this.$callback.handleSwipeableViewTranslation(swipeableView, f);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final boolean isAntiFalsingNeeded() {
        return this.$callback.isAntiFalsingNeeded();
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onBeginDrag(View view) {
        this.$callback.onBeginDrag(view);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onChildDismissed(View view) {
        this.$callback.onChildDismissed(view);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onChildSnapBackOvershoots() {
        this.$callback.onChildSnapBackOvershoots();
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onChildSnappedBack(float f, View view) {
        this.$callback.onChildSnappedBack(f, view);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onDensityScaleChange(float f) {
        this.$callback.onDensityScaleChange(f);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final void onDismiss() {
        this.$callback.onDismiss();
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onDragCancelled(View view) {
        this.$callback.onDragCancelled(view);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onLongPressSent(View view) {
        this.$callback.onLongPressSent(view);
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final void onMagneticInteractionEnd(View view, float f, boolean z) {
        this.$callback.onMagneticInteractionEnd(view, f, z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final void onSnooze(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption) {
        this.$callback.onSnooze(statusBarNotification, snoozeOption);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final void resetMagneticStates() {
        this.$callback.resetMagneticStates();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback, com.android.systemui.SwipeHelper.Callback
    public void setMagneticAndRoundableTargets(View view) {
        this.$callback.setMagneticAndRoundableTargets(view);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
    public final boolean shouldDismissQuickly() {
        return this.$callback.shouldDismissQuickly();
    }

    @Override // com.android.systemui.SwipeHelper.Callback
    public final boolean updateSwipeProgress(View view, float f, boolean z) {
        return this.$callback.updateSwipeProgress(view, f, z);
    }
}
