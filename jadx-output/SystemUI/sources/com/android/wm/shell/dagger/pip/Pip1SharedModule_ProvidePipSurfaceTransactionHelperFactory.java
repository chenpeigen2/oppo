package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1SharedModule_ProvidePipSurfaceTransactionHelperFactory implements Factory {
    private final Provider contextProvider;

    private Pip1SharedModule_ProvidePipSurfaceTransactionHelperFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static Pip1SharedModule_ProvidePipSurfaceTransactionHelperFactory create(Provider provider) {
        return new Pip1SharedModule_ProvidePipSurfaceTransactionHelperFactory(provider);
    }

    public static PipSurfaceTransactionHelper providePipSurfaceTransactionHelper(Context context) {
        PipSurfaceTransactionHelper pipSurfaceTransactionHelperProvidePipSurfaceTransactionHelper = Pip1SharedModule.providePipSurfaceTransactionHelper(context);
        pipSurfaceTransactionHelperProvidePipSurfaceTransactionHelper.getClass();
        return pipSurfaceTransactionHelperProvidePipSurfaceTransactionHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipSurfaceTransactionHelper get() {
        return providePipSurfaceTransactionHelper((Context) this.contextProvider.get());
    }
}
