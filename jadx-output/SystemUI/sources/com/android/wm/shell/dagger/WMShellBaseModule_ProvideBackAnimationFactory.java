package com.android.wm.shell.dagger;

import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.back.BackAnimationController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideBackAnimationFactory implements Factory {
    private final Provider backAnimationControllerProvider;

    private WMShellBaseModule_ProvideBackAnimationFactory(Provider provider) {
        this.backAnimationControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideBackAnimationFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideBackAnimationFactory(provider);
    }

    public static Optional<BackAnimation> provideBackAnimation(Optional<BackAnimationController> optional) {
        Optional<BackAnimation> optionalProvideBackAnimation = WMShellBaseModule.provideBackAnimation(optional);
        optionalProvideBackAnimation.getClass();
        return optionalProvideBackAnimation;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<BackAnimation> get() {
        return provideBackAnimation((Optional) this.backAnimationControllerProvider.get());
    }
}
