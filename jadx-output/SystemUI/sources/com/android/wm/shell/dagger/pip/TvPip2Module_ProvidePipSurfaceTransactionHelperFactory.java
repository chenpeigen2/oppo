package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip2Module_ProvidePipSurfaceTransactionHelperFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider shellInitProvider;

    private TvPip2Module_ProvidePipSurfaceTransactionHelperFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.pipDisplayLayoutStateProvider = provider3;
    }

    public static TvPip2Module_ProvidePipSurfaceTransactionHelperFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new TvPip2Module_ProvidePipSurfaceTransactionHelperFactory(provider, provider2, provider3);
    }

    public static PipSurfaceTransactionHelper providePipSurfaceTransactionHelper(Context context, ShellInit shellInit, PipDisplayLayoutState pipDisplayLayoutState) {
        PipSurfaceTransactionHelper pipSurfaceTransactionHelperProvidePipSurfaceTransactionHelper = TvPip2Module.providePipSurfaceTransactionHelper(context, shellInit, pipDisplayLayoutState);
        pipSurfaceTransactionHelperProvidePipSurfaceTransactionHelper.getClass();
        return pipSurfaceTransactionHelperProvidePipSurfaceTransactionHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipSurfaceTransactionHelper get() {
        return providePipSurfaceTransactionHelper((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
