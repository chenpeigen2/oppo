package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipDesktopStateFactory implements Factory {
    private final Provider desktopUserRepositoriesOptionalProvider;
    private final Provider dragToDesktopTransitionHandlerOptionalProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider recentsTransitionHandlerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;

    private Pip2Module_ProvidePipDesktopStateFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.pipDisplayLayoutStateProvider = provider;
        this.recentsTransitionHandlerProvider = provider2;
        this.desktopUserRepositoriesOptionalProvider = provider3;
        this.dragToDesktopTransitionHandlerOptionalProvider = provider4;
        this.rootTaskDisplayAreaOrganizerProvider = provider5;
    }

    public static Pip2Module_ProvidePipDesktopStateFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new Pip2Module_ProvidePipDesktopStateFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static PipDesktopState providePipDesktopState(PipDisplayLayoutState pipDisplayLayoutState, RecentsTransitionHandler recentsTransitionHandler, Optional<DesktopUserRepositories> optional, Optional<DragToDesktopTransitionHandler> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        PipDesktopState pipDesktopStateProvidePipDesktopState = Pip2Module.providePipDesktopState(pipDisplayLayoutState, recentsTransitionHandler, optional, optional2, rootTaskDisplayAreaOrganizer);
        pipDesktopStateProvidePipDesktopState.getClass();
        return pipDesktopStateProvidePipDesktopState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipDesktopState get() {
        return providePipDesktopState((PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (RecentsTransitionHandler) this.recentsTransitionHandlerProvider.get(), (Optional) this.desktopUserRepositoriesOptionalProvider.get(), (Optional) this.dragToDesktopTransitionHandlerOptionalProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get());
    }
}
