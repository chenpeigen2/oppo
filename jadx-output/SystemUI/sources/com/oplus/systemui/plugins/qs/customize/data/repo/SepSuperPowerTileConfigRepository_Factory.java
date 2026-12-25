package com.oplus.systemui.plugins.qs.customize.data.repo;

import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepSuperPowerTileConfigRepository_Factory implements Factory {
    public DoubleCheck mainScopeProvider;
    public Provider sepDefaultTileSpecRepoProvider;
    public Provider staticTileConfigRepoProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepSuperPowerTileConfigRepository get() {
        return new SepSuperPowerTileConfigRepository((SepDefaultTileSpecRepository) this.sepDefaultTileSpecRepoProvider.get(), (SepStaticTileConfigRepository) this.staticTileConfigRepoProvider.get(), (CoroutineScope) this.mainScopeProvider.get());
    }
}
