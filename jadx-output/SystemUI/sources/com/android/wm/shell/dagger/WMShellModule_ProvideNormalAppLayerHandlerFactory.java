package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.NormalAppLayerController;
import com.android.wm.shell.desktopmode.NormalAppLayerHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideNormalAppLayerHandlerFactory implements Factory {
    private final Provider normalAppLayerControllerProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideNormalAppLayerHandlerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.normalAppLayerControllerProvider = provider3;
    }

    public static WMShellModule_ProvideNormalAppLayerHandlerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideNormalAppLayerHandlerFactory(provider, provider2, provider3);
    }

    public static Optional<NormalAppLayerHandler> provideNormalAppLayerHandler(ShellInit shellInit, Transitions transitions, Optional<NormalAppLayerController> optional) {
        Optional<NormalAppLayerHandler> optionalProvideNormalAppLayerHandler = WMShellModule.provideNormalAppLayerHandler(shellInit, transitions, optional);
        optionalProvideNormalAppLayerHandler.getClass();
        return optionalProvideNormalAppLayerHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<NormalAppLayerHandler> get() {
        return provideNormalAppLayerHandler((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (Optional) this.normalAppLayerControllerProvider.get());
    }
}
