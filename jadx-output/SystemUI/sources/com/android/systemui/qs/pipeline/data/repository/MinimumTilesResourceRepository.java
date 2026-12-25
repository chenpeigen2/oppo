package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MinimumTilesResourceRepository implements MinimumTilesRepository {
    public final int minNumberOfTiles;

    public MinimumTilesResourceRepository(Resources resources) {
        this.minNumberOfTiles = resources.getInteger(R.integer.quick_settings_min_num_tiles);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.MinimumTilesRepository
    public int getMinNumberOfTiles() {
        return this.minNumberOfTiles;
    }
}
