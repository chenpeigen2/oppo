package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.api.CompatUIComponentFactory;
import com.android.wm.shell.compatui.api.CompatUIComponentRepository;
import com.android.wm.shell.compatui.api.CompatUISharedStateRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideCompatUIComponentFactoryFactory implements Factory {
    private final Provider compatUIComponentRepositoryProvider;
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider sharedStateRepositoryProvider;
    private final Provider syncQueueProvider;

    private WMShellBaseModule_ProvideCompatUIComponentFactoryFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.syncQueueProvider = provider2;
        this.compatUIComponentRepositoryProvider = provider3;
        this.sharedStateRepositoryProvider = provider4;
        this.displayControllerProvider = provider5;
    }

    public static WMShellBaseModule_ProvideCompatUIComponentFactoryFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellBaseModule_ProvideCompatUIComponentFactoryFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static CompatUIComponentFactory provideCompatUIComponentFactory(Context context, SyncTransactionQueue syncTransactionQueue, CompatUIComponentRepository compatUIComponentRepository, CompatUISharedStateRepository compatUISharedStateRepository, DisplayController displayController) {
        CompatUIComponentFactory compatUIComponentFactoryProvideCompatUIComponentFactory = WMShellBaseModule.provideCompatUIComponentFactory(context, syncTransactionQueue, compatUIComponentRepository, compatUISharedStateRepository, displayController);
        compatUIComponentFactoryProvideCompatUIComponentFactory.getClass();
        return compatUIComponentFactoryProvideCompatUIComponentFactory;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIComponentFactory get() {
        return provideCompatUIComponentFactory((Context) this.contextProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (CompatUIComponentRepository) this.compatUIComponentRepositoryProvider.get(), (CompatUISharedStateRepository) this.sharedStateRepositoryProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
