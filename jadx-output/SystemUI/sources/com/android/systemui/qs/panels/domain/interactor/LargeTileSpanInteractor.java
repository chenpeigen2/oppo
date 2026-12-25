package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.LargeTileSpanRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LargeTileSpanInteractor {
    public final int defaultTileMaxWidth;
    private final Flow tileMaxWidth;
    private final Flow useExtraLargeTiles;

    public LargeTileSpanInteractor(LargeTileSpanRepository largeTileSpanRepository) {
        this.useExtraLargeTiles = largeTileSpanRepository.getUseExtraLargeTiles();
        this.tileMaxWidth = largeTileSpanRepository.getTileMaxWidth();
        this.defaultTileMaxWidth = largeTileSpanRepository.getDefaultTileMaxWidth();
    }

    public final int getDefaultTileMaxWidth() {
        return this.defaultTileMaxWidth;
    }

    public final Flow getTileMaxWidth() {
        return this.tileMaxWidth;
    }

    public final Flow getUseExtraLargeTiles() {
        return this.useExtraLargeTiles;
    }
}
