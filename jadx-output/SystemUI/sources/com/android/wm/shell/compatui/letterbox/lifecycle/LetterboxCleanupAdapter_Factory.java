package com.android.wm.shell.compatui.letterbox.lifecycle;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxCleanupAdapter_Factory implements Factory {
    private final Provider letterboxControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transactionSupplierProvider;

    private LetterboxCleanupAdapter_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellInitProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.transactionSupplierProvider = provider3;
        this.letterboxControllerProvider = provider4;
    }

    public static LetterboxCleanupAdapter_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new LetterboxCleanupAdapter_Factory(provider, provider2, provider3, provider4);
    }

    public static LetterboxCleanupAdapter newInstance(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, TransactionSupplier transactionSupplier, MixedLetterboxController mixedLetterboxController) {
        return new LetterboxCleanupAdapter(shellInit, shellTaskOrganizer, transactionSupplier, mixedLetterboxController);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxCleanupAdapter get() {
        return newInstance((ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (TransactionSupplier) this.transactionSupplierProvider.get(), (MixedLetterboxController) this.letterboxControllerProvider.get());
    }
}
