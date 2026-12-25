package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideSplashScreenExecutorFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellConcurrencyModule_ProvideSplashScreenExecutorFactory INSTANCE = new WMShellConcurrencyModule_ProvideSplashScreenExecutorFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellConcurrencyModule_ProvideSplashScreenExecutorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ShellExecutor provideSplashScreenExecutor() {
        ShellExecutor shellExecutorProvideSplashScreenExecutor = WMShellConcurrencyModule.provideSplashScreenExecutor();
        shellExecutorProvideSplashScreenExecutor.getClass();
        return shellExecutorProvideSplashScreenExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellExecutor get() {
        return provideSplashScreenExecutor();
    }
}
