package com.android.systemui.statusbar.notification.stack;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationChildrenContainerOverlayEx {
    public NotificationChildrenContainer childrenContainer;

    public void addHiddenOverlayExtButton(View view, int i) {
    }

    public void attachOverlayExtButton(View view, int i, int i2) {
    }

    public final void bind(NotificationChildrenContainer notificationChildrenContainer) {
        setChildrenContainer(notificationChildrenContainer);
    }

    public void changeAodDrawable(Drawable drawable) {
    }

    public void clearAndRefreshOverlayContent(String str) {
    }

    public void detachOverlayExtButton() {
    }

    public void finishRunningGroupExpansionAnimationsForPanelTransition(boolean z, ExpandableNotificationRow expandableNotificationRow) {
    }

    public final NotificationChildrenContainer getChildrenContainer() {
        NotificationChildrenContainer notificationChildrenContainer = this.childrenContainer;
        if (notificationChildrenContainer != null) {
            return notificationChildrenContainer;
        }
        return null;
    }

    public View getOverlay() {
        return null;
    }

    public PlatformBlurDrawable getOverlayBlurDrawable() {
        return null;
    }

    public View getOverlayExtButtonView() {
        return null;
    }

    public void hideOverlayExtButton() {
    }

    public void initDimens(Resources resources) {
    }

    public void layoutGroupOverlay() {
    }

    public void measureGroupOverlay(int i, int i2) {
    }

    public void onChildAdd() {
    }

    public void onChildRemove() {
    }

    public void onChildUpdated() {
    }

    public void onChildrenExpanded() {
    }

    public void onDensityOrFontScaleChanged() {
    }

    public void onFinishedExpansionChange(Runnable runnable) {
    }

    public void onGroupExpandChanged(boolean z) {
    }

    public void onGroupExpansionProgressChange(float f) {
    }

    public void onOplusNotificationHeaderCreated(NotificationHeaderView notificationHeaderView, ViewGroup viewGroup) {
    }

    public void onUiModeChanged() {
    }

    public void recordExpansionAnimState(NotificationGroupSplitEx.ExpansionFinishedState expansionFinishedState) {
    }

    public final void setChildrenContainer(NotificationChildrenContainer notificationChildrenContainer) {
        this.childrenContainer = notificationChildrenContainer;
    }

    public void setUserLocked(boolean z) {
    }

    public void updateGroupChildStateEx(ExpandableNotificationRow expandableNotificationRow, ExpandableViewState expandableViewState, int i, boolean z, float f, int i2) {
    }

    public void updateNotifParentStateEx(ExpandableViewState expandableViewState, boolean z, float f) {
    }
}
