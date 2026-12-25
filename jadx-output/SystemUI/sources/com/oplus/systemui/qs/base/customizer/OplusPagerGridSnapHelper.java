package com.oplus.systemui.qs.base.customizer;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPagerGridSnapHelper extends SnapHelper {
    public int mFlingThreshold = 1000;
    public RecyclerView mRecyclerView;

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        return layoutManager instanceof OplusPagerGridLayoutManager ? ((OplusPagerGridLayoutManager) layoutManager).getSnapOffset(layoutManager.getPosition(view)) : new int[2];
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new OplusPagerGridSmoothScroller(this.mRecyclerView);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof OplusPagerGridLayoutManager) {
            return ((OplusPagerGridLayoutManager) layoutManager).findSnapView();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int i3;
        int i4;
        int totalPageCount;
        int i5;
        if (!(layoutManager instanceof OplusPagerGridLayoutManager)) {
            return -1;
        }
        OplusPagerGridLayoutManager oplusPagerGridLayoutManager = (OplusPagerGridLayoutManager) layoutManager;
        if (oplusPagerGridLayoutManager.mShouldReverseLayout) {
            i = -i;
        }
        if (oplusPagerGridLayoutManager.canScrollHorizontally()) {
            int i6 = this.mFlingThreshold;
            if (i > i6) {
                totalPageCount = oplusPagerGridLayoutManager.mLastPageIndex + 1;
                if (totalPageCount >= oplusPagerGridLayoutManager.getTotalPageCount()) {
                    totalPageCount = oplusPagerGridLayoutManager.getTotalPageCount() - 1;
                }
                i5 = oplusPagerGridLayoutManager.mOnePageSize;
                return totalPageCount * i5;
            }
            if (i >= (-i6)) {
                return -1;
            }
            int i7 = oplusPagerGridLayoutManager.mLastPageIndex - 1;
            i3 = i7 >= 0 ? i7 : 0;
            i4 = oplusPagerGridLayoutManager.mOnePageSize;
            return ((i3 * i4) + i4) - 1;
        }
        if (!oplusPagerGridLayoutManager.canScrollVertically()) {
            return -1;
        }
        int i8 = this.mFlingThreshold;
        if (i2 > i8) {
            totalPageCount = oplusPagerGridLayoutManager.mLastPageIndex + 1;
            if (totalPageCount >= oplusPagerGridLayoutManager.getTotalPageCount()) {
                totalPageCount = oplusPagerGridLayoutManager.getTotalPageCount() - 1;
            }
            i5 = oplusPagerGridLayoutManager.mOnePageSize;
            return totalPageCount * i5;
        }
        if (i2 >= (-i8)) {
            return -1;
        }
        int i9 = oplusPagerGridLayoutManager.mLastPageIndex - 1;
        i3 = i9 >= 0 ? i9 : 0;
        i4 = oplusPagerGridLayoutManager.mOnePageSize;
        return ((i3 * i4) + i4) - 1;
    }

    @Override // androidx.recyclerview.widget.SnapHelper, androidx.recyclerview.widget.RecyclerView.OnFlingListener
    public final boolean onFling(int i, int i2) {
        boolean z;
        int iFindTargetSnapPosition;
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager == null || this.mRecyclerView.getAdapter() == null) {
            return false;
        }
        int i3 = this.mFlingThreshold;
        if ((Math.abs(i2) <= i3 && Math.abs(i) <= i3) || !((z = layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider))) {
            return false;
        }
        OplusPagerGridSmoothScroller oplusPagerGridSmoothScroller = !z ? null : new OplusPagerGridSmoothScroller(this.mRecyclerView);
        if (oplusPagerGridSmoothScroller == null || (iFindTargetSnapPosition = findTargetSnapPosition(layoutManager, i, i2)) == -1) {
            return false;
        }
        oplusPagerGridSmoothScroller.setTargetPosition(iFindTargetSnapPosition);
        layoutManager.startSmoothScroll(oplusPagerGridSmoothScroller);
        return true;
    }

    public void setFlingThreshold(int i) {
        this.mFlingThreshold = i;
    }
}
