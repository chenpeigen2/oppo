package com.android.wm.shell.desktopai.extensions.ace;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HintMapperRegistry_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final HintMapperRegistry_Factory INSTANCE = new HintMapperRegistry_Factory();

        private InstanceHolder() {
        }
    }

    public static HintMapperRegistry_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HintMapperRegistry newInstance() {
        return new HintMapperRegistry();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HintMapperRegistry get() {
        return newInstance();
    }
}
