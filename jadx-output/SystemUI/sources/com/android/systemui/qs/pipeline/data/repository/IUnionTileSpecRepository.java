package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.Collection;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IUnionTileSpecRepository {
    Object addTileSpec(int i, TileSpec tileSpec, int i2, Continuation continuation);

    Object removeTileSpec(int i, Collection<? extends TileSpec> collection, Continuation continuation);
}
