package com.oplus.systemui.plugins.qs.dagger;

import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.qs.dagger.GlobalConcurrencyModule_ProvideMainLooperFactory;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalConcurrencyModule_ProvideMainHandlerFactory implements Factory {
    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Handler get() {
        Handler handlerProvideMainHandler = GlobalConcurrencyModule.INSTANCE.provideMainHandler((Looper) GlobalConcurrencyModule_ProvideMainLooperFactory.InstanceHolder.INSTANCE.get());
        handlerProvideMainHandler.getClass();
        return handlerProvideMainHandler;
    }
}
