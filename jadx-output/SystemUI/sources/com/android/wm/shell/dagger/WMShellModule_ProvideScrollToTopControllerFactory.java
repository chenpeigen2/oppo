package com.android.wm.shell.dagger;

import android.view.IWindowManager;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.scrolltotop.ScrollToTopController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideScrollToTopControllerFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider splitScreenControllerProvider;
    private final Provider windowManagerProvider;

    private WMShellModule_ProvideScrollToTopControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.mainExecutorProvider = provider;
        this.windowManagerProvider = provider2;
        this.splitScreenControllerProvider = provider3;
    }

    public static WMShellModule_ProvideScrollToTopControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideScrollToTopControllerFactory(provider, provider2, provider3);
    }

    public static ScrollToTopController provideScrollToTopController(ShellExecutor shellExecutor, IWindowManager iWindowManager, Optional<SplitScreenController> optional) {
        ScrollToTopController scrollToTopControllerProvideScrollToTopController = WMShellModule.provideScrollToTopController(shellExecutor, iWindowManager, optional);
        scrollToTopControllerProvideScrollToTopController.getClass();
        return scrollToTopControllerProvideScrollToTopController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ScrollToTopController get() {
        return provideScrollToTopController((ShellExecutor) this.mainExecutorProvider.get(), (IWindowManager) this.windowManagerProvider.get(), (Optional) this.splitScreenControllerProvider.get());
    }
}
