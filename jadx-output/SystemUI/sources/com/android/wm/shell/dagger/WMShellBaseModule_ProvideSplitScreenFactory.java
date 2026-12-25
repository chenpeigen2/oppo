package com.android.wm.shell.dagger;

import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideSplitScreenFactory implements Factory {
    private final Provider splitScreenControllerProvider;

    private WMShellBaseModule_ProvideSplitScreenFactory(Provider provider) {
        this.splitScreenControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideSplitScreenFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideSplitScreenFactory(provider);
    }

    public static Optional<SplitScreen> provideSplitScreen(Optional<SplitScreenController> optional) {
        Optional<SplitScreen> optionalProvideSplitScreen = WMShellBaseModule.provideSplitScreen(optional);
        optionalProvideSplitScreen.getClass();
        return optionalProvideSplitScreen;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<SplitScreen> get() {
        return provideSplitScreen((Optional) this.splitScreenControllerProvider.get());
    }
}
