package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileBackupInteractor_Factory implements Factory {
    public DoubleCheck bgScopeProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileBackupInteractor get() {
        return new TileBackupInteractor((CoroutineScope) this.bgScopeProvider.get());
    }
}
