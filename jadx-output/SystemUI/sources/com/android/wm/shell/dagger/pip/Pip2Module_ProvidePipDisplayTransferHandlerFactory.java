package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipDisplayTransferHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider pipBoundsAlgorithmProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;

    private Pip2Module_ProvidePipDisplayTransferHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.contextProvider = provider;
        this.pipTransitionStateProvider = provider2;
        this.pipSchedulerProvider = provider3;
        this.rootTaskDisplayAreaOrganizerProvider = provider4;
        this.pipBoundsStateProvider = provider5;
        this.displayControllerProvider = provider6;
        this.pipDisplayLayoutStateProvider = provider7;
        this.pipBoundsAlgorithmProvider = provider8;
        this.pipSurfaceTransactionHelperProvider = provider9;
        this.pipDesktopStateProvider = provider10;
    }

    public static Pip2Module_ProvidePipDisplayTransferHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new Pip2Module_ProvidePipDisplayTransferHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static PipDisplayTransferHandler providePipDisplayTransferHandler(Context context, PipTransitionState pipTransitionState, PipScheduler pipScheduler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipBoundsState pipBoundsState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState) {
        PipDisplayTransferHandler pipDisplayTransferHandlerProvidePipDisplayTransferHandler = Pip2Module.providePipDisplayTransferHandler(context, pipTransitionState, pipScheduler, rootTaskDisplayAreaOrganizer, pipBoundsState, displayController, pipDisplayLayoutState, pipBoundsAlgorithm, pipSurfaceTransactionHelper, pipDesktopState);
        pipDisplayTransferHandlerProvidePipDisplayTransferHandler.getClass();
        return pipDisplayTransferHandlerProvidePipDisplayTransferHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipDisplayTransferHandler get() {
        return providePipDisplayTransferHandler((Context) this.contextProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipScheduler) this.pipSchedulerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (DisplayController) this.displayControllerProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipBoundsAlgorithm) this.pipBoundsAlgorithmProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get());
    }
}
