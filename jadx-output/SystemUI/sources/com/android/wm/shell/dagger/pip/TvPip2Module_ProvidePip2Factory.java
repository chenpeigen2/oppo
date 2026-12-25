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
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip.tv.TvPipNotificationController;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.tv.TvPipController;
import com.android.wm.shell.pip2.tv.TvPipScheduler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip2Module_ProvidePip2Factory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider pipAppOpsListenerProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipMediaControllerProvider;
    private final Provider pipNotificationControllerProvider;
    private final Provider pipParamsChangedForwarderProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider taskStackListenerProvider;
    private final Provider tvPipBoundsAlgorithmProvider;
    private final Provider tvPipBoundsControllerProvider;
    private final Provider tvPipBoundsStateProvider;
    private final Provider tvPipMenuControllerProvider;
    private final Provider tvPipSchedulerProvider;
    private final Provider wmShellProvider;

    private TvPip2Module_ProvidePip2Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.tvPipBoundsStateProvider = provider4;
        this.pipDisplayLayoutStateProvider = provider5;
        this.tvPipBoundsAlgorithmProvider = provider6;
        this.tvPipBoundsControllerProvider = provider7;
        this.pipTransitionStateProvider = provider8;
        this.pipAppOpsListenerProvider = provider9;
        this.tvPipSchedulerProvider = provider10;
        this.tvPipMenuControllerProvider = provider11;
        this.pipMediaControllerProvider = provider12;
        this.pipNotificationControllerProvider = provider13;
        this.taskStackListenerProvider = provider14;
        this.pipParamsChangedForwarderProvider = provider15;
        this.displayControllerProvider = provider16;
        this.wmShellProvider = provider17;
        this.mainHandlerProvider = provider18;
        this.mainExecutorProvider = provider19;
    }

    public static TvPip2Module_ProvidePip2Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19) {
        return new TvPip2Module_ProvidePip2Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19);
    }

    public static Optional<TvPipController.TvPipImpl> providePip2(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, TvPipScheduler tvPipScheduler, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, Handler handler, ShellExecutor shellExecutor) {
        Optional<TvPipController.TvPipImpl> optionalProvidePip2 = TvPip2Module.providePip2(context, shellInit, shellController, tvPipBoundsState, pipDisplayLayoutState, tvPipBoundsAlgorithm, tvPipBoundsController, pipTransitionState, pipAppOpsListener, tvPipScheduler, tvPipMenuController, pipMediaController, tvPipNotificationController, taskStackListenerImpl, pipParamsChangedForwarder, displayController, windowManagerShellWrapper, handler, shellExecutor);
        optionalProvidePip2.getClass();
        return optionalProvidePip2;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<TvPipController.TvPipImpl> get() {
        return providePip2((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (TvPipBoundsAlgorithm) this.tvPipBoundsAlgorithmProvider.get(), (TvPipBoundsController) this.tvPipBoundsControllerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipAppOpsListener) this.pipAppOpsListenerProvider.get(), (TvPipScheduler) this.tvPipSchedulerProvider.get(), (TvPipMenuController) this.tvPipMenuControllerProvider.get(), (PipMediaController) this.pipMediaControllerProvider.get(), (TvPipNotificationController) this.pipNotificationControllerProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get(), (DisplayController) this.displayControllerProvider.get(), (WindowManagerShellWrapper) this.wmShellProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
