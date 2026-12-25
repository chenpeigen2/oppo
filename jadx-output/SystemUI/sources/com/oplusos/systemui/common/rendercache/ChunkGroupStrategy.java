package com.oplusos.systemui.common.rendercache;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ChunkGroupStrategy implements RenderBoosterGroupStrategy {
    public static final Companion Companion = new Companion();
    public final int totalFrames;
    public final int viewsPerGroup;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public ChunkGroupStrategy(int i, int i2) {
        this.viewsPerGroup = i;
        this.totalFrames = i2;
    }

    @Override // com.oplusos.systemui.common.rendercache.RenderBoosterGroupStrategy
    public int getTotalFrames() {
        return this.totalFrames;
    }

    @Override // com.oplusos.systemui.common.rendercache.RenderBoosterGroupStrategy
    public int getViewsPerGroup() {
        return this.viewsPerGroup;
    }

    @Override // com.oplusos.systemui.common.rendercache.RenderBoosterGroupStrategy
    public List<List<RenderBooster>> partition(List<RenderBooster> list) {
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<List<RenderBooster>> listChunked = CollectionsKt___CollectionsKt.chunked(list, getViewsPerGroup());
        if (listChunked.size() <= getTotalFrames()) {
            return listChunked;
        }
        List<List<RenderBooster>> list2 = listChunked;
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.take(list2, getTotalFrames() - 1), (Iterable) CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__IterablesKt.flatten(CollectionsKt___CollectionsKt.drop(list2, getTotalFrames() - 1))));
    }
}
