package com.android.wm.shell.dagger;

import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideAppHandlesFactory implements Factory {
    private final Provider appHandleNotifierProvider;

    private WMShellBaseModule_ProvideAppHandlesFactory(Provider provider) {
        this.appHandleNotifierProvider = provider;
    }

    public static WMShellBaseModule_ProvideAppHandlesFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideAppHandlesFactory(provider);
    }

    public static Optional<AppHandles> provideAppHandles(Optional<AppHandleNotifier> optional) {
        Optional<AppHandles> optionalProvideAppHandles = WMShellBaseModule.provideAppHandles(optional);
        optionalProvideAppHandles.getClass();
        return optionalProvideAppHandles;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<AppHandles> get() {
        return provideAppHandles((Optional) this.appHandleNotifierProvider.get());
    }
}
