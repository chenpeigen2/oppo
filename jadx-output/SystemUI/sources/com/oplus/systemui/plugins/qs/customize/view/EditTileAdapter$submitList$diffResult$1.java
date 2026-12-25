package com.oplus.systemui.plugins.qs.customize.view;

import androidx.recyclerview.widget.DiffUtil;
import com.oplusos.systemui.common.viewholder.GridData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EditTileAdapter$submitList$diffResult$1 extends DiffUtil.Callback {
    public /* synthetic */ List $newData;
    public /* synthetic */ List $newLocList;
    public /* synthetic */ List $oldLocList;
    public /* synthetic */ EditTileAdapter this$0;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.this$0.getDataList().get(i), this.$newData.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return ((GridData) this.this$0.getDataList().get(i)).getUniqueId() == ((GridData) this.$newData.get(i2)).getUniqueId() && Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(this.$oldLocList, i), CollectionsKt___CollectionsKt.getOrNull(this.$newLocList, i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final Object getChangePayload(int i, int i2) {
        return this.this$0;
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
