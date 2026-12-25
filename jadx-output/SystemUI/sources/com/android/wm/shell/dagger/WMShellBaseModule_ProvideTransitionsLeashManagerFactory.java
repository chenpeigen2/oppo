package com.android.wm.shell.dagger;

import com.android.wm.shell.transition.TransitionLeashManager;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTransitionsLeashManagerFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellBaseModule_ProvideTransitionsLeashManagerFactory INSTANCE = new WMShellBaseModule_ProvideTransitionsLeashManagerFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellBaseModule_ProvideTransitionsLeashManagerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TransitionLeashManager provideTransitionsLeashManager() {
        TransitionLeashManager transitionLeashManagerProvideTransitionsLeashManager = WMShellBaseModule.provideTransitionsLeashManager();
        transitionLeashManagerProvideTransitionsLeashManager.getClass();
        return transitionLeashManagerProvideTransitionsLeashManager;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TransitionLeashManager get() {
        return provideTransitionsLeashManager();
    }
}
