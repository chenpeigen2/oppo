package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleController;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LetterboxModule_ProvideDelegateLetterboxTransitionObserverFactory implements Factory {
    private final Provider letterboxLifecycleControllerProvider;
    private final Provider letterboxLifecycleEventFactoryProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private LetterboxModule_ProvideDelegateLetterboxTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.letterboxLifecycleControllerProvider = provider3;
        this.letterboxLifecycleEventFactoryProvider = provider4;
    }

    public static LetterboxModule_ProvideDelegateLetterboxTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new LetterboxModule_ProvideDelegateLetterboxTransitionObserverFactory(provider, provider2, provider3, provider4);
    }

    public static DelegateLetterboxTransitionObserver provideDelegateLetterboxTransitionObserver(ShellInit shellInit, Transitions transitions, LetterboxLifecycleController letterboxLifecycleController, LetterboxLifecycleEventFactory letterboxLifecycleEventFactory) {
        DelegateLetterboxTransitionObserver delegateLetterboxTransitionObserverProvideDelegateLetterboxTransitionObserver = LetterboxModule.provideDelegateLetterboxTransitionObserver(shellInit, transitions, letterboxLifecycleController, letterboxLifecycleEventFactory);
        delegateLetterboxTransitionObserverProvideDelegateLetterboxTransitionObserver.getClass();
        return delegateLetterboxTransitionObserverProvideDelegateLetterboxTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DelegateLetterboxTransitionObserver get() {
        return provideDelegateLetterboxTransitionObserver((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (LetterboxLifecycleController) this.letterboxLifecycleControllerProvider.get(), (LetterboxLifecycleEventFactory) this.letterboxLifecycleEventFactoryProvider.get());
    }
}
