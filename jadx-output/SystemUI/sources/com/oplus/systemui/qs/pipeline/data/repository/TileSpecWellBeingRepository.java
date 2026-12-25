package com.oplus.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository;
import com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository;
import com.android.systemui.qs.pipeline.shared.QSPipelineLoggerEx;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileSpecWellBeingRepository extends TileSpecSpecialModeRepository {
    private final StateFlow isAvailable;
    private final QSPipelineLoggerEx loggerEx;

    public TileSpecWellBeingRepository(Resources resources, TileSpecSettingsRepository tileSpecSettingsRepository, WellBeingAssistantRepository wellBeingAssistantRepository, QSPipelineLoggerEx qSPipelineLoggerEx) {
        super(resources, tileSpecSettingsRepository, R.string.quick_settings_tiles_well_being_assistant_model);
        this.loggerEx = qSPipelineLoggerEx;
        this.isAvailable = wellBeingAssistantRepository.getWellBeingAssistantMode();
    }

    @Override // com.oplus.systemui.qs.pipeline.data.repository.TileSpecSpecialModeRepository, com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public StateFlow isAvailable() {
        return this.isAvailable;
    }

    @Override // com.oplus.systemui.qs.pipeline.data.repository.TileSpecSpecialModeRepository, com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object tilesSpecs(int i, Continuation continuation) {
        this.loggerEx.logWellBeingAssistantTiles(i, getSpecialModeTiles());
        return super.tilesSpecs(i, continuation);
    }
}
