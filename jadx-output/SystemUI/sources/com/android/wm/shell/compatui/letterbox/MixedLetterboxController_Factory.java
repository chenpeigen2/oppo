package com.android.wm.shell.compatui.letterbox;

import com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersLetterboxController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MixedLetterboxController_Factory implements Factory {
    private final Provider controllerStrategyProvider;
    private final Provider inputControllerProvider;
    private final Provider letterboxConfigurationProvider;
    private final Provider multipleSurfaceControllerProvider;
    private final Provider roundedCornersControllerProvider;
    private final Provider singleSurfaceControllerProvider;

    private MixedLetterboxController_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.letterboxConfigurationProvider = provider;
        this.singleSurfaceControllerProvider = provider2;
        this.multipleSurfaceControllerProvider = provider3;
        this.controllerStrategyProvider = provider4;
        this.inputControllerProvider = provider5;
        this.roundedCornersControllerProvider = provider6;
    }

    public static MixedLetterboxController_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new MixedLetterboxController_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static MixedLetterboxController newInstance(LetterboxConfiguration letterboxConfiguration, SingleSurfaceLetterboxController singleSurfaceLetterboxController, MultiSurfaceLetterboxController multiSurfaceLetterboxController, LetterboxControllerStrategy letterboxControllerStrategy, LetterboxInputController letterboxInputController, RoundedCornersLetterboxController roundedCornersLetterboxController) {
        return new MixedLetterboxController(letterboxConfiguration, singleSurfaceLetterboxController, multiSurfaceLetterboxController, letterboxControllerStrategy, letterboxInputController, roundedCornersLetterboxController);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MixedLetterboxController get() {
        return newInstance((LetterboxConfiguration) this.letterboxConfigurationProvider.get(), (SingleSurfaceLetterboxController) this.singleSurfaceControllerProvider.get(), (MultiSurfaceLetterboxController) this.multipleSurfaceControllerProvider.get(), (LetterboxControllerStrategy) this.controllerStrategyProvider.get(), (LetterboxInputController) this.inputControllerProvider.get(), (RoundedCornersLetterboxController) this.roundedCornersControllerProvider.get());
    }
}
