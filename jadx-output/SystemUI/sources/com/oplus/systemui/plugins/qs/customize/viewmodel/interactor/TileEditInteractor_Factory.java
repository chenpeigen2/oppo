package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileEditInteractor_Factory implements Factory {
    public Provider mainScopeProvider;
    public Provider repoSwitcherInteractorProvider;
    public Provider separateQsTileLoggerProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileEditInteractor get() {
        return new TileEditInteractor((TileConfigRepoSwitcher) this.repoSwitcherInteractorProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (SeparateQsTileListLogBuffer) this.separateQsTileLoggerProvider.get());
    }
}
