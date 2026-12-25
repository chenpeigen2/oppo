package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.pip.PipMediaController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePipMediaControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;

    private WMShellBaseModule_ProvidePipMediaControllerFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.mainHandlerProvider = provider2;
    }

    public static WMShellBaseModule_ProvidePipMediaControllerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidePipMediaControllerFactory(provider, provider2);
    }

    public static PipMediaController providePipMediaController(Context context, Handler handler) {
        PipMediaController pipMediaControllerProvidePipMediaController = WMShellBaseModule.providePipMediaController(context, handler);
        pipMediaControllerProvidePipMediaController.getClass();
        return pipMediaControllerProvidePipMediaController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipMediaController get() {
        return providePipMediaController((Context) this.contextProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
