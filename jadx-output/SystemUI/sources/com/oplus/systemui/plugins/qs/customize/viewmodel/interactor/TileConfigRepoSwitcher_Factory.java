package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import android.os.Handler;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository;
import com.oplus.systemui.plugins.qs.dagger.GlobalConcurrencyModule_ProvideMainHandlerFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileConfigRepoSwitcher_Factory implements Factory {
    public Provider bgDispatcherProvider;
    public GlobalConcurrencyModule_ProvideMainHandlerFactory mainHandlerProvider;
    public Provider mainScopeProvider;
    public DoubleCheck tileConfigRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileConfigRepoSwitcher get() {
        return new TileConfigRepoSwitcher((SepTileConfigRepository) this.tileConfigRepositoryProvider.get(), (Handler) this.mainHandlerProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
