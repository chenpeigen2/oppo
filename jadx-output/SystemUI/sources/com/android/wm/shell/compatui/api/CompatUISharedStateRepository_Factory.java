package com.android.wm.shell.compatui.api;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUISharedStateRepository_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final CompatUISharedStateRepository_Factory INSTANCE = new CompatUISharedStateRepository_Factory();

        private InstanceHolder() {
        }
    }

    public static CompatUISharedStateRepository_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CompatUISharedStateRepository newInstance() {
        return new CompatUISharedStateRepository();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUISharedStateRepository get() {
        return newInstance();
    }
}
