package com.oplus.systemui.qs.pipeline.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor;
import com.oplus.systemui.qs.pipeline.domain.interactor.OplusTileModifyInteractor;
import com.oplus.systemui.qs.pipeline.domain.interactor.SysInlineServiceRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSPipelineCoreStartable implements CoreStartable {
    private final AirplaneModeConfirmInteractor airplaneModeConfirmInteractor;
    private final CurrentTilesInteractor currentTilesInteractor;
    private final SysInlineServiceRepository sysInlineServiceRepository;
    private final OplusTileModifyInteractor tileModifyInteractor;

    public OplusQSPipelineCoreStartable(CurrentTilesInteractor currentTilesInteractor, OplusTileModifyInteractor oplusTileModifyInteractor, AirplaneModeConfirmInteractor airplaneModeConfirmInteractor, SysInlineServiceRepository sysInlineServiceRepository) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.tileModifyInteractor = oplusTileModifyInteractor;
        this.airplaneModeConfirmInteractor = airplaneModeConfirmInteractor;
        this.sysInlineServiceRepository = sysInlineServiceRepository;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.tileModifyInteractor.init(this.currentTilesInteractor);
        this.sysInlineServiceRepository.init(this.currentTilesInteractor);
        this.airplaneModeConfirmInteractor.init();
    }
}
