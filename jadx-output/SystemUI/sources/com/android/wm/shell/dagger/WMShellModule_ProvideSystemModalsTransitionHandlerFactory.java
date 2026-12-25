package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideSystemModalsTransitionHandlerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider contextProvider;
    private final Provider desktopModeCompatPolicyProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideSystemModalsTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
        this.animExecutorProvider = provider3;
        this.shellInitProvider = provider4;
        this.transitionsProvider = provider5;
        this.desktopUserRepositoriesProvider = provider6;
        this.desktopModeCompatPolicyProvider = provider7;
        this.desktopStateProvider = provider8;
    }

    public static WMShellModule_ProvideSystemModalsTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideSystemModalsTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static Optional<SystemModalsTransitionHandler> provideSystemModalsTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState) {
        Optional<SystemModalsTransitionHandler> optionalProvideSystemModalsTransitionHandler = WMShellModule.provideSystemModalsTransitionHandler(context, shellExecutor, shellExecutor2, shellInit, transitions, desktopUserRepositories, desktopModeCompatPolicy, desktopState);
        optionalProvideSystemModalsTransitionHandler.getClass();
        return optionalProvideSystemModalsTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<SystemModalsTransitionHandler> get() {
        return provideSystemModalsTransitionHandler((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesktopModeCompatPolicy) this.desktopModeCompatPolicyProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
