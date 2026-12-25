package com.android.wm.shell.dagger;

import android.content.Context;
import android.window.SystemPerformanceHinter;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideSystemPerformanceHinterFactory implements Factory {
    private final Provider backgroundExecutorProvider;
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider rootTdaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideSystemPerformanceHinterFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.rootTdaOrganizerProvider = provider4;
        this.mainExecutorProvider = provider5;
        this.backgroundExecutorProvider = provider6;
    }

    public static WMShellBaseModule_ProvideSystemPerformanceHinterFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellBaseModule_ProvideSystemPerformanceHinterFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static Optional<SystemPerformanceHinter> provideSystemPerformanceHinter(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        Optional<SystemPerformanceHinter> optionalProvideSystemPerformanceHinter = WMShellBaseModule.provideSystemPerformanceHinter(context, shellInit, shellCommandHandler, rootTaskDisplayAreaOrganizer, shellExecutor, shellExecutor2);
        optionalProvideSystemPerformanceHinter.getClass();
        return optionalProvideSystemPerformanceHinter;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<SystemPerformanceHinter> get() {
        return provideSystemPerformanceHinter((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTdaOrganizerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.backgroundExecutorProvider.get());
    }
}
