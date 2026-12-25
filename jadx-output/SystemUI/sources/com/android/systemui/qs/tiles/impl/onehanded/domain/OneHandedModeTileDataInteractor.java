package com.android.systemui.qs.tiles.impl.onehanded.domain;

import android.os.UserHandle;
import com.android.systemui.accessibility.data.repository.OneHandedModeRepository;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.wm.shell.onehanded.OneHanded;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OneHandedModeTileDataInteractor implements QSTileDataInteractor {
    private final OneHandedModeRepository oneHandedModeRepository;

    public OneHandedModeTileDataInteractor(OneHandedModeRepository oneHandedModeRepository) {
        this.oneHandedModeRepository = oneHandedModeRepository;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(OneHanded.sIsSupportOneHandedMode));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow flowIsEnabled = this.oneHandedModeRepository.isEnabled(userHandle);
        OneHandedModeTileDataInteractor$tileData$$inlined$map$1 oneHandedModeTileDataInteractor$tileData$$inlined$map$1 = new OneHandedModeTileDataInteractor$tileData$$inlined$map$1();
        oneHandedModeTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowIsEnabled;
        VarHandle.storeStoreFence();
        return oneHandedModeTileDataInteractor$tileData$$inlined$map$1;
    }
}
