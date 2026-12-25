package com.android.systemui.shade;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.R;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.oplusos.systemui.common.BaseBinder;
import java.util.function.BiConsumer;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationPanelViewControllerEx implements NotificationEx, BaseBinder {
    private NotificationPanelViewController base;
    private final Context context;
    public boolean isTrackingHeadsUpGroupBehaviorChild;
    public int keyguardNotificationBottomPadding;
    public float keyguardNotificationMinBottomPaddingForOverlay;
    private Long statusBarEventDownTime;

    public NotificationPanelViewControllerEx(Context context) {
        this.context = context;
    }

    public float adjustExpandedMovingHeight(float f) {
        return f;
    }

    public boolean applyCustomFlingCollapseAnimation(ValueAnimator valueAnimator, float f) {
        return false;
    }

    public int calculateStackScrollBottomMargin(int i, boolean z) {
        return i;
    }

    public boolean canScaleFadePanelAtExpandFraction(float f) {
        return false;
    }

    public boolean canScaleFadePanelAtExpandedHeight(float f) {
        return false;
    }

    public void cancelHeadUpSpringBackAnimator(boolean z) {
    }

    public void cancelRequestPanelHeightUpdateAction() {
    }

    public void checkUpdateScaleFadePanelAllowedState() {
    }

    public void collectNotificationPanelChangeTime(boolean z) {
    }

    public float computeNotificationScaleFraction() {
        return 1.0f;
    }

    public void customizerShowChange(boolean z) {
    }

    public void delayExpandedRunnable(Runnable runnable) {
    }

    public void doOnPerDraw(View view, float f, BiConsumer<View, Float> biConsumer) {
    }

    public void endHeadsUpTrackingEvent(MotionEvent motionEvent) {
    }

    public int ensurePanelMaxHeight(int i, boolean z) {
        return i;
    }

    public int ensureStackMaxHeight(int i) {
        return i;
    }

    public boolean forbidQsExpansion() {
        return false;
    }

    public float getInitialExpandY(float f, float f2) {
        return f;
    }

    public boolean getIsNeedInterceptZoom() {
        return false;
    }

    public int getKeyguardNotificationBottomPadding() {
        return this.keyguardNotificationBottomPadding;
    }

    public final float getKeyguardNotificationMinBottomPaddingForOverlay() {
        return this.keyguardNotificationMinBottomPaddingForOverlay;
    }

    public int getKeyguardStyleClockHeight() {
        return 0;
    }

    public float getMaxVerticalSpaceForLockScreenNotification() {
        return 0.0f;
    }

    public int getPanelWidth(Context context) {
        return 0;
    }

    public float getPreY() {
        return 0.0f;
    }

    public int getQQSBottom() {
        return 0;
    }

    public Region getQSInterceptRegion(int i, int i2, int i3, View view, View view2, QS qs, boolean z, boolean z2) {
        return new Region((int) view.getX(), i2 + i, view.getWidth() + ((int) view.getX()), i3 + i);
    }

    public float getQsKeyguardExpandFraction(float f, int i) {
        return 0.0f;
    }

    public int getQuickQsOffsetHeight(Context context, Resources resources) {
        return SystemBarUtils.getQuickQsOffsetHeight(context);
    }

    public int getSplitStatusBarHeight(boolean z, Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.large_screen_shade_header_height);
    }

    public Long getStatusBarEventDownTime() {
        return this.statusBarEventDownTime;
    }

    public float getSuitableSpeed(float f, boolean z, boolean z2, float f2) {
        return 0.0f;
    }

    public Pair<Float, Float> getTargetScaleFadePivot() {
        Float fValueOf = Float.valueOf(0.0f);
        return new Pair<>(fValueOf, fValueOf);
    }

    public boolean handleQsTouch(MotionEvent motionEvent) {
        return false;
    }

    public void hideQsPopup(boolean z) {
    }

    public void init(NotificationPanelView notificationPanelView) {
    }

    public boolean isBlockTouchUpdateExpandedHeight(float f) {
        return false;
    }

    public boolean isDisableDragSbWhenInKg() {
        return false;
    }

    public boolean isExpandIntercept(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public boolean isInBrickMode() {
        return false;
    }

    public boolean isInHeadUpSpringBack() {
        return false;
    }

    public boolean isKeepNpvWhenUnlockForOneshot() {
        return true;
    }

    public boolean isMoveNeedStartExpand(boolean z, MotionEvent motionEvent) {
        return false;
    }

    public boolean isQSStatus(QuickSettingsController quickSettingsController) {
        return false;
    }

    public boolean isSlideBackToKgOnNotifiCenter(boolean z, float f, float f2, boolean z2, QuickSettingsControllerImpl quickSettingsControllerImpl, SysuiStatusBarStateController sysuiStatusBarStateController) {
        return false;
    }

    public boolean isTrackingChildBannerWithSlidingUpBlocking() {
        return false;
    }

    public boolean isTrackingStartedZoomAnimation() {
        return false;
    }

    public boolean isTwoFingerSwipeTrackpadEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean isUpdateBottomSpacing(boolean z, boolean z2, boolean z3, boolean z4) {
        return false;
    }

    public void loadDimens() {
    }

    public void notifyClosingChanged(NotificationStackScrollLayoutController notificationStackScrollLayoutController, boolean z) {
    }

    public void onActionPointerUpdate(float f, float f2) {
    }

    public void onClockBottomChanged() {
    }

    public void onDistanceClear() {
    }

    public boolean onEmptySpaceClick(float f, float f2, int i, QuickSettingsController quickSettingsController, float f3) {
        return false;
    }

    public void onExpandFractionNoAnimAfter() {
    }

    public void onExpandFractionNoAnimBefore() {
    }

    public void onExpandingFinished(float f, QuickSettingsController quickSettingsController, boolean z, String str) {
    }

    public void onExpandingFinishedStatic(int i, boolean z, boolean z2) {
    }

    public DisposableHandles onFinishInflateExt(ViewGroup viewGroup) {
        return new DisposableHandles();
    }

    public void onHeightUpdatedExt(float f, QuickSettingsController quickSettingsController, boolean z) {
    }

    public void onNotificationExpectedHeightChanged(int i) {
    }

    public void onOneshotTouchEvent(MotionEvent motionEvent) {
    }

    public void onPanelStateChanged(int i) {
    }

    public void onQsClosingBegin() {
    }

    public void onTrackingStarted() {
    }

    public void onTrackingStopped() {
    }

    public void onUpdateResourcesEnd() {
    }

    public void oneshotEndMotionEvent(MotionEvent motionEvent, boolean z, float f, String str) {
    }

    public void postRequestLayoutRunnable() {
    }

    public void postRequestPanelHeightUpdateAction() {
    }

    public void refreshMediaPosition() {
    }

    public void removeRequestLayoutRunnable() {
    }

    public void requestPositionClockAndNotifications() {
    }

    public void resetHeadsUpAnimationStatus() {
    }

    public boolean resetNoticesClick(NotificationStackScrollLayoutController notificationStackScrollLayoutController, MotionEvent motionEvent, int i, boolean z) {
        return false;
    }

    public void resetOneshotHandleState(String str) {
    }

    public void resetTouchState() {
    }

    public boolean resetWidgetClick(MotionEvent motionEvent) {
        return false;
    }

    public void resetZoomAnimationParams() {
    }

    public void revertRowClickAnim(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
    }

    public void setFlingToHeightInterpolatorIfNeeded(ValueAnimator valueAnimator) {
    }

    public void setHeadsUpSwipeUp(boolean z) {
    }

    public void setKeyguardNotificationBottomPadding(int i) {
        this.keyguardNotificationBottomPadding = i;
    }

    public final void setKeyguardNotificationMinBottomPaddingForOverlay(float f) {
        this.keyguardNotificationMinBottomPaddingForOverlay = f;
    }

    public void setKeyguardStyleClockVisibility(int i, boolean z, String str) {
    }

    public void setNotificationsConstraints(ConstraintSet constraintSet, boolean z, int i, int i2, boolean z2) {
    }

    public void setOnEmptySpaceClickListener(NotificationStackScrollLayout.OnEmptySpaceClickListener onEmptySpaceClickListener) {
    }

    public void setPreY(float f) {
    }

    public void setQsMargin(ConstraintSet constraintSet, int i, boolean z, int i2) {
    }

    public void setStatusBarEventDownTime(Long l) {
        this.statusBarEventDownTime = l;
    }

    public void setTouchExclusionRegion(boolean z, View view, String str) {
    }

    public void setTrackingHeadsUpGroupBehaviorChild(boolean z) {
        this.isTrackingHeadsUpGroupBehaviorChild = z;
    }

    public void setTryToFastUnlockForSlideUpRunnable(Runnable runnable) {
    }

    public boolean shouldSendCancelEvent(ViewGroup viewGroup, MotionEvent motionEvent) {
        return false;
    }

    public boolean shouldShowIconsWhenExpanded() {
        return true;
    }

    public void showDeviceMonitoringDialog() {
    }

    public void trySetCustomFlingExpandInterpolator(ValueAnimator valueAnimator, float f, boolean z) {
    }

    public void tryToFastUnlockForSlideUp(float f, boolean z) {
    }

    public void unPinEntryWhenTrackingStart(HeadsUpManager headsUpManager, boolean z, boolean z2, HeadsUpTouchHelper headsUpTouchHelper) {
    }

    public void unlockAnimationFinished() {
    }

    public void unpinAllHeadsUp(HeadsUpManager headsUpManager) {
    }

    public void updateClearAllButtonLayoutParams(int i) {
    }

    public void updateDirection() {
    }

    public boolean updateIsBeingDraggedOnTouchDown(MotionEvent motionEvent) {
        return false;
    }

    public void updateLockIconAlphaAndScale() {
    }

    public void updateLockscreenNotificationBottomPadding() {
    }

    public void updateNotificationScaleLevel() {
    }

    public void updatePanelCloseOrGoingDownIntercept(MotionEvent motionEvent) {
    }

    public void updateQsExpansion(QS qs, float f) {
    }

    public void updateTrackedHeadsUpState(float f, float f2, float f3) {
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public NotificationPanelViewController getBase() {
        return this.base;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public void setBase(NotificationPanelViewController notificationPanelViewController) {
        this.base = notificationPanelViewController;
    }
}
