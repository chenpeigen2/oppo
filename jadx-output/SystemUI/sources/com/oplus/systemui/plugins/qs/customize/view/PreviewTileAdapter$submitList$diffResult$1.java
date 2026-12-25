package com.oplus.systemui.plugins.qs.customize.view;

import androidx.recyclerview.widget.DiffUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PreviewTileAdapter$submitList$diffResult$1 extends DiffUtil.Callback {
    public /* synthetic */ List $newData;
    public /* synthetic */ PreviewTileAdapter this$0;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.this$0.getDataList().get(i), this.$newData.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        Object obj = this.this$0.getDataList().get(i);
        Object obj2 = this.$newData.get(i2);
        if ((obj instanceof GridData) && (obj2 instanceof GridData)) {
            return ((GridData) obj).getUniqueId() == ((GridData) obj2).getUniqueId();
        }
        if ((obj instanceof String) && (obj2 instanceof String)) {
            return obj.equals(obj2);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.$newData.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.this$0.getDataList().size();
    }
}
