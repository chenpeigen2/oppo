package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideUnfoldBackgroundControllerFactory implements Factory {
    private final Provider contextProvider;

    private WMShellModule_ProvideUnfoldBackgroundControllerFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellModule_ProvideUnfoldBackgroundControllerFactory create(Provider provider) {
        return new WMShellModule_ProvideUnfoldBackgroundControllerFactory(provider);
    }

    public static UnfoldBackgroundController provideUnfoldBackgroundController(Context context) {
        UnfoldBackgroundController unfoldBackgroundControllerProvideUnfoldBackgroundController = WMShellModule.provideUnfoldBackgroundController(context);
        unfoldBackgroundControllerProvideUnfoldBackgroundController.getClass();
        return unfoldBackgroundControllerProvideUnfoldBackgroundController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public UnfoldBackgroundController get() {
        return provideUnfoldBackgroundController((Context) this.contextProvider.get());
    }
}
