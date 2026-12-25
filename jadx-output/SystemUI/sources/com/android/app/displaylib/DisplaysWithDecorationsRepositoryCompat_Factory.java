package com.android.app.displaylib;

import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplaysWithDecorationsRepositoryCompat_Factory implements Factory {
    public InstanceFactory bgApplicationScopeProvider;
    public DoubleCheck displayRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DisplaysWithDecorationsRepositoryCompat get() {
        return new DisplaysWithDecorationsRepositoryCompat((CoroutineScope) this.bgApplicationScopeProvider.get(), (DisplaysWithDecorationsRepository) this.displayRepositoryProvider.get());
    }
}
