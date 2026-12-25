package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDesktopStateFactory implements Factory {
    private final Provider contextProvider;

    private WMShellBaseModule_ProvideDesktopStateFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellBaseModule_ProvideDesktopStateFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideDesktopStateFactory(provider);
    }

    public static DesktopState provideDesktopState(Context context) {
        DesktopState desktopStateProvideDesktopState = WMShellBaseModule.provideDesktopState(context);
        desktopStateProvideDesktopState.getClass();
        return desktopStateProvideDesktopState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopState get() {
        return provideDesktopState((Context) this.contextProvider.get());
    }
}
