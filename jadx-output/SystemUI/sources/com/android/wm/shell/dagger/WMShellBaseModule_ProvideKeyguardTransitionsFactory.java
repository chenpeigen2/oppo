package com.android.wm.shell.dagger;

import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideKeyguardTransitionsFactory implements Factory {
    private final Provider handlerProvider;

    private WMShellBaseModule_ProvideKeyguardTransitionsFactory(Provider provider) {
        this.handlerProvider = provider;
    }

    public static WMShellBaseModule_ProvideKeyguardTransitionsFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideKeyguardTransitionsFactory(provider);
    }

    public static KeyguardTransitions provideKeyguardTransitions(KeyguardTransitionHandler keyguardTransitionHandler) {
        KeyguardTransitions keyguardTransitionsProvideKeyguardTransitions = WMShellBaseModule.provideKeyguardTransitions(keyguardTransitionHandler);
        keyguardTransitionsProvideKeyguardTransitions.getClass();
        return keyguardTransitionsProvideKeyguardTransitions;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public KeyguardTransitions get() {
        return provideKeyguardTransitions((KeyguardTransitionHandler) this.handlerProvider.get());
    }
}
