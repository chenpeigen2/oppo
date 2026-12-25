package com.android.wm.shell.dagger;

import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideRemoteTransitionsFactory implements Factory {
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideRemoteTransitionsFactory(Provider provider) {
        this.transitionsProvider = provider;
    }

    public static WMShellBaseModule_ProvideRemoteTransitionsFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideRemoteTransitionsFactory(provider);
    }

    public static ShellTransitions provideRemoteTransitions(Transitions transitions) {
        ShellTransitions shellTransitionsProvideRemoteTransitions = WMShellBaseModule.provideRemoteTransitions(transitions);
        shellTransitionsProvideRemoteTransitions.getClass();
        return shellTransitionsProvideRemoteTransitions;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellTransitions get() {
        return provideRemoteTransitions((Transitions) this.transitionsProvider.get());
    }
}
