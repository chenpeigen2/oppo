package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip2.phone.PipController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePip2Factory implements Factory {
    private final Provider pipControllerProvider;

    private Pip2Module_ProvidePip2Factory(Provider provider) {
        this.pipControllerProvider = provider;
    }

    public static Pip2Module_ProvidePip2Factory create(Provider provider) {
        return new Pip2Module_ProvidePip2Factory(provider);
    }

    public static Optional<PipController.PipImpl> providePip2(Optional<PipController> optional) {
        Optional<PipController.PipImpl> optionalProvidePip2 = Pip2Module.providePip2(optional);
        optionalProvidePip2.getClass();
        return optionalProvidePip2;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PipController.PipImpl> get() {
        return providePip2((Optional) this.pipControllerProvider.get());
    }
}
