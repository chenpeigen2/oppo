package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipController;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip.tv.TvPipNotificationController;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvidePip1Factory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider pipAppOpsListenerProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipMediaControllerProvider;
    private final Provider pipParamsChangedForwarderProvider;
    private final Provider pipTaskOrganizerProvider;
    private final Provider pipTransitionControllerProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider taskStackListenerProvider;
    private final Provider tvPipBoundsAlgorithmProvider;
    private final Provider tvPipBoundsControllerProvider;
    private final Provider tvPipBoundsStateProvider;
    private final Provider tvPipMenuControllerProvider;
    private final Provider tvPipNotificationControllerProvider;
    private final Provider windowManagerShellWrapperProvider;

    private TvPip1Module_ProvidePip1Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.tvPipBoundsStateProvider = provider4;
        this.pipDisplayLayoutStateProvider = provider5;
        this.tvPipBoundsAlgorithmProvider = provider6;
        this.tvPipBoundsControllerProvider = provider7;
        this.pipTransitionStateProvider = provider8;
        this.pipAppOpsListenerProvider = provider9;
        this.pipTaskOrganizerProvider = provider10;
        this.tvPipMenuControllerProvider = provider11;
        this.pipMediaControllerProvider = provider12;
        this.pipTransitionControllerProvider = provider13;
        this.tvPipNotificationControllerProvider = provider14;
        this.taskStackListenerProvider = provider15;
        this.pipParamsChangedForwarderProvider = provider16;
        this.displayControllerProvider = provider17;
        this.windowManagerShellWrapperProvider = provider18;
        this.mainHandlerProvider = provider19;
        this.mainExecutorProvider = provider20;
    }

    public static TvPip1Module_ProvidePip1Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        return new TvPip1Module_ProvidePip1Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20);
    }

    public static Optional<TvPipController.TvPipImpl> providePip1(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, PipTaskOrganizer pipTaskOrganizer, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, PipTransitionController pipTransitionController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, Handler handler, ShellExecutor shellExecutor) {
        Optional<TvPipController.TvPipImpl> optionalProvidePip1 = TvPip1Module.providePip1(context, shellInit, shellController, tvPipBoundsState, pipDisplayLayoutState, tvPipBoundsAlgorithm, tvPipBoundsController, pipTransitionState, pipAppOpsListener, pipTaskOrganizer, tvPipMenuController, pipMediaController, pipTransitionController, tvPipNotificationController, taskStackListenerImpl, pipParamsChangedForwarder, displayController, windowManagerShellWrapper, handler, shellExecutor);
        optionalProvidePip1.getClass();
        return optionalProvidePip1;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<TvPipController.TvPipImpl> get() {
        return providePip1((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (TvPipBoundsAlgorithm) this.tvPipBoundsAlgorithmProvider.get(), (TvPipBoundsController) this.tvPipBoundsControllerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipAppOpsListener) this.pipAppOpsListenerProvider.get(), (PipTaskOrganizer) this.pipTaskOrganizerProvider.get(), (TvPipMenuController) this.tvPipMenuControllerProvider.get(), (PipMediaController) this.pipMediaControllerProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (TvPipNotificationController) this.tvPipNotificationControllerProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get(), (DisplayController) this.displayControllerProvider.get(), (WindowManagerShellWrapper) this.windowManagerShellWrapperProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
