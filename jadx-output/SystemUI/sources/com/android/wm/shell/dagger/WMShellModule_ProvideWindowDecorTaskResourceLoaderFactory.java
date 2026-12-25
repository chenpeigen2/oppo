package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideWindowDecorTaskResourceLoaderFactory implements Factory {
    private final Provider bgDispatcherProvider;
    private final Provider contextProvider;
    private final Provider mainDispatcherProvider;
    private final Provider mainHandlerProvider;
    private final Provider mainScopeProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider userProfileContextsProvider;

    private WMShellModule_ProvideWindowDecorTaskResourceLoaderFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.mainHandlerProvider = provider4;
        this.mainScopeProvider = provider5;
        this.mainDispatcherProvider = provider6;
        this.bgDispatcherProvider = provider7;
        this.shellCommandHandlerProvider = provider8;
        this.userProfileContextsProvider = provider9;
    }

    public static WMShellModule_ProvideWindowDecorTaskResourceLoaderFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellModule_ProvideWindowDecorTaskResourceLoaderFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static WindowDecorTaskResourceLoader provideWindowDecorTaskResourceLoader(Context context, ShellInit shellInit, ShellController shellController, Handler handler, CoroutineScope coroutineScope, MainCoroutineDispatcher mainCoroutineDispatcher, MainCoroutineDispatcher mainCoroutineDispatcher2, ShellCommandHandler shellCommandHandler, UserProfileContexts userProfileContexts) {
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoaderProvideWindowDecorTaskResourceLoader = WMShellModule.provideWindowDecorTaskResourceLoader(context, shellInit, shellController, handler, coroutineScope, mainCoroutineDispatcher, mainCoroutineDispatcher2, shellCommandHandler, userProfileContexts);
        windowDecorTaskResourceLoaderProvideWindowDecorTaskResourceLoader.getClass();
        return windowDecorTaskResourceLoaderProvideWindowDecorTaskResourceLoader;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowDecorTaskResourceLoader get() {
        return provideWindowDecorTaskResourceLoader((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (Handler) this.mainHandlerProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (MainCoroutineDispatcher) this.mainDispatcherProvider.get(), (MainCoroutineDispatcher) this.bgDispatcherProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (UserProfileContexts) this.userProfileContextsProvider.get());
    }
}
