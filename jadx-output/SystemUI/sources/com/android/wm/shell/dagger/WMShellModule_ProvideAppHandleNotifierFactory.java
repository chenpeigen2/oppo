package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppHandleNotifierFactory implements Factory {
    private final Provider mainScopeProvider;
    private final Provider shellExecutorProvider;
    private final Provider windowDecorCaptionRepositoryProvider;

    private WMShellModule_ProvideAppHandleNotifierFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellExecutorProvider = provider;
        this.windowDecorCaptionRepositoryProvider = provider2;
        this.mainScopeProvider = provider3;
    }

    public static WMShellModule_ProvideAppHandleNotifierFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideAppHandleNotifierFactory(provider, provider2, provider3);
    }

    public static AppHandleNotifier provideAppHandleNotifier(ShellExecutor shellExecutor, WindowDecorCaptionRepository windowDecorCaptionRepository, CoroutineScope coroutineScope) {
        AppHandleNotifier appHandleNotifierProvideAppHandleNotifier = WMShellModule.provideAppHandleNotifier(shellExecutor, windowDecorCaptionRepository, coroutineScope);
        appHandleNotifierProvideAppHandleNotifier.getClass();
        return appHandleNotifierProvideAppHandleNotifier;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppHandleNotifier get() {
        return provideAppHandleNotifier((ShellExecutor) this.shellExecutorProvider.get(), (WindowDecorCaptionRepository) this.windowDecorCaptionRepositoryProvider.get(), (CoroutineScope) this.mainScopeProvider.get());
    }
}
