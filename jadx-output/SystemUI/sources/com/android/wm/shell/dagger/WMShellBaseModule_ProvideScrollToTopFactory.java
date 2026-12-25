package com.android.wm.shell.dagger;

import com.android.wm.shell.scrolltotop.ScrollToTop;
import com.android.wm.shell.scrolltotop.ScrollToTopController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideScrollToTopFactory implements Factory {
    private final Provider scrollToTopControllerProvider;

    private WMShellBaseModule_ProvideScrollToTopFactory(Provider provider) {
        this.scrollToTopControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideScrollToTopFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideScrollToTopFactory(provider);
    }

    public static Optional<ScrollToTop> provideScrollToTop(Optional<ScrollToTopController> optional) {
        Optional<ScrollToTop> optionalProvideScrollToTop = WMShellBaseModule.provideScrollToTop(optional);
        optionalProvideScrollToTop.getClass();
        return optionalProvideScrollToTop;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<ScrollToTop> get() {
        return provideScrollToTop((Optional) this.scrollToTopControllerProvider.get());
    }
}
