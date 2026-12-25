package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.model.SpanSizeKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ClipTileSize extends BaseActionForA {
    private final SpanSize newSpanSize;
    private final String tileSpec;

    public ClipTileSize(String str, SpanSize spanSize) {
        super(true);
        this.tileSpec = str;
        this.newSpanSize = spanSize;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA
    public Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, Continuation continuation) {
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(((TileConfig) it.next()).getTileSpec(), this.tileSpec)) {
                break;
            }
            i++;
        }
        if (i >= 0 && SpanSizeKt.isLessThan(this.newSpanSize, ((TileConfig) mutableList.get(i)).getSize())) {
            mutableList.set(i, TileConfig.copy$default((TileConfig) mutableList.get(i), null, this.newSpanSize, null, null, 13));
        }
        return mutableList;
    }

    public final String component1() {
        return this.tileSpec;
    }

    public final SpanSize component2() {
        return this.newSpanSize;
    }

    public final ClipTileSize copy(String str, SpanSize spanSize) {
        return new ClipTileSize(str, spanSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipTileSize)) {
            return false;
        }
        ClipTileSize clipTileSize = (ClipTileSize) obj;
        return Intrinsics.areEqual(this.tileSpec, clipTileSize.tileSpec) && Intrinsics.areEqual(this.newSpanSize, clipTileSize.newSpanSize);
    }

    public final SpanSize getNewSpanSize() {
        return this.newSpanSize;
    }

    public final String getTileSpec() {
        return this.tileSpec;
    }

    public final int hashCode() {
        return this.newSpanSize.hashCode() + (this.tileSpec.hashCode() * 31);
    }

    public String toString() {
        return "ClipTileSize(tileSpec=" + this.tileSpec + ", newSpanSize=" + this.newSpanSize + ")";
    }
}
