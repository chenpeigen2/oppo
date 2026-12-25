package com.android.systemui.qs.pipeline.data.restoreprocessors;

import android.os.UserHandle;
import android.util.SparseIntArray;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.model.RestoreProcessor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WorkTileRestoreProcessor implements RestoreProcessor {
    public static final Companion Companion = new Companion();
    private static final TileSpec TILE_SPEC = TileSpec.Companion.create("work");
    private final SparseIntArray lastRestorePosition = new SparseIntArray();
    private final MutableSharedFlow _removeTrackingForUser = SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final int pollLastPosition(int i) {
        int i2;
        synchronized (this.lastRestorePosition) {
            CustomizeFeatureOption.setSupportWorTileAnime(true);
            i2 = this.lastRestorePosition.get(i, 4);
            this.lastRestorePosition.delete(i);
        }
        return i2;
    }

    @Override // com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    public Object postProcessRestore(RestoreData restoreData, Continuation continuation) {
        List<TileSpec> restoredTiles = restoreData.getRestoredTiles();
        TileSpec tileSpec = TILE_SPEC;
        if (!restoredTiles.contains(tileSpec)) {
            return Unit.INSTANCE;
        }
        synchronized (this.lastRestorePosition) {
            this.lastRestorePosition.put(restoreData.getUserId(), restoreData.getRestoredTiles().indexOf(tileSpec));
        }
        Object objEmit = this._removeTrackingForUser.emit(Boxing.boxInt(restoreData.getUserId()), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    public /* bridge */ /* synthetic */ Object preProcessRestore(RestoreData restoreData, Continuation continuation) {
        return super.preProcessRestore(restoreData, continuation);
    }

    public final Flow removeTrackingForUser(UserHandle userHandle) {
        MutableSharedFlow mutableSharedFlow = this._removeTrackingForUser;
        WorkTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1 workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1 = new WorkTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1();
        workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1.$this_unsafeTransform$inlined = mutableSharedFlow;
        workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1.$userHandle$inlined = userHandle;
        VarHandle.storeStoreFence();
        WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1 = new WorkTileRestoreProcessor$removeTrackingForUser$$inlined$map$1();
        workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1.$this_unsafeTransform$inlined = workTileRestoreProcessor$removeTrackingForUser$$inlined$filter$1;
        VarHandle.storeStoreFence();
        return workTileRestoreProcessor$removeTrackingForUser$$inlined$map$1;
    }
}
