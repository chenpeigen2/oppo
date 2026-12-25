package com.android.wm.shell.dagger;

import android.annotation.Nullable;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.NormalAppLayerHandler;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.MixedTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideMixedTransitionHandlerFactory implements Factory {
    private final Provider activityEmbeddingControllerProvider;
    private final Provider bubbleHelperProvider;
    private final Provider bubbleTransitionsProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopTasksTransitionHandlerProvider;
    private final Provider keyguardTransitionHandlerProvider;
    private final Provider normalAppLayerHandlerProvider;
    private final Provider pinnedLayerHandlerProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipTransitionControllerProvider;
    private final Provider recentsTransitionHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider splitScreenOptionalProvider;
    private final Provider transitionsProvider;
    private final Provider unfoldHandlerProvider;

    private WMShellModule_ProvideMixedTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        this.shellInitProvider = provider;
        this.splitScreenOptionalProvider = provider2;
        this.pipTransitionControllerProvider = provider3;
        this.pipSchedulerProvider = provider4;
        this.normalAppLayerHandlerProvider = provider5;
        this.pinnedLayerHandlerProvider = provider6;
        this.recentsTransitionHandlerProvider = provider7;
        this.keyguardTransitionHandlerProvider = provider8;
        this.desktopTasksControllerProvider = provider9;
        this.desktopTasksTransitionHandlerProvider = provider10;
        this.unfoldHandlerProvider = provider11;
        this.activityEmbeddingControllerProvider = provider12;
        this.bubbleTransitionsProvider = provider13;
        this.bubbleHelperProvider = provider14;
        this.transitionsProvider = provider15;
    }

    public static WMShellModule_ProvideMixedTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        return new WMShellModule_ProvideMixedTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static MixedTransitionHandler provideMixedTransitionHandler(ShellInit shellInit, Optional<SplitScreenController> optional, @Nullable PipTransitionController pipTransitionController, PipScheduler pipScheduler, Optional<NormalAppLayerHandler> optional2, Optional<PinnedLayerHandler> optional3, Optional<RecentsTransitionHandler> optional4, KeyguardTransitionHandler keyguardTransitionHandler, Optional<DesktopTasksController> optional5, DesktopTasksTransitionHandler desktopTasksTransitionHandler, Optional<UnfoldTransitionHandler> optional6, Optional<ActivityEmbeddingController> optional7, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper, Transitions transitions) {
        MixedTransitionHandler mixedTransitionHandlerProvideMixedTransitionHandler = WMShellModule.provideMixedTransitionHandler(shellInit, optional, pipTransitionController, pipScheduler, optional2, optional3, optional4, keyguardTransitionHandler, optional5, desktopTasksTransitionHandler, optional6, optional7, bubbleTransitions, bubbleHelper, transitions);
        mixedTransitionHandlerProvideMixedTransitionHandler.getClass();
        return mixedTransitionHandlerProvideMixedTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MixedTransitionHandler get() {
        return provideMixedTransitionHandler((ShellInit) this.shellInitProvider.get(), (Optional) this.splitScreenOptionalProvider.get(), (PipTransitionController) this.pipTransitionControllerProvider.get(), (PipScheduler) this.pipSchedulerProvider.get(), (Optional) this.normalAppLayerHandlerProvider.get(), (Optional) this.pinnedLayerHandlerProvider.get(), (Optional) this.recentsTransitionHandlerProvider.get(), (KeyguardTransitionHandler) this.keyguardTransitionHandlerProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (DesktopTasksTransitionHandler) this.desktopTasksTransitionHandlerProvider.get(), (Optional) this.unfoldHandlerProvider.get(), (Optional) this.activityEmbeddingControllerProvider.get(), (BubbleTransitions) this.bubbleTransitionsProvider.get(), (BubbleHelper) this.bubbleHelperProvider.get(), (Transitions) this.transitionsProvider.get());
    }
}
