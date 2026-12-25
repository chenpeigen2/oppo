package com.android.app.displaylib;

import android.view.IWindowManager;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplaysWithDecorationsRepositoryImpl_Factory implements Factory {
    public InstanceFactory bgApplicationScopeProvider;
    public Provider displayRepositoryProvider;
    public InstanceFactory windowManagerProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DisplaysWithDecorationsRepositoryImpl get() {
        return new DisplaysWithDecorationsRepositoryImpl((IWindowManager) this.windowManagerProvider.get(), (CoroutineScope) this.bgApplicationScopeProvider.get(), (DisplayRepository) this.displayRepositoryProvider.get());
    }
}
