package com.android.wm.shell.desktopai.extensions.ace;

import android.service.personalcontext.PersonalContextManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ContextEngineCujHandler_Factory implements Factory {
    private final Provider hintMapperRegistryProvider;
    private final Provider personalContextManagerProvider;

    private ContextEngineCujHandler_Factory(Provider provider, Provider provider2) {
        this.personalContextManagerProvider = provider;
        this.hintMapperRegistryProvider = provider2;
    }

    public static ContextEngineCujHandler_Factory create(Provider provider, Provider provider2) {
        return new ContextEngineCujHandler_Factory(provider, provider2);
    }

    public static ContextEngineCujHandler newInstance(PersonalContextManager personalContextManager, HintMapperRegistry hintMapperRegistry) {
        return new ContextEngineCujHandler(personalContextManager, hintMapperRegistry);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ContextEngineCujHandler get() {
        return newInstance((PersonalContextManager) this.personalContextManagerProvider.get(), (HintMapperRegistry) this.hintMapperRegistryProvider.get());
    }
}
