package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.compatui.CompatUIStatusManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideCompatUIStatusManagerFactory implements Factory {
    private final Provider contextProvider;

    private WMShellBaseModule_ProvideCompatUIStatusManagerFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellBaseModule_ProvideCompatUIStatusManagerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideCompatUIStatusManagerFactory(provider);
    }

    public static CompatUIStatusManager provideCompatUIStatusManager(Context context) {
        CompatUIStatusManager compatUIStatusManagerProvideCompatUIStatusManager = WMShellBaseModule.provideCompatUIStatusManager(context);
        compatUIStatusManagerProvideCompatUIStatusManager.getClass();
        return compatUIStatusManagerProvideCompatUIStatusManager;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIStatusManager get() {
        return provideCompatUIStatusManager((Context) this.contextProvider.get());
    }
}
