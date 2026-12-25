package com.android.wm.shell.dagger;

import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAdditionalSystemViewContainerFactoryFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellModule_ProvideAdditionalSystemViewContainerFactoryFactory INSTANCE = new WMShellModule_ProvideAdditionalSystemViewContainerFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellModule_ProvideAdditionalSystemViewContainerFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdditionalSystemViewContainer.Factory provideAdditionalSystemViewContainerFactory() {
        AdditionalSystemViewContainer.Factory factoryProvideAdditionalSystemViewContainerFactory = WMShellModule.provideAdditionalSystemViewContainerFactory();
        factoryProvideAdditionalSystemViewContainerFactory.getClass();
        return factoryProvideAdditionalSystemViewContainerFactory;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AdditionalSystemViewContainer.Factory get() {
        return provideAdditionalSystemViewContainerFactory();
    }
}
