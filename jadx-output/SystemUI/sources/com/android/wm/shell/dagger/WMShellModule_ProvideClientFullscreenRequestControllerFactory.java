package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideClientFullscreenRequestControllerFactory implements Factory {
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideClientFullscreenRequestControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
    }

    public static WMShellModule_ProvideClientFullscreenRequestControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideClientFullscreenRequestControllerFactory(provider, provider2, provider3);
    }

    public static Optional<ClientFullscreenRequestController> provideClientFullscreenRequestController(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
        Optional<ClientFullscreenRequestController> optionalProvideClientFullscreenRequestController = WMShellModule.provideClientFullscreenRequestController(shellInit, transitions, shellTaskOrganizer);
        optionalProvideClientFullscreenRequestController.getClass();
        return optionalProvideClientFullscreenRequestController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<ClientFullscreenRequestController> get() {
        return provideClientFullscreenRequestController((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get());
    }
}
