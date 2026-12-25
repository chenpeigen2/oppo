package com.android.systemui.statusbar.notification.stack;

import android.content.Intent;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationStackScrollLayoutControllerExt {
    public boolean swipeFromSideEmpty;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnSizeChangedListener {
    }

    public void addOnSizeChangedListener(OnSizeChangedListener onSizeChangedListener) {
    }

    public void attach(NotificationStackScrollLayout notificationStackScrollLayout, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationSwipeHelper notificationSwipeHelper) {
    }

    public boolean canChildBeDismissedInDirectionOverride(View view, boolean z) {
        return false;
    }

    public boolean canMenuReset(View view, NotificationSwipeHelper notificationSwipeHelper) {
        return true;
    }

    public boolean canOplusCustomRowBeDismiss(View view) {
        return false;
    }

    public void dismissOplusCustomRow(View view) {
    }

    public void endScrollNotificationList(boolean z) {
    }

    public int getConstrainSwipeStartPosition(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        return Math.abs(notificationMenuRowPlugin.getMenuSnapTarget());
    }

    public boolean getHasOplusLogic() {
        return false;
    }

    public int getNsslWidth() {
        return 0;
    }

    public Pair<Float, Float> getSettingDismissAnimator(float f, float f2, View view) {
        Float fValueOf = Float.valueOf(0.0f);
        return Pair.create(fValueOf, fValueOf);
    }

    public Pair<Float, Integer> getSettingInitialAnimator(float f, float f2, float f3) {
        return Pair.create(Float.valueOf(0.0f), 0);
    }

    public boolean getSwipeFromSideEmpty() {
        return this.swipeFromSideEmpty;
    }

    public boolean handleNsslAlphaAreaDownEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean handleNsslAlphaAreaTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean isOplusCustomRow(View view) {
        return false;
    }

    public boolean isTouchInSideEmptyArea(NotificationStackScrollLayout notificationStackScrollLayout, MotionEvent motionEvent) {
        return false;
    }

    public boolean needForceEnableAnimations(boolean z) {
        return false;
    }

    public void notifySizeChanged(int i, int i2, int i3, int i4) {
    }

    public void notifyViewGroupChangeAllowed(View view) {
    }

    public void nsslAlphaConfigChanged() {
    }

    public void onLockScreenExpandClicked(ExpandableNotificationRow expandableNotificationRow, boolean z) {
    }

    public boolean onMenuClicked(View view, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem, NotificationSwipeHelper notificationSwipeHelper) {
        return false;
    }

    public void onMenuShown(View view, NotificationSwipeHelper notificationSwipeHelper) {
    }

    public void onRequestDisallowLongPress() {
    }

    public boolean onStartFloatWindow(ExpandableNotificationRow expandableNotificationRow, float f) {
        return false;
    }

    public void onStatusBarStateChanged(int i) {
    }

    public void oplusCustomMenuOnClick(View view, NotificationSwipeHelper notificationSwipeHelper, NotificationMenuRowPlugin.MenuItem menuItem) {
    }

    public void removeFromTransientContainer(View view) {
    }

    public void removeOnSizeChangedListener(OnSizeChangedListener onSizeChangedListener) {
    }

    public void removeViewGroupChangeAllowed(View view) {
    }

    public void revertRowClickAnim(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
    }

    public void setOwnScrollY(int i) {
    }

    public void setSwipeFromSideEmpty(boolean z) {
        this.swipeFromSideEmpty = z;
    }

    public void showEmptyShadeViewWhenExpansionStopped(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
    }

    public void snapChildIfNeeded(View view, boolean z, float f) {
    }

    public void startScrollNotificationList() {
    }

    public void startSeedingViewIntent(Intent intent, int i, LaunchableView launchableView) {
    }

    public void syncVisibilityForKeyguardQsCoverAlpha(NotificationStackScrollLayout notificationStackScrollLayout, float f, float f2, int i) {
    }

    public void updateHasSeedingOrMediaContainerValue() {
    }

    public void updateNsslAlphaAreaHeight(int i) {
    }

    public void updateSplitShadeNotificationActions() {
    }
}
