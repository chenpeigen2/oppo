package com.android.app.displaylib;

import android.content.ContentResolver;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayRepositoryImpl_Factory implements Factory {
    public InstanceFactory backgroundCoroutineDispatcherProvider;
    public InstanceFactory backgroundHandlerProvider;
    public InstanceFactory bgApplicationScopeProvider;
    public InstanceFactory contentResolverProvider;
    public InstanceFactory displayManagerProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DisplayRepositoryImpl get() {
        return new DisplayRepositoryImpl((DisplayManager) this.displayManagerProvider.get(), (ContentResolver) this.contentResolverProvider.get(), (Handler) this.backgroundHandlerProvider.get(), (CoroutineScope) this.bgApplicationScopeProvider.get(), (CoroutineDispatcher) this.backgroundCoroutineDispatcherProvider.get());
    }
}
