package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.LetterboxControllerStrategy;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LetterboxModule_ProvideLetterboxLifecycleControllerFactory implements Factory {
    private final Provider letterboxControllerProvider;
    private final Provider letterboxControllerStrategyProvider;

    private LetterboxModule_ProvideLetterboxLifecycleControllerFactory(Provider provider, Provider provider2) {
        this.letterboxControllerProvider = provider;
        this.letterboxControllerStrategyProvider = provider2;
    }

    public static LetterboxModule_ProvideLetterboxLifecycleControllerFactory create(Provider provider, Provider provider2) {
        return new LetterboxModule_ProvideLetterboxLifecycleControllerFactory(provider, provider2);
    }

    public static LetterboxLifecycleController provideLetterboxLifecycleController(MixedLetterboxController mixedLetterboxController, LetterboxControllerStrategy letterboxControllerStrategy) {
        LetterboxLifecycleController letterboxLifecycleControllerProvideLetterboxLifecycleController = LetterboxModule.provideLetterboxLifecycleController(mixedLetterboxController, letterboxControllerStrategy);
        letterboxLifecycleControllerProvideLetterboxLifecycleController.getClass();
        return letterboxLifecycleControllerProvideLetterboxLifecycleController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxLifecycleController get() {
        return provideLetterboxLifecycleController((MixedLetterboxController) this.letterboxControllerProvider.get(), (LetterboxControllerStrategy) this.letterboxControllerStrategyProvider.get());
    }
}
