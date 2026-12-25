package com.android.wm.shell.dagger;

import android.content.pm.PackageManager;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvidePackageUpdateControllerFactory implements Factory {
    private final Provider desktopModeWindowDecorViewModelProvider;
    private final Provider mainImmediateScopeProvider;
    private final Provider packageManagerProvider;
    private final Provider packageUpdateTransitionHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider taskResourceLoaderProvider;
    private final Provider transitionsProvider;
    private final Provider userProfileContextsProvider;

    private WMShellModule_ProvidePackageUpdateControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.transitionsProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.shellInitProvider = provider3;
        this.userProfileContextsProvider = provider4;
        this.taskResourceLoaderProvider = provider5;
        this.desktopModeWindowDecorViewModelProvider = provider6;
        this.packageUpdateTransitionHandlerProvider = provider7;
        this.packageManagerProvider = provider8;
        this.mainImmediateScopeProvider = provider9;
    }

    public static WMShellModule_ProvidePackageUpdateControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellModule_ProvidePackageUpdateControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static PackageUpdateController providePackageUpdateController(Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ShellInit shellInit, UserProfileContexts userProfileContexts, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Optional<DesktopModeWindowDecorViewModel> optional, PackageUpdateTransitionHandler packageUpdateTransitionHandler, PackageManager packageManager, CoroutineScope coroutineScope) {
        PackageUpdateController packageUpdateControllerProvidePackageUpdateController = WMShellModule.providePackageUpdateController(transitions, shellTaskOrganizer, shellInit, userProfileContexts, windowDecorTaskResourceLoader, optional, packageUpdateTransitionHandler, packageManager, coroutineScope);
        packageUpdateControllerProvidePackageUpdateController.getClass();
        return packageUpdateControllerProvidePackageUpdateController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PackageUpdateController get() {
        return providePackageUpdateController((Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellInit) this.shellInitProvider.get(), (UserProfileContexts) this.userProfileContextsProvider.get(), (WindowDecorTaskResourceLoader) this.taskResourceLoaderProvider.get(), (Optional) this.desktopModeWindowDecorViewModelProvider.get(), (PackageUpdateTransitionHandler) this.packageUpdateTransitionHandlerProvider.get(), (PackageManager) this.packageManagerProvider.get(), (CoroutineScope) this.mainImmediateScopeProvider.get());
    }
}
