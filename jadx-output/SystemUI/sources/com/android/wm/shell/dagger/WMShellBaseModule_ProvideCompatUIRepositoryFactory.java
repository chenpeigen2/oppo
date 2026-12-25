package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.api.CompatUIRepository;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideCompatUIRepositoryFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellBaseModule_ProvideCompatUIRepositoryFactory INSTANCE = new WMShellBaseModule_ProvideCompatUIRepositoryFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellBaseModule_ProvideCompatUIRepositoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CompatUIRepository provideCompatUIRepository() {
        CompatUIRepository compatUIRepositoryProvideCompatUIRepository = WMShellBaseModule.provideCompatUIRepository();
        compatUIRepositoryProvideCompatUIRepository.getClass();
        return compatUIRepositoryProvideCompatUIRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIRepository get() {
        return provideCompatUIRepository();
    }
}
