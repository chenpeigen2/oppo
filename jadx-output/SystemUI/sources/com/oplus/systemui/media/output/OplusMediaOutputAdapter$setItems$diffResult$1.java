package com.oplus.systemui.media.output;

import androidx.recyclerview.widget.DiffUtil;
import com.android.systemui.media.dialog.MediaItem;
import com.oplus.systemui.media.output.OplusMediaOutputAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$setItems$diffResult$1 extends DiffUtil.Callback {
    public /* synthetic */ List $items;
    public /* synthetic */ OplusMediaOutputAdapter this$0;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$0;
        OplusMediaOutputAdapter.Companion companion = OplusMediaOutputAdapter.Companion;
        return Intrinsics.areEqual(((MediaItem.DeviceMediaItem) oplusMediaOutputAdapter.getMMediaItemList().get(i)).getMediaDevice().getId(), ((MediaItem.DeviceMediaItem) this.$items.get(i2)).getMediaDevice().getId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final Object getChangePayload(int i, int i2) {
        return this.this$0;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.$items.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$0;
        OplusMediaOutputAdapter.Companion companion = OplusMediaOutputAdapter.Companion;
        return oplusMediaOutputAdapter.getMMediaItemList().size();
    }
}
