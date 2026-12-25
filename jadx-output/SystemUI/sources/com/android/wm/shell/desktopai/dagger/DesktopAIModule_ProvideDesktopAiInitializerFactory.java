package com.android.wm.shell.desktopai.dagger;

import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAIModule_ProvideDesktopAiInitializerFactory implements Factory {
    private final Provider initializerProvider;

    private DesktopAIModule_ProvideDesktopAiInitializerFactory(Provider provider) {
        this.initializerProvider = provider;
    }

    public static DesktopAIModule_ProvideDesktopAiInitializerFactory create(Provider provider) {
        return new DesktopAIModule_ProvideDesktopAiInitializerFactory(provider);
    }

    public static Optional<DesktopAiInitializer> provideDesktopAiInitializer(javax.inject.Provider provider) {
        Optional<DesktopAiInitializer> optionalProvideDesktopAiInitializer = DesktopAIModule.provideDesktopAiInitializer(provider);
        optionalProvideDesktopAiInitializer.getClass();
        return optionalProvideDesktopAiInitializer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopAiInitializer> get() {
        return provideDesktopAiInitializer(this.initializerProvider);
    }
}
