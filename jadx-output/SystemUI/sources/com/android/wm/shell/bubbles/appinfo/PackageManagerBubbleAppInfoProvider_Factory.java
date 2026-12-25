package com.android.wm.shell.bubbles.appinfo;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PackageManagerBubbleAppInfoProvider_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final PackageManagerBubbleAppInfoProvider_Factory INSTANCE = new PackageManagerBubbleAppInfoProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageManagerBubbleAppInfoProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageManagerBubbleAppInfoProvider newInstance() {
        return new PackageManagerBubbleAppInfoProvider();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PackageManagerBubbleAppInfoProvider get() {
        return newInstance();
    }
}
