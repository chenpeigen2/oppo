package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePipAppOpsListenerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;

    private WMShellBaseModule_ProvidePipAppOpsListenerFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
    }

    public static WMShellBaseModule_ProvidePipAppOpsListenerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidePipAppOpsListenerFactory(provider, provider2);
    }

    public static PipAppOpsListener providePipAppOpsListener(Context context, ShellExecutor shellExecutor) {
        PipAppOpsListener pipAppOpsListenerProvidePipAppOpsListener = WMShellBaseModule.providePipAppOpsListener(context, shellExecutor);
        pipAppOpsListenerProvidePipAppOpsListener.getClass();
        return pipAppOpsListenerProvidePipAppOpsListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipAppOpsListener get() {
        return providePipAppOpsListener((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
