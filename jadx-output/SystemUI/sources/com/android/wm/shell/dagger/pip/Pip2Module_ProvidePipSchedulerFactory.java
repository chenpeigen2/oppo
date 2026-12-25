package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.desktopmode.DesktopPipTransitionController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipSchedulerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopPipTransitionControllerProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipSurfaceTransactionHelperProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider splitScreenControllerOptionalProvider;

    private Pip2Module_ProvidePipSchedulerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.contextProvider = provider;
        this.pipSurfaceTransactionHelperProvider = provider2;
        this.pipBoundsStateProvider = provider3;
        this.mainExecutorProvider = provider4;
        this.pipTransitionStateProvider = provider5;
        this.splitScreenControllerOptionalProvider = provider6;
        this.desktopPipTransitionControllerProvider = provider7;
        this.pipDesktopStateProvider = provider8;
        this.displayControllerProvider = provider9;
        this.pipDisplayLayoutStateProvider = provider10;
    }

    public static Pip2Module_ProvidePipSchedulerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new Pip2Module_ProvidePipSchedulerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static PipScheduler providePipScheduler(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsState pipBoundsState, ShellExecutor shellExecutor, PipTransitionState pipTransitionState, Optional<SplitScreenController> optional, Optional<DesktopPipTransitionController> optional2, PipDesktopState pipDesktopState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState) {
        PipScheduler pipSchedulerProvidePipScheduler = Pip2Module.providePipScheduler(context, pipSurfaceTransactionHelper, pipBoundsState, shellExecutor, pipTransitionState, optional, optional2, pipDesktopState, displayController, pipDisplayLayoutState);
        pipSchedulerProvidePipScheduler.getClass();
        return pipSchedulerProvidePipScheduler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipScheduler get() {
        return providePipScheduler((Context) this.contextProvider.get(), (PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (Optional) this.splitScreenControllerOptionalProvider.get(), (Optional) this.desktopPipTransitionControllerProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get(), (DisplayController) this.displayControllerProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
