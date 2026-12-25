package com.android.wm.shell.common.pip;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PipDisplayLayoutState_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider shellInitProvider;

    private PipDisplayLayoutState_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.displayControllerProvider = provider2;
        this.shellInitProvider = provider3;
    }

    public static PipDisplayLayoutState_Factory create(Provider provider, Provider provider2, Provider provider3) {
        return new PipDisplayLayoutState_Factory(provider, provider2, provider3);
    }

    public static PipDisplayLayoutState newInstance(Context context, DisplayController displayController, ShellInit shellInit) {
        return new PipDisplayLayoutState(context, displayController, shellInit);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipDisplayLayoutState get() {
        return newInstance((Context) this.contextProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
