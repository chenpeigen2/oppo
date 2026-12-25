package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.crashhandling.ShellCrashHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideShellCrashHandlerFactory implements Factory {
    private final Provider bubbleHelperProvider;
    private final Provider desktopStateProvider;
    private final Provider homeIntentProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideShellCrashHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.shellTaskOrganizerProvider = provider;
        this.transitionsProvider = provider2;
        this.homeIntentProvider = provider3;
        this.desktopStateProvider = provider4;
        this.bubbleHelperProvider = provider5;
        this.shellInitProvider = provider6;
    }

    public static WMShellModule_ProvideShellCrashHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellModule_ProvideShellCrashHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static ShellCrashHandler provideShellCrashHandler(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, HomeIntentProvider homeIntentProvider, DesktopState desktopState, Optional<BubbleHelper> optional, ShellInit shellInit) {
        ShellCrashHandler shellCrashHandlerProvideShellCrashHandler = WMShellModule.provideShellCrashHandler(shellTaskOrganizer, transitions, homeIntentProvider, desktopState, optional, shellInit);
        shellCrashHandlerProvideShellCrashHandler.getClass();
        return shellCrashHandlerProvideShellCrashHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellCrashHandler get() {
        return provideShellCrashHandler((ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (HomeIntentProvider) this.homeIntentProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.bubbleHelperProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
