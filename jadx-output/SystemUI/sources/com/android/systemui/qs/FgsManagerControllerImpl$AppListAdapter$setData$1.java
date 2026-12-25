package com.android.systemui.qs;

import androidx.recyclerview.widget.DiffUtil;
import com.android.systemui.qs.FgsManagerControllerImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl$AppListAdapter$setData$1 extends DiffUtil.Callback {
    public /* synthetic */ List $newData;
    public /* synthetic */ Ref$ObjectRef $oldData;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return ((FgsManagerControllerImpl.RunningApp) ((List) this.$oldData.element).get(i)).getStopped() == ((FgsManagerControllerImpl.RunningApp) this.$newData.get(i2)).getStopped();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(((List) this.$oldData.element).get(i), this.$newData.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.$newData.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return ((List) this.$oldData.element).size();
    }
}
