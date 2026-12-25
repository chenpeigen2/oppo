package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopTasksLimiterFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopMixedTransitionHandlerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider snapControllerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopTasksLimiterFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.transitionsProvider = provider;
        this.desktopUserRepositoriesProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.desksOrganizerProvider = provider4;
        this.desktopConfigProvider = provider5;
        this.desktopStateProvider = provider6;
        this.snapControllerProvider = provider7;
        this.desktopMixedTransitionHandlerProvider = provider8;
    }

    public static WMShellModule_ProvideDesktopTasksLimiterFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideDesktopTasksLimiterFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static Optional<DesktopTasksLimiter> provideDesktopTasksLimiter(Transitions transitions, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, DesksOrganizer desksOrganizer, DesktopConfig desktopConfig, DesktopState desktopState, SnapController snapController, Optional<DesktopMixedTransitionHandler> optional) {
        Optional<DesktopTasksLimiter> optionalProvideDesktopTasksLimiter = WMShellModule.provideDesktopTasksLimiter(transitions, desktopUserRepositories, shellTaskOrganizer, desksOrganizer, desktopConfig, desktopState, snapController, optional);
        optionalProvideDesktopTasksLimiter.getClass();
        return optionalProvideDesktopTasksLimiter;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopTasksLimiter> get() {
        return provideDesktopTasksLimiter((Transitions) this.transitionsProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (DesktopState) this.desktopStateProvider.get(), (SnapController) this.snapControllerProvider.get(), (Optional) this.desktopMixedTransitionHandlerProvider.get());
    }
}
