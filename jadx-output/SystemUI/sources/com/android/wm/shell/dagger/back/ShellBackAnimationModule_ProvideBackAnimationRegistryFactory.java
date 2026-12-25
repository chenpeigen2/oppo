package com.android.wm.shell.dagger.back;

import com.android.wm.shell.back.ShellBackAnimation;
import com.android.wm.shell.back.ShellBackAnimationRegistry;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShellBackAnimationModule_ProvideBackAnimationRegistryFactory implements Factory {
    private final Provider crossActivityProvider;
    private final Provider crossTaskProvider;
    private final Provider customizeActivityProvider;

    private ShellBackAnimationModule_ProvideBackAnimationRegistryFactory(Provider provider, Provider provider2, Provider provider3) {
        this.crossActivityProvider = provider;
        this.crossTaskProvider = provider2;
        this.customizeActivityProvider = provider3;
    }

    public static ShellBackAnimationModule_ProvideBackAnimationRegistryFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new ShellBackAnimationModule_ProvideBackAnimationRegistryFactory(provider, provider2, provider3);
    }

    public static ShellBackAnimationRegistry provideBackAnimationRegistry(ShellBackAnimation shellBackAnimation, ShellBackAnimation shellBackAnimation2, ShellBackAnimation shellBackAnimation3) {
        ShellBackAnimationRegistry shellBackAnimationRegistryProvideBackAnimationRegistry = ShellBackAnimationModule.provideBackAnimationRegistry(shellBackAnimation, shellBackAnimation2, shellBackAnimation3);
        shellBackAnimationRegistryProvideBackAnimationRegistry.getClass();
        return shellBackAnimationRegistryProvideBackAnimationRegistry;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellBackAnimationRegistry get() {
        return provideBackAnimationRegistry((ShellBackAnimation) this.crossActivityProvider.get(), (ShellBackAnimation) this.crossTaskProvider.get(), (ShellBackAnimation) this.customizeActivityProvider.get());
    }
}
