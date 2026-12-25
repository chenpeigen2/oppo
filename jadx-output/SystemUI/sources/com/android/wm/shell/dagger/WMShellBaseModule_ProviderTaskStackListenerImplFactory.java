package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.TaskStackListenerImpl;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProviderTaskStackListenerImplFactory implements Factory {
    private final Provider mainHandlerProvider;

    private WMShellBaseModule_ProviderTaskStackListenerImplFactory(Provider provider) {
        this.mainHandlerProvider = provider;
    }

    public static WMShellBaseModule_ProviderTaskStackListenerImplFactory create(Provider provider) {
        return new WMShellBaseModule_ProviderTaskStackListenerImplFactory(provider);
    }

    public static TaskStackListenerImpl providerTaskStackListenerImpl(Handler handler) {
        TaskStackListenerImpl taskStackListenerImplProviderTaskStackListenerImpl = WMShellBaseModule.providerTaskStackListenerImpl(handler);
        taskStackListenerImplProviderTaskStackListenerImpl.getClass();
        return taskStackListenerImplProviderTaskStackListenerImpl;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskStackListenerImpl get() {
        return providerTaskStackListenerImpl((Handler) this.mainHandlerProvider.get());
    }
}
