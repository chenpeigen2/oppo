package com.android.systemui.qs.tiles.impl.reducebrightness.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.ReduceBrightColorsController;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.util.kotlin.ReduceBrightColorsControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ReduceBrightColorsTileDataInteractor implements QSTileDataInteractor {
    private final CoroutineContext bgCoroutineContext;
    public final boolean isAvailable;
    private final ReduceBrightColorsController reduceBrightColorsController;

    public ReduceBrightColorsTileDataInteractor(CoroutineContext coroutineContext, boolean z, ReduceBrightColorsController reduceBrightColorsController) {
        this.bgCoroutineContext = coroutineContext;
        this.isAvailable = z;
        this.reduceBrightColorsController = reduceBrightColorsController;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(this.isAvailable));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(ReduceBrightColorsControllerExtKt.isEnabled(this.reduceBrightColorsController));
        ReduceBrightColorsTileDataInteractor$tileData$$inlined$map$1 reduceBrightColorsTileDataInteractor$tileData$$inlined$map$1 = new ReduceBrightColorsTileDataInteractor$tileData$$inlined$map$1();
        reduceBrightColorsTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(reduceBrightColorsTileDataInteractor$tileData$$inlined$map$1, this.bgCoroutineContext);
    }
}
