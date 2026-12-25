package com.android.wm.shell.compatui.api;

import com.android.wm.shell.common.DisplayController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUISharedStateHandler_Factory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider sharedStateRepositoryProvider;

    private CompatUISharedStateHandler_Factory(Provider provider, Provider provider2) {
        this.sharedStateRepositoryProvider = provider;
        this.displayControllerProvider = provider2;
    }

    public static CompatUISharedStateHandler_Factory create(Provider provider, Provider provider2) {
        return new CompatUISharedStateHandler_Factory(provider, provider2);
    }

    public static CompatUISharedStateHandler newInstance(CompatUISharedStateRepository compatUISharedStateRepository, DisplayController displayController) {
        return new CompatUISharedStateHandler(compatUISharedStateRepository, displayController);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUISharedStateHandler get() {
        return newInstance((CompatUISharedStateRepository) this.sharedStateRepositoryProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
