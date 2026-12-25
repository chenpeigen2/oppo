package com.android.wm.shell.dagger;

import android.os.Handler;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideShellAnimationHandlerFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellConcurrencyModule_ProvideShellAnimationHandlerFactory INSTANCE = new WMShellConcurrencyModule_ProvideShellAnimationHandlerFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellConcurrencyModule_ProvideShellAnimationHandlerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Handler provideShellAnimationHandler() {
        Handler handlerProvideShellAnimationHandler = WMShellConcurrencyModule.provideShellAnimationHandler();
        handlerProvideShellAnimationHandler.getClass();
        return handlerProvideShellAnimationHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Handler get() {
        return provideShellAnimationHandler();
    }
}
