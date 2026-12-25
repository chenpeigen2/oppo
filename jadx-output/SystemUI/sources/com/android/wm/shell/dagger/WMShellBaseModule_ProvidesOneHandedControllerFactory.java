package com.android.wm.shell.dagger;

import com.android.wm.shell.onehanded.OneHandedController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidesOneHandedControllerFactory implements Factory {
    private final Provider oneHandedControllerProvider;

    private WMShellBaseModule_ProvidesOneHandedControllerFactory(Provider provider) {
        this.oneHandedControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvidesOneHandedControllerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvidesOneHandedControllerFactory(provider);
    }

    public static Optional<OneHandedController> providesOneHandedController(Optional<OneHandedController> optional) {
        Optional<OneHandedController> optionalProvidesOneHandedController = WMShellBaseModule.providesOneHandedController(optional);
        optionalProvidesOneHandedController.getClass();
        return optionalProvidesOneHandedController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<OneHandedController> get() {
        return providesOneHandedController((Optional) this.oneHandedControllerProvider.get());
    }
}
