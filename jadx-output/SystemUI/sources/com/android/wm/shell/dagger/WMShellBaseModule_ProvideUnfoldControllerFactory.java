package com.android.wm.shell.dagger;

import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideUnfoldControllerFactory implements Factory {
    private final Provider fullscreenUnfoldControllerProvider;
    private final Provider progressProvider;

    private WMShellBaseModule_ProvideUnfoldControllerFactory(Provider provider, Provider provider2) {
        this.fullscreenUnfoldControllerProvider = provider;
        this.progressProvider = provider2;
    }

    public static WMShellBaseModule_ProvideUnfoldControllerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideUnfoldControllerFactory(provider, provider2);
    }

    public static Optional<UnfoldAnimationController> provideUnfoldController(Lazy lazy, Optional<ShellUnfoldProgressProvider> optional) {
        Optional<UnfoldAnimationController> optionalProvideUnfoldController = WMShellBaseModule.provideUnfoldController(lazy, optional);
        optionalProvideUnfoldController.getClass();
        return optionalProvideUnfoldController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<UnfoldAnimationController> get() {
        return provideUnfoldController(DoubleCheck.lazy(this.fullscreenUnfoldControllerProvider), (Optional) this.progressProvider.get());
    }
}
