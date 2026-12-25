package com.oplus.systemui.qs.pipeline.data.repository;

import com.android.systemui.plugins.qs.SepTileSpecRepository;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SepTileSpecRepositoryStub implements SepTileSpecRepository {
    @Override // com.android.systemui.plugins.qs.SepTileSpecRepository
    public Object addTile(int i, String str, int i2, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.plugins.qs.SepTileSpecRepository
    public Object reconcileRestore(int i, String str, boolean z, Set<String> set, Set<String> set2, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.plugins.qs.SepTileSpecRepository
    public Object removeTiles(int i, Collection<String> collection, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.plugins.qs.SepTileSpecRepository
    public Object setTiles(int i, List<String> list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.plugins.qs.SepTileSpecRepository
    public Object tilesSpecs(int i, Continuation continuation) {
        return FlowKt.flowOf((Object[]) new List[0]);
    }
}
