package com.oplus.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.DefaultTilesRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplus.systemui.qs.tiles.RingerModeTile;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RingerModeAutoAddable extends PromoteTileAutoAddable {
    public final boolean isDefaultTile;

    public RingerModeAutoAddable(DefaultTilesRepository defaultTilesRepository) {
        super(TileSpec.Companion.create(RingerModeTile.TILE_SPEC));
        this.isDefaultTile = defaultTilesRepository.getDefaultTiles(false).contains(getSpec());
    }

    @Override // com.oplus.systemui.qs.pipeline.domain.autoaddable.PromoteTileAutoAddable, com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public String getDescription() {
        return "RingerModeAutoAddable (" + getAutoAddTracking() + ")";
    }

    @Override // com.oplus.systemui.qs.pipeline.domain.autoaddable.PromoteTileAutoAddable
    public final boolean isPromoteTile() {
        if (!this.isDefaultTile) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isOplusAlertSlider()) {
            return false;
        }
        VolumeFeatureOption.INSTANCE.getClass();
        return !VolumeFeatureOption.isSupportsStealthMode();
    }

    @Override // com.oplus.systemui.qs.pipeline.domain.autoaddable.PromoteTileAutoAddable, com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    public /* bridge */ /* synthetic */ Object preProcessRestore(RestoreData restoreData, Continuation continuation) {
        return super.preProcessRestore(restoreData, continuation);
    }
}
