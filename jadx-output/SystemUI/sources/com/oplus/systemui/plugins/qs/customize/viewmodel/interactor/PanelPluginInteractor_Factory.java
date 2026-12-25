package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PanelPluginInteractor_Factory implements Factory {
    public Provider contextInstanceProvider;
    public Provider proxyProvider;
    public Provider staticTileConfigRepoProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PanelPluginInteractor get() {
        return new PanelPluginInteractor((ContextInstance) this.contextInstanceProvider.get(), (OplusSeparateQSPlugin.IStub) this.proxyProvider.get(), (SepStaticTileConfigRepository) this.staticTileConfigRepoProvider.get());
    }
}
