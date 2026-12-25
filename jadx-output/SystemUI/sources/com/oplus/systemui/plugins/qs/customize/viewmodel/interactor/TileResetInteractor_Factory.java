package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import com.oplus.systemui.plugins.qs.ContextInstance;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileResetInteractor_Factory implements Factory {
    public Provider contextProvider;
    public Provider mainScopeProvider;
    public Provider tileConfigRepoSwitcherProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileResetInteractor get() {
        return new TileResetInteractor((ContextInstance) this.contextProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), this.tileConfigRepoSwitcherProvider);
    }
}
