package com.android.systemui.growth.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.growth.domain.interactor.GrowthInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GrowthCoreStartable implements CoreStartable {
    private final CoroutineScope backgroundScope;
    private final GrowthInteractor growthInteractor;

    public GrowthCoreStartable(GrowthInteractor growthInteractor, CoroutineScope coroutineScope) {
        this.growthInteractor = growthInteractor;
        this.backgroundScope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
