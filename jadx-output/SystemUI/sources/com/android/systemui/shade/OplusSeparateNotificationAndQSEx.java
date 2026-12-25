package com.android.systemui.shade;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusSeparateNotificationAndQSEx {
    private final Context context;

    public OplusSeparateNotificationAndQSEx(Context context) {
        this.context = context;
    }

    public boolean canSlideHToQSOnStatusBar(PointF pointF) {
        return false;
    }

    public void clickTile(ComponentName componentName) {
    }

    public void collapseQSPanel(boolean z, boolean z2, boolean z3) {
    }

    public boolean enableSeparateNotificationAndQS() {
        return false;
    }

    public void expandQSPanel() {
    }

    public float getBlurFraction() {
        return 0.0f;
    }

    public Integer getBrightnessMirrorLayout() {
        return null;
    }

    public IBinder getExcludeWindowTokens() {
        return null;
    }

    public View getNotificationPanelView() {
        return null;
    }

    public View getQSPanelView() {
        return null;
    }

    public Integer getStatusBarTopSpacing() {
        return null;
    }

    public boolean handleExternalTouch(MotionEvent motionEvent) {
        return false;
    }

    public void initPanelViewPagerController() {
    }

    public boolean isBlurFractionAnimationRunning() {
        return false;
    }

    public boolean isClosing() {
        return false;
    }

    public boolean isDraggingX() {
        return false;
    }

    public boolean isFractionAnimationRunning() {
        return false;
    }

    public boolean isFullyCollapsed() {
        return true;
    }

    public boolean isFullyExpanded() {
        return false;
    }

    public boolean isInXOverscroll() {
        return false;
    }

    public boolean isInputOnQsArea(float f) {
        return false;
    }

    public void notifyNTEndMotionEvent(float f, boolean z) {
    }

    public void notifySeparateQSEndMotionEvent(float f, boolean z) {
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onScreenTurnedOff() {
    }

    public void onSeparateNotifyExpandChange(boolean z) {
    }

    public void onSystemIconScaleChanged(float f) {
    }

    public void setBrightnessMirrorController(BrightnessMirrorController brightnessMirrorController) {
    }

    public void setBrightnessMirrorVisible(boolean z) {
    }

    public void setPanelViewAlpha(float f) {
    }

    public void setTouchAndAnimationDisabled(boolean z) {
    }

    public StateFlow shouldHideStatusBar() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    public void stopHorizontalSlideSwitchOnCollapse(PanelType panelType) {
    }

    public void syncBlurFractionFromExternal(float f) {
    }

    public void updateNotifyExpandFraction(float f, boolean z) {
    }

    public void updateQSExpandFraction(float f, float f2, boolean z) {
    }
}
