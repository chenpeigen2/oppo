package com.android.wm.shell.compatui.api.events;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIHandlerEventSink_Factory implements Factory {
    private final Provider compatUIHandlerProvider;
    private final Provider mainExecutorProvider;

    private CompatUIHandlerEventSink_Factory(Provider provider, Provider provider2) {
        this.compatUIHandlerProvider = provider;
        this.mainExecutorProvider = provider2;
    }

    public static CompatUIHandlerEventSink_Factory create(Provider provider, Provider provider2) {
        return new CompatUIHandlerEventSink_Factory(provider, provider2);
    }

    public static CompatUIHandlerEventSink newInstance(Optional<CompatUIHandler> optional, ShellExecutor shellExecutor) {
        return new CompatUIHandlerEventSink(optional, shellExecutor);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIHandlerEventSink get() {
        return newInstance((Optional) this.compatUIHandlerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
