package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.api.CompatUIComponentIdGenerator;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideCompatUIComponentIdGeneratorFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellBaseModule_ProvideCompatUIComponentIdGeneratorFactory INSTANCE = new WMShellBaseModule_ProvideCompatUIComponentIdGeneratorFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellBaseModule_ProvideCompatUIComponentIdGeneratorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CompatUIComponentIdGenerator provideCompatUIComponentIdGenerator() {
        CompatUIComponentIdGenerator compatUIComponentIdGeneratorProvideCompatUIComponentIdGenerator = WMShellBaseModule.provideCompatUIComponentIdGenerator();
        compatUIComponentIdGeneratorProvideCompatUIComponentIdGenerator.getClass();
        return compatUIComponentIdGeneratorProvideCompatUIComponentIdGenerator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIComponentIdGenerator get() {
        return provideCompatUIComponentIdGenerator();
    }
}
