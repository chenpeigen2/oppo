package com.android.wm.shell.dagger;

import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.onehanded.OneHandedController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideOneHandedFactory implements Factory {
    private final Provider oneHandedControllerProvider;

    private WMShellBaseModule_ProvideOneHandedFactory(Provider provider) {
        this.oneHandedControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideOneHandedFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideOneHandedFactory(provider);
    }

    public static Optional<OneHanded> provideOneHanded(Optional<OneHandedController> optional) {
        Optional<OneHanded> optionalProvideOneHanded = WMShellBaseModule.provideOneHanded(optional);
        optionalProvideOneHanded.getClass();
        return optionalProvideOneHanded;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<OneHanded> get() {
        return provideOneHanded((Optional) this.oneHandedControllerProvider.get());
    }
}
