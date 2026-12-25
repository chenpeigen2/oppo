package com.android.wm.shell.compatui.letterbox.lifecycle;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SkipLetterboxLifecycleEventFactory_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final SkipLetterboxLifecycleEventFactory_Factory INSTANCE = new SkipLetterboxLifecycleEventFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static SkipLetterboxLifecycleEventFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SkipLetterboxLifecycleEventFactory newInstance() {
        return new SkipLetterboxLifecycleEventFactory();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SkipLetterboxLifecycleEventFactory get() {
        return newInstance();
    }
}
