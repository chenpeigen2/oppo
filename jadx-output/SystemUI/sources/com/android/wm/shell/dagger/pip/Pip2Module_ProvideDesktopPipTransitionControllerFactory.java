package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.desktopmode.DesktopPipTransitionController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvideDesktopPipTransitionControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerOptionalProvider;
    private final Provider desktopUserRepositoriesOptionalProvider;
    private final Provider displayControllerProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider shellTaskOrganizerProvider;

    private Pip2Module_ProvideDesktopPipTransitionControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.contextProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.desktopTasksControllerOptionalProvider = provider3;
        this.desktopUserRepositoriesOptionalProvider = provider4;
        this.pipDesktopStateProvider = provider5;
        this.desktopStateProvider = provider6;
        this.displayControllerProvider = provider7;
    }

    public static Pip2Module_ProvideDesktopPipTransitionControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new Pip2Module_ProvideDesktopPipTransitionControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static Optional<DesktopPipTransitionController> provideDesktopPipTransitionController(Context context, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopTasksController> optional, Optional<DesktopUserRepositories> optional2, PipDesktopState pipDesktopState, DesktopState desktopState, DisplayController displayController) {
        Optional<DesktopPipTransitionController> optionalProvideDesktopPipTransitionController = Pip2Module.provideDesktopPipTransitionController(context, shellTaskOrganizer, optional, optional2, pipDesktopState, desktopState, displayController);
        optionalProvideDesktopPipTransitionController.getClass();
        return optionalProvideDesktopPipTransitionController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopPipTransitionController> get() {
        return provideDesktopPipTransitionController((Context) this.contextProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Optional) this.desktopTasksControllerOptionalProvider.get(), (Optional) this.desktopUserRepositoriesOptionalProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
