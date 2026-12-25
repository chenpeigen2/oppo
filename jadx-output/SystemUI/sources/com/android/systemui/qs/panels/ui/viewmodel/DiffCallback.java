package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.recyclerview.widget.DiffUtil;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DiffCallback extends DiffUtil.Callback {
    private final List<TileSpec> currentList;
    private final List<TileSpec> newList;

    /* JADX WARN: Multi-variable type inference failed */
    public DiffCallback(List<? extends TileSpec> list, List<? extends TileSpec> list2) {
        this.currentList = list;
        this.newList = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return areItemsTheSame(i, i2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.currentList.get(i), this.newList.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.newList.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.currentList.size();
    }
}
