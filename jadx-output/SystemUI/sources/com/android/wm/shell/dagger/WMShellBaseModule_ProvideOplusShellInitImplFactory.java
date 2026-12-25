package com.android.wm.shell.dagger;

import com.android.wm.shell.OplusShellInitImpl;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.oplus.zoom.ZoomController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellBaseModule_ProvideOplusShellInitImplFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider oplusZoomControllerProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellBaseModule_ProvideOplusShellInitImplFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellTaskOrganizerProvider = provider;
        this.oplusZoomControllerProvider = provider2;
        this.mainExecutorProvider = provider3;
    }

    public static WMShellBaseModule_ProvideOplusShellInitImplFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvideOplusShellInitImplFactory(provider, provider2, provider3);
    }

    public static OplusShellInitImpl provideOplusShellInitImpl(ShellTaskOrganizer shellTaskOrganizer, Optional<ZoomController> optional, ShellExecutor shellExecutor) {
        OplusShellInitImpl oplusShellInitImplProvideOplusShellInitImpl = WMShellBaseModule.provideOplusShellInitImpl(shellTaskOrganizer, optional, shellExecutor);
        oplusShellInitImplProvideOplusShellInitImpl.getClass();
        return oplusShellInitImplProvideOplusShellInitImpl;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusShellInitImpl get() {
        return provideOplusShellInitImpl((ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Optional) this.oplusZoomControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
