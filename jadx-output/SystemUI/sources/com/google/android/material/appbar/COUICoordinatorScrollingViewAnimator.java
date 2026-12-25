package com.google.android.material.appbar;

import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.coui.appcompat.log.COUILog;
import com.google.android.material.appbar.COUIViewOffsetHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class COUICoordinatorScrollingViewAnimator {
    private static final boolean DEBUG;
    private static final int DEFAULT_BASE_OFFSET = 0;
    private static final String TAG = "COUICoordinatorAnim";
    private int mBaseOffset;
    private final View mChild;
    private final COUIViewOffsetHelper mChildHelper;
    private final View mDependency;
    private final COUIViewOffsetHelper mDependencyHelper;
    private final COUIViewOffsetHelper.OnOffsetChangedListener mDependencyOffsetListener = new COUIViewOffsetHelper.OnOffsetChangedListener() { // from class: com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.1
        @Override // com.google.android.material.appbar.COUIViewOffsetHelper.OnOffsetChangedListener
        public void onOffsetAnimating(COUIViewOffsetHelper cOUIViewOffsetHelper, int i, float f, float f2) {
            COUICoordinatorScrollingViewAnimator.this.animateChildOffset(f, f2);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetHelper.OnOffsetChangedListener
        public void onOffsetChanged(COUIViewOffsetHelper cOUIViewOffsetHelper, int i, boolean z) {
            if (!z && COUICoordinatorScrollingViewAnimator.this.mChildHelper.isAnimatingOffset()) {
                COUICoordinatorScrollingViewAnimator.this.mChildHelper.cancelAnimateOffset();
            }
            COUICoordinatorScrollingViewAnimator.this.applyChildOffsetUnchecked();
        }
    };
    private boolean mInitialized;
    private final OffsetParamsProvider mProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface OffsetParamsProvider {
        int getOffsetDelta();

        int getOverlapPixels();

        int getVerticalLayoutGap();
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public COUICoordinatorScrollingViewAnimator(View view, View view2, COUIViewOffsetHelper cOUIViewOffsetHelper, COUIViewOffsetHelper cOUIViewOffsetHelper2, OffsetParamsProvider offsetParamsProvider) {
        this.mDependency = view;
        this.mChild = view2;
        this.mDependencyHelper = cOUIViewOffsetHelper;
        this.mChildHelper = cOUIViewOffsetHelper2;
        this.mProvider = offsetParamsProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyChildOffsetUnchecked() {
        int iComputeChildTarget = computeChildTarget();
        this.mChildHelper.setTopAndBottomOffset(iComputeChildTarget);
        if (DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iComputeChildTarget, "applyChildOffsetUnchecked target=", ", child.getTop()=");
            sbM.append(this.mChild.getTop());
            sbM.append(", child.getBottom()=");
            sbM.append(this.mChild.getBottom());
            COUILog.d(TAG, sbM.toString());
        }
    }

    private int computeChildTarget() {
        if (DEBUG) {
            COUILog.d(TAG, "computeChildTarget mBaseOffset=" + this.mBaseOffset + ", dependencyOffsetTop=" + this.mDependencyHelper.getTopAndBottomOffset() + ", getOffsetDelta=" + this.mProvider.getOffsetDelta() + ", getVerticalLayoutGap=" + this.mProvider.getVerticalLayoutGap() + ", getOverlapPixels=" + this.mProvider.getOverlapPixels());
        }
        return (((this.mBaseOffset + this.mDependencyHelper.getTopAndBottomOffset()) + this.mProvider.getOffsetDelta()) + this.mProvider.getVerticalLayoutGap()) - this.mProvider.getOverlapPixels();
    }

    public void animateChildOffset(float f, float f2) {
        if (this.mInitialized) {
            int iComputeChildTarget = computeChildTarget();
            this.mChildHelper.animateTopAndBottomOffset(iComputeChildTarget, f, f2, false);
            if (DEBUG) {
                StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, iComputeChildTarget, "animateChildOffset target=", ", bounce=", ", response=");
                sbM.append(f2);
                sbM.append(", child.getTop()=");
                sbM.append(this.mChild.getTop());
                COUILog.d(TAG, sbM.toString());
            }
        }
    }

    public void applyChildOffset() {
        if (this.mInitialized && !this.mChildHelper.isAnimatingOffset()) {
            int iComputeChildTarget = computeChildTarget();
            this.mChildHelper.setOffsetTopValue(iComputeChildTarget);
            this.mChildHelper.applyOffsets();
            if (DEBUG) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iComputeChildTarget, "applyChildOffset target=", ", child.getTop()=");
                sbM.append(this.mChild.getTop());
                sbM.append(", child.getBottom()=");
                sbM.append(this.mChild.getBottom());
                COUILog.d(TAG, sbM.toString());
            }
        }
    }

    public void initialize() {
        if (this.mInitialized) {
            return;
        }
        this.mBaseOffset = 0;
        if (DEBUG) {
            COUILog.d(TAG, "initialize baseOffset=" + this.mBaseOffset + ", dependency.getBottom()=" + this.mDependency.getBottom() + ", dependencyOffsetTop=" + this.mDependencyHelper.getTopAndBottomOffset() + ", childLayoutTop=" + this.mChildHelper.getLayoutTop());
        }
        updateChildLayoutTop(this.mDependency);
        this.mDependencyHelper.addOnOffsetChangedListener(this.mDependencyOffsetListener);
        this.mInitialized = true;
        applyChildOffset();
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public void release() {
        if (this.mInitialized) {
            this.mDependencyHelper.removeOnOffsetChangedListener(this.mDependencyOffsetListener);
            this.mChildHelper.cancelAnimateOffset();
            this.mInitialized = false;
        }
    }

    public void updateChildLayoutTop(View view) {
        this.mChildHelper.onUpdateViewLayout(view, this.mDependencyHelper.getLayoutTop());
    }
}
