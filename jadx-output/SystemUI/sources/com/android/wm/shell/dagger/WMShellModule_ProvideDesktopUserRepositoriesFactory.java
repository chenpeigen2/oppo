package com.android.wm.shell.dagger;

import android.os.UserManager;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopUserRepositoriesFactory implements Factory {
    private final Provider bgScopeProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopPersistentRepositoryProvider;
    private final Provider desktopRepositoryInitializerProvider;
    private final Provider desktopStateProvider;
    private final Provider mainScopeProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider userManagerProvider;

    private WMShellModule_ProvideDesktopUserRepositoriesFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.shellInitProvider = provider;
        this.shellControllerProvider = provider2;
        this.desktopPersistentRepositoryProvider = provider3;
        this.desktopRepositoryInitializerProvider = provider4;
        this.mainScopeProvider = provider5;
        this.bgScopeProvider = provider6;
        this.userManagerProvider = provider7;
        this.desktopStateProvider = provider8;
        this.desktopConfigProvider = provider9;
    }

    public static WMShellModule_ProvideDesktopUserRepositoriesFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellModule_ProvideDesktopUserRepositoriesFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static DesktopUserRepositories provideDesktopUserRepositories(ShellInit shellInit, ShellController shellController, DesktopPersistentRepository desktopPersistentRepository, DesktopRepositoryInitializer desktopRepositoryInitializer, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, UserManager userManager, DesktopState desktopState, DesktopConfig desktopConfig) {
        DesktopUserRepositories desktopUserRepositoriesProvideDesktopUserRepositories = WMShellModule.provideDesktopUserRepositories(shellInit, shellController, desktopPersistentRepository, desktopRepositoryInitializer, coroutineScope, coroutineScope2, userManager, desktopState, desktopConfig);
        desktopUserRepositoriesProvideDesktopUserRepositories.getClass();
        return desktopUserRepositoriesProvideDesktopUserRepositories;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopUserRepositories get() {
        return provideDesktopUserRepositories((ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (DesktopPersistentRepository) this.desktopPersistentRepositoryProvider.get(), (DesktopRepositoryInitializer) this.desktopRepositoryInitializerProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineScope) this.bgScopeProvider.get(), (UserManager) this.userManagerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesktopConfig) this.desktopConfigProvider.get());
    }
}
