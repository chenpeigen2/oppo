package com.oplus.flashback.manager.panel;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.oplus.flashback.manager.DisplayConfigurationManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StackContainerLayout extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public Context mContext;
    public FadeImageLayout mFadeImageLayout;
    public OnOutSideTouchListener mOutSideTouchListener;
    public View mPanelView;
    public Rect mTempRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnOutSideTouchListener {
    }

    private Rect getTouchRegionForArrow() {
        View panelArrowLayout;
        Rect rect = new Rect();
        FlashViewsWindowManager flashViewsWindowManager = FlashViewsWindowManager.getInstance(this.mContext);
        if (flashViewsWindowManager != null && (panelArrowLayout = flashViewsWindowManager.getPanelArrowLayout()) != null && panelArrowLayout.getVisibility() == 0) {
            panelArrowLayout.getBoundsOnScreen(rect);
        }
        return rect;
    }

    public FadeImageLayout getFadeImageLayout() {
        return this.mFadeImageLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        this.mTempRect.setEmpty();
        Rect rect = this.mTempRect;
        if (this.mPanelView.getVisibility() == 0) {
            Rect rect2 = new Rect();
            this.mPanelView.getBoundsOnScreen(rect2);
            int arrowWidth = DisplayConfigurationManager.getArrowWidth();
            rect2.left += arrowWidth;
            rect2.right -= arrowWidth;
            rect.union(rect2);
        }
        internalInsetsInfo.touchableRegion.set(this.mTempRect);
        Rect touchRegionForArrow = getTouchRegionForArrow();
        if (touchRegionForArrow != null) {
            internalInsetsInfo.touchableRegion.op(touchRegionForArrow, Region.Op.UNION);
        }
        internalInsetsInfo.setTouchableInsets(3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        OnOutSideTouchListener onOutSideTouchListener;
        if (motionEvent.getAction() != 4 || (onOutSideTouchListener = this.mOutSideTouchListener) == null) {
            return false;
        }
        ((FlashViewsWindowManager$$ExternalSyntheticLambda9) onOutSideTouchListener).f$0.collapsePanelView();
        return true;
    }

    public void setOutSideTouchListener(OnOutSideTouchListener onOutSideTouchListener) {
        this.mOutSideTouchListener = onOutSideTouchListener;
    }
}
