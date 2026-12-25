package com.android.wm.shell.common.suppliers;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowContainerTransactionSupplier_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final WindowContainerTransactionSupplier_Factory INSTANCE = new WindowContainerTransactionSupplier_Factory();

        private InstanceHolder() {
        }
    }

    public static WindowContainerTransactionSupplier_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WindowContainerTransactionSupplier newInstance() {
        return new WindowContainerTransactionSupplier();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowContainerTransactionSupplier get() {
        return newInstance();
    }
}
