package com.android.wm.shell.dagger;

import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.displayareahelper.DisplayAreaHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDisplayAreaHelperFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider rootDisplayAreaOrganizerProvider;

    private WMShellBaseModule_ProvideDisplayAreaHelperFactory(Provider provider, Provider provider2) {
        this.mainExecutorProvider = provider;
        this.rootDisplayAreaOrganizerProvider = provider2;
    }

    public static WMShellBaseModule_ProvideDisplayAreaHelperFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideDisplayAreaHelperFactory(provider, provider2);
    }

    public static Optional<DisplayAreaHelper> provideDisplayAreaHelper(ShellExecutor shellExecutor, RootDisplayAreaOrganizer rootDisplayAreaOrganizer) {
        Optional<DisplayAreaHelper> optionalProvideDisplayAreaHelper = WMShellBaseModule.provideDisplayAreaHelper(shellExecutor, rootDisplayAreaOrganizer);
        optionalProvideDisplayAreaHelper.getClass();
        return optionalProvideDisplayAreaHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DisplayAreaHelper> get() {
        return provideDisplayAreaHelper((ShellExecutor) this.mainExecutorProvider.get(), (RootDisplayAreaOrganizer) this.rootDisplayAreaOrganizerProvider.get());
    }
}
