package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.plugins.qs.TileSpecOperate;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TileSpecRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Object addTile(int i, TileSpec tileSpec, int i2, Continuation continuation);

    ReceiveChannel getTilesUpgradePath();

    StateFlow isAvailable();

    default Object modifyTiles(int i, List<? extends TileSpec> list, List<? extends TileSpecOperate> list2, Continuation continuation) {
        Object tiles = setTiles(i, list, continuation);
        return tiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? tiles : Unit.INSTANCE;
    }

    Object prependDefault(int i, Continuation continuation);

    Object reconcileRestore(RestoreData restoreData, Set<? extends TileSpec> set, Continuation continuation);

    Object removePackage(String str, int i, Continuation continuation);

    Object removeTiles(int i, Collection<? extends TileSpec> collection, Continuation continuation);

    Object resetToDefault(int i, Continuation continuation);

    Object setTiles(int i, List<? extends TileSpec> list, Continuation continuation);

    Object tilesSpecs(int i, Continuation continuation);
}
