package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideRootTaskDisplayAreaOrganizerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideRootTaskDisplayAreaOrganizerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.mainExecutorProvider = provider;
        this.contextProvider = provider2;
        this.shellInitProvider = provider3;
    }

    public static WMShellBaseModule_ProvideRootTaskDisplayAreaOrganizerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvideRootTaskDisplayAreaOrganizerFactory(provider, provider2, provider3);
    }

    public static RootTaskDisplayAreaOrganizer provideRootTaskDisplayAreaOrganizer(ShellExecutor shellExecutor, Context context, ShellInit shellInit) {
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizerProvideRootTaskDisplayAreaOrganizer = WMShellBaseModule.provideRootTaskDisplayAreaOrganizer(shellExecutor, context, shellInit);
        rootTaskDisplayAreaOrganizerProvideRootTaskDisplayAreaOrganizer.getClass();
        return rootTaskDisplayAreaOrganizerProvideRootTaskDisplayAreaOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public RootTaskDisplayAreaOrganizer get() {
        return provideRootTaskDisplayAreaOrganizer((ShellExecutor) this.mainExecutorProvider.get(), (Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
