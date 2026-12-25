package com.android.wm.shell.dagger;

import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.SyncTransactionQueue;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideLaunchAdjacentControllerFactory implements Factory {
    private final Provider syncQueueProvider;

    private WMShellBaseModule_ProvideLaunchAdjacentControllerFactory(Provider provider) {
        this.syncQueueProvider = provider;
    }

    public static WMShellBaseModule_ProvideLaunchAdjacentControllerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideLaunchAdjacentControllerFactory(provider);
    }

    public static LaunchAdjacentController provideLaunchAdjacentController(SyncTransactionQueue syncTransactionQueue) {
        LaunchAdjacentController launchAdjacentControllerProvideLaunchAdjacentController = WMShellBaseModule.provideLaunchAdjacentController(syncTransactionQueue);
        launchAdjacentControllerProvideLaunchAdjacentController.getClass();
        return launchAdjacentControllerProvideLaunchAdjacentController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LaunchAdjacentController get() {
        return provideLaunchAdjacentController((SyncTransactionQueue) this.syncQueueProvider.get());
    }
}
