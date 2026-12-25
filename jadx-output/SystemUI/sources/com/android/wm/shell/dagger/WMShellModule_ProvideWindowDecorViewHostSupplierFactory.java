package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideWindowDecorViewHostSupplierFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider mainScopeProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideWindowDecorViewHostSupplierFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.contextProvider = provider;
        this.mainScopeProvider = provider2;
        this.shellInitProvider = provider3;
        this.displayControllerProvider = provider4;
        this.desktopStateProvider = provider5;
        this.desktopConfigProvider = provider6;
    }

    public static WMShellModule_ProvideWindowDecorViewHostSupplierFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellModule_ProvideWindowDecorViewHostSupplierFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static WindowDecorViewHostSupplier<WindowDecorViewHost> provideWindowDecorViewHostSupplier(Context context, CoroutineScope coroutineScope, ShellInit shellInit, DisplayController displayController, DesktopState desktopState, DesktopConfig desktopConfig) {
        WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplierProvideWindowDecorViewHostSupplier = WMShellModule.provideWindowDecorViewHostSupplier(context, coroutineScope, shellInit, displayController, desktopState, desktopConfig);
        windowDecorViewHostSupplierProvideWindowDecorViewHostSupplier.getClass();
        return windowDecorViewHostSupplierProvideWindowDecorViewHostSupplier;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowDecorViewHostSupplier<WindowDecorViewHost> get() {
        return provideWindowDecorViewHostSupplier((Context) this.contextProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (ShellInit) this.shellInitProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesktopConfig) this.desktopConfigProvider.get());
    }
}
