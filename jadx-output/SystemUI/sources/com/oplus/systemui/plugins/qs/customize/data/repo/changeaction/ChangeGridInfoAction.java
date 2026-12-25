package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ChangeGridInfoAction extends BaseActionForA {
    public final int newColCount;
    public final int newRowCount;

    public ChangeGridInfoAction(int i, int i2) {
        super(true);
        this.newColCount = i;
        this.newRowCount = i2;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA
    public Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, Continuation continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final ChangeGridInfoAction copy(int i, int i2) {
        return new ChangeGridInfoAction(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeGridInfoAction)) {
            return false;
        }
        ChangeGridInfoAction changeGridInfoAction = (ChangeGridInfoAction) obj;
        return this.newColCount == changeGridInfoAction.newColCount && this.newRowCount == changeGridInfoAction.newRowCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.newRowCount) + (Integer.hashCode(this.newColCount) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("ChangeGridInfoAction(newColCount=", this.newColCount, this.newRowCount, ", newRowCount=", ")");
    }
}
