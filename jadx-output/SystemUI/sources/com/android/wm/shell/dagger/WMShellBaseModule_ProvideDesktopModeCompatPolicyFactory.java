package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDesktopModeCompatPolicyFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideDesktopModeCompatPolicyFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.mainHandlerProvider = provider4;
    }

    public static WMShellBaseModule_ProvideDesktopModeCompatPolicyFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellBaseModule_ProvideDesktopModeCompatPolicyFactory(provider, provider2, provider3, provider4);
    }

    public static DesktopModeCompatPolicy provideDesktopModeCompatPolicy(Context context, ShellInit shellInit, ShellController shellController, Handler handler) {
        DesktopModeCompatPolicy desktopModeCompatPolicyProvideDesktopModeCompatPolicy = WMShellBaseModule.provideDesktopModeCompatPolicy(context, shellInit, shellController, handler);
        desktopModeCompatPolicyProvideDesktopModeCompatPolicy.getClass();
        return desktopModeCompatPolicyProvideDesktopModeCompatPolicy;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeCompatPolicy get() {
        return provideDesktopModeCompatPolicy((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
