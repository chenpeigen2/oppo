package com.android.wm.shell.common.split;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class ResizingEffectPolicy {
    private final ParallaxSpec mParallaxSpec;
    private final int mParallaxType;
    private final SplitLayout mSplitLayout;
    int mShrinkSide = -1;
    int mDimmingSide = -1;
    final Point mRetreatingSideParallax = new Point();
    final Point mAdvancingSideParallax = new Point();
    float mDimValue = 0.0f;
    final Rect mRetreatingContent = new Rect();
    final Rect mRetreatingSurface = new Rect();
    final Rect mAdvancingContent = new Rect();
    final Rect mAdvancingSurface = new Rect();
    final Rect mTempRect = new Rect();
    final Rect mTempRect2 = new Rect();

    public ResizingEffectPolicy(int i, SplitLayout splitLayout) {
        this.mParallaxType = i;
        this.mSplitLayout = splitLayout;
        if (i == 1) {
            this.mParallaxSpec = new DismissingParallaxSpec();
            return;
        }
        if (i == 2) {
            this.mParallaxSpec = new CenterParallaxSpec();
            return;
        }
        if (i == 3) {
            this.mParallaxSpec = new FlexParallaxSpec();
        } else if (i != 4) {
            this.mParallaxSpec = new NoParallaxSpec();
        } else {
            this.mParallaxSpec = new FlexHybridParallaxSpec();
        }
    }

    public void adjustDimSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        int i = this.mDimmingSide;
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                transaction.setAlpha(surfaceControl, 0.0f).hide(surfaceControl);
                transaction.setAlpha(surfaceControl2, 0.0f).hide(surfaceControl2);
                return;
            } else {
                surfaceControl2 = surfaceControl;
                surfaceControl = surfaceControl2;
            }
        }
        transaction.setAlpha(surfaceControl, this.mDimValue).setVisibility(surfaceControl, this.mDimValue > 0.001f);
        transaction.setAlpha(surfaceControl2, 0.0f).setVisibility(surfaceControl2, false);
    }

    public void adjustRootSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        int i = this.mParallaxType;
        if (i == 1) {
            int i2 = this.mDimmingSide;
            if (i2 == 1 || i2 == 2) {
                this.mTempRect.set(this.mSplitLayout.getTopLeftBounds());
                this.mTempRect2.set(this.mSplitLayout.getBottomRightBounds());
            } else {
                if (i2 == 3 || i2 == 4) {
                    this.mTempRect.set(this.mSplitLayout.getBottomRightBounds());
                    this.mTempRect2.set(this.mSplitLayout.getTopLeftBounds());
                    surfaceControl2 = surfaceControl;
                    surfaceControl = surfaceControl2;
                }
                surfaceControl = null;
                surfaceControl2 = null;
            }
        } else if (i == 2 || i == 3 || i == 4) {
            int i3 = this.mShrinkSide;
            if (i3 == 1 || i3 == 2) {
                this.mTempRect.set(this.mSplitLayout.getTopLeftBounds());
                this.mTempRect2.set(this.mSplitLayout.getBottomRightBounds());
            } else {
                if (i3 == 3 || i3 == 4) {
                    this.mTempRect.set(this.mSplitLayout.getBottomRightBounds());
                    this.mTempRect2.set(this.mSplitLayout.getTopLeftBounds());
                    surfaceControl2 = surfaceControl;
                    surfaceControl = surfaceControl2;
                }
                surfaceControl = null;
                surfaceControl2 = null;
            }
        } else {
            surfaceControl = null;
            surfaceControl2 = null;
        }
        if (this.mParallaxType == 0 || surfaceControl == null || surfaceControl2 == null) {
            return;
        }
        int i4 = this.mTempRect.left;
        Point point = this.mRetreatingSideParallax;
        transaction.setPosition(surfaceControl, i4 + point.x, r0.top + point.y);
        Rect rect = this.mTempRect;
        Point point2 = this.mRetreatingSideParallax;
        rect.offsetTo(-point2.x, -point2.y);
        transaction.setWindowCrop(surfaceControl, this.mTempRect);
        int i5 = this.mTempRect2.left;
        Point point3 = this.mAdvancingSideParallax;
        transaction.setPosition(surfaceControl2, i5 + point3.x, r9.top + point3.y);
        Rect rect2 = this.mTempRect2;
        Point point4 = this.mAdvancingSideParallax;
        rect2.offsetTo(-point4.x, -point4.y);
        transaction.setWindowCrop(surfaceControl2, this.mTempRect2);
    }

    public void applyDividerPosition(int i, boolean z, DividerSnapAlgorithm dividerSnapAlgorithm, SplitState splitState) {
        this.mDimmingSide = -1;
        this.mRetreatingSideParallax.set(0, 0);
        this.mAdvancingSideParallax.set(0, 0);
        this.mDimValue = 0.0f;
        Rect rootBounds = this.mSplitLayout.getRootBounds();
        SplitLayout splitLayout = this.mSplitLayout;
        boolean z2 = !z ? i >= splitLayout.getTopLeftContentBounds().bottom : i >= splitLayout.getTopLeftContentBounds().right;
        if (z2) {
            this.mShrinkSide = z ? 1 : 2;
            this.mRetreatingContent.set(this.mSplitLayout.getTopLeftContentBounds());
            this.mRetreatingSurface.set(this.mSplitLayout.getTopLeftBounds());
            this.mAdvancingContent.set(this.mSplitLayout.getBottomRightContentBounds());
            this.mAdvancingSurface.set(this.mSplitLayout.getBottomRightBounds());
        } else {
            this.mShrinkSide = z ? 3 : 4;
            this.mRetreatingContent.set(this.mSplitLayout.getBottomRightContentBounds());
            this.mRetreatingSurface.set(this.mSplitLayout.getBottomRightBounds());
            this.mAdvancingContent.set(this.mSplitLayout.getTopLeftContentBounds());
            this.mAdvancingSurface.set(this.mSplitLayout.getTopLeftBounds());
        }
        int dimmingSide = this.mParallaxSpec.getDimmingSide(i, dividerSnapAlgorithm, z);
        this.mDimmingSide = dimmingSide;
        if (dimmingSide != -1) {
            this.mDimValue = this.mParallaxSpec.getDimValue(i, dividerSnapAlgorithm);
        }
        this.mParallaxSpec.getParallax(this.mRetreatingSideParallax, this.mAdvancingSideParallax, i, dividerSnapAlgorithm, z, rootBounds, this.mRetreatingSurface, this.mRetreatingContent, this.mAdvancingSurface, this.mAdvancingContent, this.mDimmingSide, z2, splitState);
    }
}
