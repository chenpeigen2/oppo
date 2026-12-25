package com.android.wm.shell.dagger;

import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideLockTaskChangeListenerFactory implements Factory {
    private final Provider shellInitProvider;
    private final Provider taskStackListenerImplProvider;

    private WMShellModule_ProvideLockTaskChangeListenerFactory(Provider provider, Provider provider2) {
        this.shellInitProvider = provider;
        this.taskStackListenerImplProvider = provider2;
    }

    public static WMShellModule_ProvideLockTaskChangeListenerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideLockTaskChangeListenerFactory(provider, provider2);
    }

    public static LockTaskChangeListener provideLockTaskChangeListener(ShellInit shellInit, TaskStackListenerImpl taskStackListenerImpl) {
        LockTaskChangeListener lockTaskChangeListenerProvideLockTaskChangeListener = WMShellModule.provideLockTaskChangeListener(shellInit, taskStackListenerImpl);
        lockTaskChangeListenerProvideLockTaskChangeListener.getClass();
        return lockTaskChangeListenerProvideLockTaskChangeListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LockTaskChangeListener get() {
        return provideLockTaskChangeListener((ShellInit) this.shellInitProvider.get(), (TaskStackListenerImpl) this.taskStackListenerImplProvider.get());
    }
}
