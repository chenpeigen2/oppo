package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.qs.pipeline.data.repository.MinimumTilesRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MinimumTilesInteractor {
    private final MinimumTilesRepository minimumTilesRepository;

    public MinimumTilesInteractor(MinimumTilesRepository minimumTilesRepository) {
        this.minimumTilesRepository = minimumTilesRepository;
    }

    public final int getMinNumberOfTiles() {
        return this.minimumTilesRepository.getMinNumberOfTiles();
    }
}
