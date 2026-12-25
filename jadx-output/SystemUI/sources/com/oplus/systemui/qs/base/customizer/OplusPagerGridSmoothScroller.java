package com.oplus.systemui.qs.base.customizer;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPagerGridSmoothScroller extends LinearSmoothScroller {
    public final RecyclerView mRecyclerView;

    public OplusPagerGridSmoothScroller(RecyclerView recyclerView) {
        super(recyclerView.getContext());
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 260.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        RecyclerView recyclerView = this.mRecyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        if (!(layoutManager instanceof OplusPagerGridLayoutManager)) {
            super.onTargetFound(view, state, action);
            return;
        }
        int[] snapOffset = ((OplusPagerGridLayoutManager) layoutManager).getSnapOffset(recyclerView.getChildAdapterPosition(view));
        int i = snapOffset[0];
        int i2 = snapOffset[1];
        int iCalculateTimeForScrolling = calculateTimeForScrolling(Math.max(Math.abs(i), Math.abs(i2)));
        if (iCalculateTimeForScrolling > 0) {
            action.update(i, i2, null, iCalculateTimeForScrolling);
        }
    }
}
