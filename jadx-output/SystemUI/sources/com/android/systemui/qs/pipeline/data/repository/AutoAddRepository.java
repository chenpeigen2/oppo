package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AutoAddRepository {
    Object autoAddedTiles(int i, Continuation continuation);

    Object markTileAdded(int i, TileSpec tileSpec, Continuation continuation);

    Object reconcileRestore(RestoreData restoreData, Continuation continuation);

    Object unmarkTileAdded(int i, TileSpec tileSpec, Continuation continuation);
}
