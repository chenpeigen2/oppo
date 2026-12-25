package com.android.wm.shell.desktopai.dagger;

import android.content.Context;
import android.service.personalcontext.PersonalContextManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExtensionsModule_ProvidePersonalContextManagerFactory implements Factory {
    private final Provider contextProvider;

    private ExtensionsModule_ProvidePersonalContextManagerFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static ExtensionsModule_ProvidePersonalContextManagerFactory create(Provider provider) {
        return new ExtensionsModule_ProvidePersonalContextManagerFactory(provider);
    }

    public static PersonalContextManager providePersonalContextManager(Context context) {
        PersonalContextManager personalContextManagerProvidePersonalContextManager = ExtensionsModule.providePersonalContextManager(context);
        personalContextManagerProvidePersonalContextManager.getClass();
        return personalContextManagerProvidePersonalContextManager;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PersonalContextManager get() {
        return providePersonalContextManager((Context) this.contextProvider.get());
    }
}
