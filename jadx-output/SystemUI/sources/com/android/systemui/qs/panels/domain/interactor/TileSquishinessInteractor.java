package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.TileSquishinessRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileSquishinessInteractor {
    private final TileSquishinessRepository repository;
    private final StateFlow squishiness;

    public TileSquishinessInteractor(TileSquishinessRepository tileSquishinessRepository) {
        this.repository = tileSquishinessRepository;
        this.squishiness = tileSquishinessRepository.getSquishiness();
    }

    public final StateFlow getSquishiness() {
        return this.squishiness;
    }

    public final void setSquishinessValue(float f) {
        this.repository.setSquishinessValue(f);
    }
}
