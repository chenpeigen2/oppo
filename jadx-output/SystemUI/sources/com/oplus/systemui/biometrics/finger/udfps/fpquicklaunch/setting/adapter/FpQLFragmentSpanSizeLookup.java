package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLFragmentSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {
    private final RecyclerView.Adapter mAdapter;
    public final int mColumnNum;

    public FpQLFragmentSpanSizeLookup(RecyclerView.Adapter adapter, int i) {
        this.mAdapter = adapter;
        this.mColumnNum = i;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        if (this.mAdapter.getItemViewType(i) == 1) {
            return 1;
        }
        return this.mColumnNum;
    }
}
