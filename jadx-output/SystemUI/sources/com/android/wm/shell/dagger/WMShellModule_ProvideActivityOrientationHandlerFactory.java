package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideActivityOrientationHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider taskStackListenerProvider;
    private final Provider toggleResizeDesktopTaskTransitionHandlerProvider;

    private WMShellModule_ProvideActivityOrientationHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.taskStackListenerProvider = provider4;
        this.toggleResizeDesktopTaskTransitionHandlerProvider = provider5;
        this.desktopUserRepositoriesProvider = provider6;
        this.displayControllerProvider = provider7;
        this.desktopStateProvider = provider8;
    }

    public static WMShellModule_ProvideActivityOrientationHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideActivityOrientationHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static Optional<DesktopActivityOrientationChangeHandler> provideActivityOrientationHandler(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, TaskStackListenerImpl taskStackListenerImpl, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, DesktopState desktopState) {
        Optional<DesktopActivityOrientationChangeHandler> optionalProvideActivityOrientationHandler = WMShellModule.provideActivityOrientationHandler(context, shellInit, shellTaskOrganizer, taskStackListenerImpl, toggleResizeDesktopTaskTransitionHandler, desktopUserRepositories, displayController, desktopState);
        optionalProvideActivityOrientationHandler.getClass();
        return optionalProvideActivityOrientationHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopActivityOrientationChangeHandler> get() {
        return provideActivityOrientationHandler((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (ToggleResizeDesktopTaskTransitionHandler) this.toggleResizeDesktopTaskTransitionHandlerProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
