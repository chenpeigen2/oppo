package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import kotlin.Deprecated;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ShadeViewControllerEmptyImpl implements ShadeViewController, ShadeBackActionInteractor, ShadeLockscreenInteractor, PanelExpansionInteractor {
    private final ShadeHeadsUpTrackerEmptyImpl shadeHeadsUpTracker = new ShadeHeadsUpTrackerEmptyImpl();
    private final ShadeFoldAnimatorEmptyImpl shadeFoldAnimator = new ShadeFoldAnimatorEmptyImpl();
    private final MutableStateFlow udfpsTransitionToFullShadeProgress = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void animateCollapseQs(boolean z) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void blockExpansionForCurrentTouch() {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final boolean canBeCollapsed$1() {
        return false;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public void collapse(boolean z, float f, String str) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean enableKeyguardClockDragAnim() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void expandToNotifications() {
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public int getBarState() {
        return 0;
    }

    public /* bridge */ /* synthetic */ float getEmptyDragAmount() {
        return super.getEmptyDragAmount();
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public boolean handleExternalInterceptTouch(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public boolean handleExternalTouch(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isCollapsing() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean isExpanded() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyCollapsed() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyExpanded() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isPanelExpanded() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isTracking() {
        return false;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final boolean isViewEnabled() {
        return false;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void onBackPressed() {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    @Deprecated
    public void onStatusBarLongPress(MotionEvent motionEvent) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViewGroupFade() {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViews(boolean z) {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void setAlpha(int i, boolean z) {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public void setAlphaChangeAnimationEndAction(Runnable runnable) {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public void setAmbientIndicationBottomPadding(int i) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setBlockClockDragFlag(boolean z) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public void setEmptyDragAmount(float f) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    @Deprecated
    public void setKeyguardStatusBarAlpha(float f) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    @Deprecated
    public void setOverStretchAmount(float f) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    @Deprecated
    public void setPulsing(boolean z) {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public void setQsScrimEnabled(boolean z) {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void showAodUi() {
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void transitionToExpandedShade(long j) {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void updateSystemUiStateFlags() {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void updateTouchableRegion() {
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public ShadeFoldAnimatorEmptyImpl getShadeFoldAnimator() {
        return this.shadeFoldAnimator;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public ShadeHeadsUpTrackerEmptyImpl getShadeHeadsUpTracker() {
        return this.shadeHeadsUpTracker;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public MutableStateFlow getUdfpsTransitionToFullShadeProgress() {
        return this.udfpsTransitionToFullShadeProgress;
    }
}
