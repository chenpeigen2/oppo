package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.SizeSpecSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePipBoundsStateFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider sizeSpecSourceProvider;

    private WMShellBaseModule_ProvidePipBoundsStateFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.sizeSpecSourceProvider = provider2;
        this.pipDisplayLayoutStateProvider = provider3;
    }

    public static WMShellBaseModule_ProvidePipBoundsStateFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvidePipBoundsStateFactory(provider, provider2, provider3);
    }

    public static PipBoundsState providePipBoundsState(Context context, SizeSpecSource sizeSpecSource, PipDisplayLayoutState pipDisplayLayoutState) {
        PipBoundsState pipBoundsStateProvidePipBoundsState = WMShellBaseModule.providePipBoundsState(context, sizeSpecSource, pipDisplayLayoutState);
        pipBoundsStateProvidePipBoundsState.getClass();
        return pipBoundsStateProvidePipBoundsState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipBoundsState get() {
        return providePipBoundsState((Context) this.contextProvider.get(), (SizeSpecSource) this.sizeSpecSourceProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
