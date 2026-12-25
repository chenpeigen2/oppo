package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.freeform.TaskChangeListener;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopTaskChangeListenerFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider shellControllerProvider;

    private WMShellModule_ProvideDesktopTaskChangeListenerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.desktopUserRepositoriesProvider = provider;
        this.desktopStateProvider = provider2;
        this.shellControllerProvider = provider3;
        this.pinnedLayerControllerProvider = provider4;
        this.desksOrganizerProvider = provider5;
    }

    public static WMShellModule_ProvideDesktopTaskChangeListenerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideDesktopTaskChangeListenerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static Optional<TaskChangeListener> provideDesktopTaskChangeListener(DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, ShellController shellController, Optional<PinnedLayerController> optional, DesksOrganizer desksOrganizer) {
        Optional<TaskChangeListener> optionalProvideDesktopTaskChangeListener = WMShellModule.provideDesktopTaskChangeListener(desktopUserRepositories, desktopState, shellController, optional, desksOrganizer);
        optionalProvideDesktopTaskChangeListener.getClass();
        return optionalProvideDesktopTaskChangeListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<TaskChangeListener> get() {
        return provideDesktopTaskChangeListener((DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesktopState) this.desktopStateProvider.get(), (ShellController) this.shellControllerProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get());
    }
}
