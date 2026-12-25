package com.oplus.systemui.plugins.qs.dagger;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileConfigRepoSwitcher;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeparateQSModule_Companion_ProvideSepQSTileHostFactory implements Factory {
    public Provider mainScopeProvider;
    public DoubleCheck repoSwitcherInteractorProvider;
    public Provider separateQsTileLoggerProvider;
    public Provider stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepQSHostAdapter get() {
        SepQSHostAdapter sepQSHostAdapterProvideSepQSTileHost = SeparateQSModule.Companion.provideSepQSTileHost((OplusSeparateQSPlugin.IStub) this.stubProvider.get(), (TileConfigRepoSwitcher) this.repoSwitcherInteractorProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (SeparateQsTileListLogBuffer) this.separateQsTileLoggerProvider.get());
        sepQSHostAdapterProvideSepQSTileHost.getClass();
        return sepQSHostAdapterProvideSepQSTileHost;
    }
}
