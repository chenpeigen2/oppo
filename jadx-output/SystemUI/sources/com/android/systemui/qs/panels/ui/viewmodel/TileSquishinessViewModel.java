package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.qs.panels.domain.interactor.TileSquishinessInteractor;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileSquishinessViewModel {
    private final StateFlow squishiness;

    public TileSquishinessViewModel(TileSquishinessInteractor tileSquishinessInteractor) {
        this.squishiness = tileSquishinessInteractor.getSquishiness();
    }

    public final StateFlow getSquishiness() {
        return this.squishiness;
    }
}
