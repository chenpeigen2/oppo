package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipInteractionHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;

    private Pip2Module_ProvidePipInteractionHandlerFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.mainHandlerProvider = provider2;
    }

    public static Pip2Module_ProvidePipInteractionHandlerFactory create(Provider provider, Provider provider2) {
        return new Pip2Module_ProvidePipInteractionHandlerFactory(provider, provider2);
    }

    public static PipInteractionHandler providePipInteractionHandler(Context context, Handler handler) {
        PipInteractionHandler pipInteractionHandlerProvidePipInteractionHandler = Pip2Module.providePipInteractionHandler(context, handler);
        pipInteractionHandlerProvidePipInteractionHandler.getClass();
        return pipInteractionHandlerProvidePipInteractionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipInteractionHandler get() {
        return providePipInteractionHandler((Context) this.contextProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
