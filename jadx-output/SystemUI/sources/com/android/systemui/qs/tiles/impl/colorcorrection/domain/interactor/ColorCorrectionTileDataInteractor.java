package com.android.systemui.qs.tiles.impl.colorcorrection.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.accessibility.data.repository.ColorCorrectionRepository;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ColorCorrectionTileDataInteractor implements QSTileDataInteractor {
    private final ColorCorrectionRepository colorCorrectionRepository;

    public ColorCorrectionTileDataInteractor(ColorCorrectionRepository colorCorrectionRepository) {
        this.colorCorrectionRepository = colorCorrectionRepository;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow flowIsEnabled = this.colorCorrectionRepository.isEnabled(userHandle);
        ColorCorrectionTileDataInteractor$tileData$$inlined$map$1 colorCorrectionTileDataInteractor$tileData$$inlined$map$1 = new ColorCorrectionTileDataInteractor$tileData$$inlined$map$1();
        colorCorrectionTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowIsEnabled;
        VarHandle.storeStoreFence();
        return colorCorrectionTileDataInteractor$tileData$$inlined$map$1;
    }
}
