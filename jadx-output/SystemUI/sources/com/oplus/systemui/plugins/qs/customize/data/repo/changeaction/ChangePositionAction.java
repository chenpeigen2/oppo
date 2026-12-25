package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ChangePositionAction extends BaseActionForB {
    public int fromPosition;
    public int toPosition;

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB
    public Object apply(List<TileConfig> list, Continuation continuation) {
        int i = this.toPosition;
        int i2 = this.fromPosition;
        if (i == i2) {
            return list;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        TileConfig tileConfig = (TileConfig) mutableList.remove(i2);
        int size = mutableList.size();
        if (i > size) {
            i = size;
        }
        mutableList.add(i, tileConfig);
        return CollectionsKt___CollectionsKt.toList(mutableList);
    }
}
