package com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RecyclerViewDragHelper$scrollListener$1 extends RecyclerView.OnScrollListener {
    public /* synthetic */ RecyclerViewDragHelper this$0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        RecyclerViewDragHelper recyclerViewDragHelper = this.this$0;
        if (i != 0) {
            if (i != 3) {
                return;
            }
            recyclerView.removeCallbacks(recyclerViewDragHelper.dragRunnable);
        } else if (recyclerViewDragHelper.outputDragData != null) {
            recyclerViewDragHelper.moveIfNecessary(false);
        }
    }
}
