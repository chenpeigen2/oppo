package com.oplus.systemui.separate;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.PanelType;
import com.oplus.systemui.separate.guide.OplusQsGuideEventExternalTransfer;
import dagger.Lazy;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSeparateNotificationAndQSExImpl extends OplusSeparateNotificationAndQSEx {
    private final Context context;
    private final OplusQsGuideEventExternalTransfer guideEventTransfer;
    private final Lazy panelViewPager;
    private final Lazy panelViewPagerController;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private final OplusSeparateQSManager separateQSManager;

    public OplusSeparateNotificationAndQSExImpl(Context context, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, Lazy lazy, Lazy lazy2, OplusSeparateQSManager oplusSeparateQSManager, OplusQsGuideEventExternalTransfer oplusQsGuideEventExternalTransfer) {
        super(context);
        this.context = context;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.panelViewPager = lazy;
        this.panelViewPagerController = lazy2;
        this.separateQSManager = oplusSeparateQSManager;
        this.guideEventTransfer = oplusQsGuideEventExternalTransfer;
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public boolean canSlideHToQSOnStatusBar(PointF pointF) {
        return ((OplusPanelViewPagerController) this.panelViewPagerController.get()).canSlideHToQSOnStatusBar(pointF);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public void clickTile(ComponentName componentName) {
        this.separateQSManager.clickTile(componentName);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void collapseQSPanel(boolean z, boolean z2, boolean z3) {
        OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, z, z2, z3, null, 8);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean enableSeparateNotificationAndQS() {
        return ((Boolean) this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void expandQSPanel() {
        this.separateQSManager.expandQSPanel(true, false);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public float getBlurFraction() {
        return this.separateQSManager.getBlurFraction();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public Integer getBrightnessMirrorLayout() {
        return this.separateQSManager.getBrightnessMirrorLayout();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public IBinder getExcludeWindowTokens() {
        return this.separateQSManager.getExcludeWindowTokens();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public View getNotificationPanelView() {
        return ((OplusPanelViewPagerController) this.panelViewPagerController.get()).getNotificationPanelView();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public View getQSPanelView() {
        return ((OplusPanelViewPagerController) this.panelViewPagerController.get()).getQSPanelView();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public Integer getStatusBarTopSpacing() {
        return this.separateQSManager.getStatusBarTopSpacing();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public boolean handleExternalTouch(MotionEvent motionEvent) {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).stopHorizontalSlideSwitchOnCollapse(null);
        return ((OplusPanelViewPager) this.panelViewPager.get()).dispatchTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void initPanelViewPagerController() {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).init();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isBlurFractionAnimationRunning() {
        return this.separateQSManager.isBlurFractionAnimationRunning();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isClosing() {
        return this.separateQSManager.isClosing();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isDraggingX() {
        return ((OplusPanelViewPagerController) this.panelViewPagerController.get()).isDraggingX();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isFractionAnimationRunning() {
        return this.separateQSManager.isFractionAnimationRunning();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isFullyCollapsed() {
        return this.separateQSManager.isFullyCollapsed();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isFullyExpanded() {
        return this.separateQSManager.isFullyExpanded();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isInXOverscroll() {
        return ((OplusPanelViewPagerController) this.panelViewPagerController.get()).isInXOverScroll();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean isInputOnQsArea(float f) {
        OplusPanelViewPagerController oplusPanelViewPagerController = (OplusPanelViewPagerController) this.panelViewPagerController.get();
        boolean zIsRightArea = oplusPanelViewPagerController.isRightArea(f);
        return oplusPanelViewPagerController.isQsOnLeft() ? !zIsRightArea : zIsRightArea;
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void notifyNTEndMotionEvent(float f, boolean z) {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).notifyNTEndMotionEvent(f, z);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void notifySeparateQSEndMotionEvent(float f, boolean z) {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).notifySeparateQSEndMotionEvent(f, z);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final boolean onBackPressed() {
        return this.separateQSManager.onBackPressed();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void onScreenTurnedOff() {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).onScreenTurnedOff();
        this.guideEventTransfer.notifyScreenTurnedOff();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void onSeparateNotifyExpandChange(boolean z) {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).onSeparateNotifyExpandChange(z);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void onSystemIconScaleChanged(float f) {
        this.separateQSManager.onSystemIconScaleChanged(f);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public void setBrightnessMirrorController(BrightnessMirrorController brightnessMirrorController) {
        this.separateQSManager.setBrightnessMirrorController(brightnessMirrorController);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public void setBrightnessMirrorVisible(boolean z) {
        this.separateQSManager.setBrightnessMirrorVisible(z);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public void setPanelViewAlpha(float f) {
        ((OplusPanelViewPager) this.panelViewPager.get()).setAlpha(f);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public void setTouchAndAnimationDisabled(boolean z) {
        this.separateQSManager.setTouchAndAnimationDisabled(z);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public StateFlow shouldHideStatusBar() {
        return this.separateQSManager.shouldHideStatusBar();
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public void stopHorizontalSlideSwitchOnCollapse(PanelType panelType) {
        ((OplusPanelViewPagerController) this.panelViewPagerController.get()).stopHorizontalSlideSwitchOnCollapse(panelType);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void syncBlurFractionFromExternal(float f) {
        this.separateQSManager.syncBlurFractionFromExternal(f);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void updateNotifyExpandFraction(float f, boolean z) {
        this.guideEventTransfer.notifySeparateNotificationExpandState(f, z);
    }

    @Override // com.android.systemui.shade.OplusSeparateNotificationAndQSEx
    public final void updateQSExpandFraction(float f, float f2, boolean z) {
        boolean zIsKeyguardVisible$1 = ((OplusPanelViewPagerController) this.panelViewPagerController.get()).isKeyguardVisible$1();
        Lazy lazy = this.panelViewPagerController;
        if (zIsKeyguardVisible$1) {
            ((OplusPanelViewPagerController) lazy.get()).transferQNSwitchForKeyguard(f, f2, z);
        } else {
            ((OplusPanelViewPagerController) lazy.get()).updateQSExpandFraction(f, z, false);
        }
        this.guideEventTransfer.notifySeparateQSExpandState(f, z);
    }
}
