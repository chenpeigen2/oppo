package com.android.wm.shell.common.suppliers;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TransactionSupplier_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final TransactionSupplier_Factory INSTANCE = new TransactionSupplier_Factory();

        private InstanceHolder() {
        }
    }

    public static TransactionSupplier_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TransactionSupplier newInstance() {
        return new TransactionSupplier();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TransactionSupplier get() {
        return newInstance();
    }
}
