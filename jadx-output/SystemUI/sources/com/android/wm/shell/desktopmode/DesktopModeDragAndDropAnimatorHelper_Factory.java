package com.android.wm.shell.desktopmode;

import android.content.Context;
import androidx.core.util.Supplier;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeDragAndDropAnimatorHelper_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider transactionSupplierProvider;

    private DesktopModeDragAndDropAnimatorHelper_Factory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.transactionSupplierProvider = provider2;
    }

    public static DesktopModeDragAndDropAnimatorHelper_Factory create(Provider provider, Provider provider2) {
        return new DesktopModeDragAndDropAnimatorHelper_Factory(provider, provider2);
    }

    public static DesktopModeDragAndDropAnimatorHelper newInstance(Context context, Supplier supplier) {
        return new DesktopModeDragAndDropAnimatorHelper(context, supplier);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeDragAndDropAnimatorHelper get() {
        return newInstance((Context) this.contextProvider.get(), (Supplier) this.transactionSupplierProvider.get());
    }
}
