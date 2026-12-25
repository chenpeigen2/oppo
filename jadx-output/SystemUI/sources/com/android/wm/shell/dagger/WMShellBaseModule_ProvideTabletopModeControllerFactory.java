package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DevicePostureController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTabletopModeControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider postureControllerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideTabletopModeControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.postureControllerProvider = provider3;
        this.displayControllerProvider = provider4;
        this.mainExecutorProvider = provider5;
    }

    public static WMShellBaseModule_ProvideTabletopModeControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellBaseModule_ProvideTabletopModeControllerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static TabletopModeController provideTabletopModeController(Context context, ShellInit shellInit, DevicePostureController devicePostureController, DisplayController displayController, ShellExecutor shellExecutor) {
        TabletopModeController tabletopModeControllerProvideTabletopModeController = WMShellBaseModule.provideTabletopModeController(context, shellInit, devicePostureController, displayController, shellExecutor);
        tabletopModeControllerProvideTabletopModeController.getClass();
        return tabletopModeControllerProvideTabletopModeController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TabletopModeController get() {
        return provideTabletopModeController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (DevicePostureController) this.postureControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
