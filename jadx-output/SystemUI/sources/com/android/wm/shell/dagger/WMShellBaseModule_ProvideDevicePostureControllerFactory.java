package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DevicePostureController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDevicePostureControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideDevicePostureControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.mainExecutorProvider = provider3;
    }

    public static WMShellBaseModule_ProvideDevicePostureControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvideDevicePostureControllerFactory(provider, provider2, provider3);
    }

    public static DevicePostureController provideDevicePostureController(Context context, ShellInit shellInit, ShellExecutor shellExecutor) {
        DevicePostureController devicePostureControllerProvideDevicePostureController = WMShellBaseModule.provideDevicePostureController(context, shellInit, shellExecutor);
        devicePostureControllerProvideDevicePostureController.getClass();
        return devicePostureControllerProvideDevicePostureController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DevicePostureController get() {
        return provideDevicePostureController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
