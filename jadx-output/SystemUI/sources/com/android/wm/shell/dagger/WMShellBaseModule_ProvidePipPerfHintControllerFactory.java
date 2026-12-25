package com.android.wm.shell.dagger;

import android.window.SystemPerformanceHinter;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePipPerfHintControllerFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider systemPerformanceHinterOptionalProvider;

    private WMShellBaseModule_ProvidePipPerfHintControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.pipDisplayLayoutStateProvider = provider;
        this.mainExecutorProvider = provider2;
        this.systemPerformanceHinterOptionalProvider = provider3;
    }

    public static WMShellBaseModule_ProvidePipPerfHintControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvidePipPerfHintControllerFactory(provider, provider2, provider3);
    }

    public static Optional<PipPerfHintController> providePipPerfHintController(PipDisplayLayoutState pipDisplayLayoutState, ShellExecutor shellExecutor, Optional<SystemPerformanceHinter> optional) {
        Optional<PipPerfHintController> optionalProvidePipPerfHintController = WMShellBaseModule.providePipPerfHintController(pipDisplayLayoutState, shellExecutor, optional);
        optionalProvidePipPerfHintController.getClass();
        return optionalProvidePipPerfHintController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PipPerfHintController> get() {
        return providePipPerfHintController((PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Optional) this.systemPerformanceHinterOptionalProvider.get());
    }
}
