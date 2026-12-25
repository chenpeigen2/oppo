package com.android.wm.shell.compatui;

import android.content.Context;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIConfiguration_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;

    private CompatUIConfiguration_Factory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
    }

    public static CompatUIConfiguration_Factory create(Provider provider, Provider provider2) {
        return new CompatUIConfiguration_Factory(provider, provider2);
    }

    public static CompatUIConfiguration newInstance(Context context, ShellExecutor shellExecutor) {
        return new CompatUIConfiguration(context, shellExecutor);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIConfiguration get() {
        return newInstance((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
