package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.splitscreen.SplitScreenController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidesSplitScreenControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider splitscreenControllerProvider;

    private WMShellBaseModule_ProvidesSplitScreenControllerFactory(Provider provider, Provider provider2) {
        this.splitscreenControllerProvider = provider;
        this.contextProvider = provider2;
    }

    public static WMShellBaseModule_ProvidesSplitScreenControllerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidesSplitScreenControllerFactory(provider, provider2);
    }

    public static Optional<SplitScreenController> providesSplitScreenController(Optional<SplitScreenController> optional, Context context) {
        Optional<SplitScreenController> optionalProvidesSplitScreenController = WMShellBaseModule.providesSplitScreenController(optional, context);
        optionalProvidesSplitScreenController.getClass();
        return optionalProvidesSplitScreenController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<SplitScreenController> get() {
        return providesSplitScreenController((Optional) this.splitscreenControllerProvider.get(), (Context) this.contextProvider.get());
    }
}
