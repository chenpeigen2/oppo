package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.NormalAppLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideNormalAppLayerControllerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopUserRepositoriesOptionalProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideNormalAppLayerControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.desktopTasksControllerProvider = provider3;
        this.desktopUserRepositoriesOptionalProvider = provider4;
        this.pinnedLayerControllerProvider = provider5;
        this.desktopStateProvider = provider6;
    }

    public static WMShellModule_ProvideNormalAppLayerControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellModule_ProvideNormalAppLayerControllerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static Optional<NormalAppLayerController> provideNormalAppLayerController(ShellInit shellInit, Transitions transitions, Optional<DesktopTasksController> optional, Optional<DesktopUserRepositories> optional2, Optional<PinnedLayerController> optional3, DesktopState desktopState) {
        Optional<NormalAppLayerController> optionalProvideNormalAppLayerController = WMShellModule.provideNormalAppLayerController(shellInit, transitions, optional, optional2, optional3, desktopState);
        optionalProvideNormalAppLayerController.getClass();
        return optionalProvideNormalAppLayerController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<NormalAppLayerController> get() {
        return provideNormalAppLayerController((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (Optional) this.desktopUserRepositoriesOptionalProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
