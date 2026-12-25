package com.oplus.systemui.plugins.qs.dagger;

import com.oplus.systemui.plugins.qs.CellAreaProvider;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSViewModule_Companion_ProvideCellAreaProviderFactory implements Factory {
    public InstanceFactory viewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CellAreaProvider get() {
        CellAreaProvider cellAreaProviderProvideCellAreaProvider = SeparateQSViewModule.Companion.provideCellAreaProvider((OplusQSRootView) this.viewProvider.get());
        cellAreaProviderProvideCellAreaProvider.getClass();
        return cellAreaProviderProvideCellAreaProvider;
    }
}
