package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.shared.TransactionPool;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideSyncTransactionQueueFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider poolProvider;

    private WMShellBaseModule_ProvideSyncTransactionQueueFactory(Provider provider, Provider provider2) {
        this.poolProvider = provider;
        this.mainExecutorProvider = provider2;
    }

    public static WMShellBaseModule_ProvideSyncTransactionQueueFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideSyncTransactionQueueFactory(provider, provider2);
    }

    public static SyncTransactionQueue provideSyncTransactionQueue(TransactionPool transactionPool, ShellExecutor shellExecutor) {
        SyncTransactionQueue syncTransactionQueueProvideSyncTransactionQueue = WMShellBaseModule.provideSyncTransactionQueue(transactionPool, shellExecutor);
        syncTransactionQueueProvideSyncTransactionQueue.getClass();
        return syncTransactionQueueProvideSyncTransactionQueue;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SyncTransactionQueue get() {
        return provideSyncTransactionQueue((TransactionPool) this.poolProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
