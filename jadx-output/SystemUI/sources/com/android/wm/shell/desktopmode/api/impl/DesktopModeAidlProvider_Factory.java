package com.android.wm.shell.desktopmode.api.impl;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeAidlProvider_Factory implements Factory {
    private final Provider desktopTasksControllerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;

    private DesktopModeAidlProvider_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.shellControllerProvider = provider2;
        this.desktopTasksControllerProvider = provider3;
    }

    public static DesktopModeAidlProvider_Factory create(Provider provider, Provider provider2, Provider provider3) {
        return new DesktopModeAidlProvider_Factory(provider, provider2, provider3);
    }

    public static DesktopModeAidlProvider newInstance(ShellInit shellInit, ShellController shellController, Optional<DesktopTasksController> optional) {
        return new DesktopModeAidlProvider(shellInit, shellController, optional);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeAidlProvider get() {
        return newInstance((ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (Optional) this.desktopTasksControllerProvider.get());
    }
}
