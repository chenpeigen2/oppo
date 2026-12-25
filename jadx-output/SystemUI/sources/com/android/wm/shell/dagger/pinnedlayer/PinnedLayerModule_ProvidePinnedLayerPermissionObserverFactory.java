package com.android.wm.shell.dagger.pinnedlayer;

import android.content.Context;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerPermissionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule_ProvidePinnedLayerPermissionObserverFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainShellExecutorProvider;
    private final Provider pinnedLayerControllerProvider;

    private PinnedLayerModule_ProvidePinnedLayerPermissionObserverFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.mainShellExecutorProvider = provider2;
        this.pinnedLayerControllerProvider = provider3;
    }

    public static PinnedLayerModule_ProvidePinnedLayerPermissionObserverFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new PinnedLayerModule_ProvidePinnedLayerPermissionObserverFactory(provider, provider2, provider3);
    }

    public static Optional<PinnedLayerPermissionObserver> providePinnedLayerPermissionObserver(Context context, ShellExecutor shellExecutor, Optional<PinnedLayerController> optional) {
        Optional<PinnedLayerPermissionObserver> optionalProvidePinnedLayerPermissionObserver = PinnedLayerModule.INSTANCE.providePinnedLayerPermissionObserver(context, shellExecutor, optional);
        optionalProvidePinnedLayerPermissionObserver.getClass();
        return optionalProvidePinnedLayerPermissionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PinnedLayerPermissionObserver> get() {
        return providePinnedLayerPermissionObserver((Context) this.contextProvider.get(), (ShellExecutor) this.mainShellExecutorProvider.get(), (Optional) this.pinnedLayerControllerProvider.get());
    }
}
