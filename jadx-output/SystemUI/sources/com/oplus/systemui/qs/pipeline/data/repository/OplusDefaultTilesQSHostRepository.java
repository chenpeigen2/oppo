package com.oplus.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.repository.DefaultTilesRepository;
import com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusDefaultTilesQSHostRepository implements DefaultTilesRepository {
    private final String defaultSpecString;
    private final List<TileSpec> defaultTiles;
    private final Resources resources;

    public OplusDefaultTilesQSHostRepository(Resources resources) throws Resources.NotFoundException {
        int i;
        this.resources = resources;
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isApplyLightOSQsTile) {
            i = R.string.quick_settings_tiles_light_os_default;
        } else {
            FeatureOption.INSTANCE.getClass();
            i = FeatureOption.isTablet5G() ? R.string.quick_settings_tiles_default_tablet : FeatureOption.isTabletWifi() ? R.string.quick_settings_tiles_default_tablet_wifi : R.string.quick_settings_tiles_default;
        }
        String string = resources.getString(i);
        this.defaultSpecString = string;
        this.defaultTiles = TilesSettingConverter.INSTANCE.toTilesList(string);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.DefaultTilesRepository
    public List<TileSpec> getDefaultTiles(boolean z) {
        return this.defaultTiles;
    }
}
