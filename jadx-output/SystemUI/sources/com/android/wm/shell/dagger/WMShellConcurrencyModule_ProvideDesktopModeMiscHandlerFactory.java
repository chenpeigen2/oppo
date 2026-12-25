package com.android.wm.shell.dagger;

import android.os.Handler;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellConcurrencyModule_ProvideDesktopModeMiscHandlerFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final WMShellConcurrencyModule_ProvideDesktopModeMiscHandlerFactory INSTANCE = new WMShellConcurrencyModule_ProvideDesktopModeMiscHandlerFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellConcurrencyModule_ProvideDesktopModeMiscHandlerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Handler provideDesktopModeMiscHandler() {
        Handler handlerProvideDesktopModeMiscHandler = WMShellConcurrencyModule.provideDesktopModeMiscHandler();
        handlerProvideDesktopModeMiscHandler.getClass();
        return handlerProvideDesktopModeMiscHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Handler get() {
        return provideDesktopModeMiscHandler();
    }
}
