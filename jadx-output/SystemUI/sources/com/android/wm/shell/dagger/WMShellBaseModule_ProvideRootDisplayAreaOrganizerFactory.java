package com.android.wm.shell.dagger;

import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideRootDisplayAreaOrganizerFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideRootDisplayAreaOrganizerFactory(Provider provider, Provider provider2) {
        this.mainExecutorProvider = provider;
        this.shellInitProvider = provider2;
    }

    public static WMShellBaseModule_ProvideRootDisplayAreaOrganizerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideRootDisplayAreaOrganizerFactory(provider, provider2);
    }

    public static RootDisplayAreaOrganizer provideRootDisplayAreaOrganizer(ShellExecutor shellExecutor, ShellInit shellInit) {
        RootDisplayAreaOrganizer rootDisplayAreaOrganizerProvideRootDisplayAreaOrganizer = WMShellBaseModule.provideRootDisplayAreaOrganizer(shellExecutor, shellInit);
        rootDisplayAreaOrganizerProvideRootDisplayAreaOrganizer.getClass();
        return rootDisplayAreaOrganizerProvideRootDisplayAreaOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public RootDisplayAreaOrganizer get() {
        return provideRootDisplayAreaOrganizer((ShellExecutor) this.mainExecutorProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
