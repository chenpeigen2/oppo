package com.oplus.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository;
import com.android.systemui.qs.pipeline.shared.QSPipelineLoggerEx;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileSpecSuperPowerRepository extends TileSpecSpecialModeRepository {
    private final StateFlow isAvailable;
    private final QSPipelineLoggerEx loggerEx;

    public TileSpecSuperPowerRepository(Resources resources, TileSpecSettingsRepository tileSpecSettingsRepository, SuperPowerSaveRepository superPowerSaveRepository, QSPipelineLoggerEx qSPipelineLoggerEx) {
        super(resources, tileSpecSettingsRepository, R.string.quick_settings_tiles_super_power_save_model);
        this.loggerEx = qSPipelineLoggerEx;
        this.isAvailable = superPowerSaveRepository.getSuperPowerSaveMode();
    }

    @Override // com.oplus.systemui.qs.pipeline.data.repository.TileSpecSpecialModeRepository, com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public StateFlow isAvailable() {
        return this.isAvailable;
    }

    @Override // com.oplus.systemui.qs.pipeline.data.repository.TileSpecSpecialModeRepository, com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object tilesSpecs(int i, Continuation continuation) {
        this.loggerEx.logUsingPowerSaveTiles(i, getSpecialModeTiles());
        return super.tilesSpecs(i, continuation);
    }
}
