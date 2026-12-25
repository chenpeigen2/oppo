package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.log.COUILog;
import com.google.android.material.appbar.COUIViewOffsetHelper;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class COUIViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior {
    private static final boolean DEBUG;
    private static final String TAG = "COUIViewOffsetBehavior";
    COUIViewOffsetHelper mViewOffsetHelper;
    private int tempLeftRightOffset;
    private int tempTopBottomOffset;

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public COUIViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }

    private View findAppBarDependency(CoordinatorLayout coordinatorLayout, View view) {
        List dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) dependencies.get(i);
            if ((view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout)) {
                return view2;
            }
        }
        return null;
    }

    public boolean animateTopAndBottomOffset(int i, float f, float f2, boolean z) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.animateTopAndBottomOffset(i, f, f2, z);
        }
        this.tempTopBottomOffset = i;
        return false;
    }

    public void cancelAnimateOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.cancelAnimateOffset();
        }
    }

    public int getAnimateTopAndBottomOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getAnimateTopAndBottomOffset();
        }
        return 0;
    }

    public int getLeftAndRightOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getLeftAndRightOffset();
        }
        return 0;
    }

    public int getTempLeftRightOffset() {
        return this.tempLeftRightOffset;
    }

    public int getTempTopBottomOffset() {
        return this.tempTopBottomOffset;
    }

    public int getTopAndBottomOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getTopAndBottomOffset();
        }
        return 0;
    }

    public boolean isAnimatingOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isAnimatingOffset();
    }

    public boolean isHorizontalOffsetEnabled() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isHorizontalOffsetEnabled();
    }

    public boolean isVerticalOffsetEnabled() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isVerticalOffsetEnabled();
    }

    public void layoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.onLayoutChild(i, v);
    }

    public boolean layoutRequestTopAndBottomOffset(int i) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.layoutRequestTopAndBottomOffset(i);
        }
        this.tempTopBottomOffset = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean z = DEBUG;
        if (z) {
            COUILog.d(TAG, "COUIViewOffsetBehavior.onLayoutChild child Bottom = " + v.getBottom() + " SimpleName = " + v.getClass().getSimpleName());
        }
        layoutChild(coordinatorLayout, v, i);
        if (this.mViewOffsetHelper == null) {
            this.mViewOffsetHelper = new COUIViewOffsetHelper(v);
        }
        this.mViewOffsetHelper.onViewLayout();
        boolean zIsAnimatingOffset = this.mViewOffsetHelper.isAnimatingOffset();
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (zIsAnimatingOffset) {
            cOUIViewOffsetHelper.applyOffsets(cOUIViewOffsetHelper.getAnimateTopAndBottomOffset());
        } else {
            cOUIViewOffsetHelper.applyOffsets();
        }
        int i2 = this.tempTopBottomOffset;
        if (i2 != 0) {
            this.mViewOffsetHelper.setTopAndBottomOffset(i2);
            this.tempTopBottomOffset = 0;
        }
        int i3 = this.tempLeftRightOffset;
        if (i3 != 0) {
            this.mViewOffsetHelper.setLeftAndRightOffset(i3);
            this.tempLeftRightOffset = 0;
        }
        if (!z) {
            return true;
        }
        COUILog.d(TAG, "after COUIViewOffsetBehavior.onLayoutChild child Bottom = " + v.getBottom() + " SimpleName = " + v.getClass().getSimpleName());
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setHorizontalOffsetEnabled(z);
        }
    }

    public boolean setLeftAndRightOffset(int i) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.setLeftAndRightOffset(i);
        }
        this.tempLeftRightOffset = i;
        return false;
    }

    public void setOnAnimateUpdateListener(COUIViewOffsetHelper.OnAnimateUpdateListener onAnimateUpdateListener) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setOnAnimateUpdateListener(onAnimateUpdateListener);
        }
    }

    public void setTempLeftRightOffset(int i) {
        this.tempLeftRightOffset = i;
    }

    public void setTempTopBottomOffset(int i) {
        this.tempTopBottomOffset = i;
    }

    public boolean setTopAndBottomOffset(int i) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.setTopAndBottomOffset(i);
        }
        this.tempTopBottomOffset = i;
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setVerticalOffsetEnabled(z);
        }
    }

    public COUIViewOffsetBehavior() {
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }
}
