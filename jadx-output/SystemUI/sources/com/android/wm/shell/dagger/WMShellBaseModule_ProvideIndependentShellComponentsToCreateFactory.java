package com.android.wm.shell.dagger;

import com.android.wm.shell.ProtoLogController;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.freeform.FreeformComponents;
import com.android.wm.shell.fullscreen.FullscreenTaskListener;
import com.android.wm.shell.hidedisplaycutout.HideDisplayCutoutController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.transition.InteractiveTasksTransitionObserver;
import com.android.wm.shell.transition.MixedTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideIndependentShellComponentsToCreateFactory implements Factory {
    private final Provider activityEmbeddingOptionalProvider;
    private final Provider appHandlesOptionalProvider;
    private final Provider appZoomOutControllerOptionalProvider;
    private final Provider bubblesOptionalProvider;
    private final Provider displayControllerProvider;
    private final Provider displayImeControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider freeformComponentsProvider;
    private final Provider fullscreenTaskListenerProvider;
    private final Provider hideDisplayCutoutControllerOptionalProvider;
    private final Provider hierarchyCreateTriggerProvider;
    private final Provider mixedTransitionHandlerProvider;
    private final Provider oneHandedControllerOptionalProvider;
    private final Provider overriddenCreateTriggerProvider;
    private final Provider protoLogControllerProvider;
    private final Provider recentTasksOptionalProvider;
    private final Provider recentsTransitionHandlerOptionalProvider;
    private final Provider resumedTaskTransitionObserverProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splitScreenOptionalProvider;
    private final Provider startingWindowProvider;
    private final Provider transitionsProvider;
    private final Provider unfoldAnimationControllerProvider;
    private final Provider unfoldTransitionHandlerProvider;

    private WMShellBaseModule_ProvideIndependentShellComponentsToCreateFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24) {
        this.displayControllerProvider = provider;
        this.displayImeControllerProvider = provider2;
        this.displayInsetsControllerProvider = provider3;
        this.shellTaskOrganizerProvider = provider4;
        this.resumedTaskTransitionObserverProvider = provider5;
        this.bubblesOptionalProvider = provider6;
        this.splitScreenOptionalProvider = provider7;
        this.fullscreenTaskListenerProvider = provider8;
        this.unfoldAnimationControllerProvider = provider9;
        this.unfoldTransitionHandlerProvider = provider10;
        this.freeformComponentsProvider = provider11;
        this.recentTasksOptionalProvider = provider12;
        this.recentsTransitionHandlerOptionalProvider = provider13;
        this.oneHandedControllerOptionalProvider = provider14;
        this.appZoomOutControllerOptionalProvider = provider15;
        this.appHandlesOptionalProvider = provider16;
        this.hideDisplayCutoutControllerOptionalProvider = provider17;
        this.activityEmbeddingOptionalProvider = provider18;
        this.mixedTransitionHandlerProvider = provider19;
        this.transitionsProvider = provider20;
        this.startingWindowProvider = provider21;
        this.protoLogControllerProvider = provider22;
        this.overriddenCreateTriggerProvider = provider23;
        this.hierarchyCreateTriggerProvider = provider24;
    }

    public static WMShellBaseModule_ProvideIndependentShellComponentsToCreateFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24) {
        return new WMShellBaseModule_ProvideIndependentShellComponentsToCreateFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24);
    }

    public static Object provideIndependentShellComponentsToCreate(DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, ShellTaskOrganizer shellTaskOrganizer, Optional<InteractiveTasksTransitionObserver> optional, Optional<BubbleController> optional2, Optional<SplitScreenController> optional3, FullscreenTaskListener fullscreenTaskListener, Optional<UnfoldAnimationController> optional4, Optional<UnfoldTransitionHandler> optional5, Optional<FreeformComponents> optional6, Optional<RecentTasksController> optional7, Optional<RecentsTransitionHandler> optional8, Optional<OneHandedController> optional9, Optional<AppZoomOutController> optional10, Optional<AppHandles> optional11, Optional<HideDisplayCutoutController> optional12, Optional<ActivityEmbeddingController> optional13, Optional<MixedTransitionHandler> optional14, Transitions transitions, StartingWindowController startingWindowController, ProtoLogController protoLogController, Optional<Object> optional15, Optional<Object> optional16) {
        Object objProvideIndependentShellComponentsToCreate = WMShellBaseModule.provideIndependentShellComponentsToCreate(displayController, displayImeController, displayInsetsController, shellTaskOrganizer, optional, optional2, optional3, fullscreenTaskListener, optional4, optional5, optional6, optional7, optional8, optional9, optional10, optional11, optional12, optional13, optional14, transitions, startingWindowController, protoLogController, optional15, optional16);
        objProvideIndependentShellComponentsToCreate.getClass();
        return objProvideIndependentShellComponentsToCreate;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Object get() {
        return provideIndependentShellComponentsToCreate((DisplayController) this.displayControllerProvider.get(), (DisplayImeController) this.displayImeControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Optional) this.resumedTaskTransitionObserverProvider.get(), (Optional) this.bubblesOptionalProvider.get(), (Optional) this.splitScreenOptionalProvider.get(), (FullscreenTaskListener) this.fullscreenTaskListenerProvider.get(), (Optional) this.unfoldAnimationControllerProvider.get(), (Optional) this.unfoldTransitionHandlerProvider.get(), (Optional) this.freeformComponentsProvider.get(), (Optional) this.recentTasksOptionalProvider.get(), (Optional) this.recentsTransitionHandlerOptionalProvider.get(), (Optional) this.oneHandedControllerOptionalProvider.get(), (Optional) this.appZoomOutControllerOptionalProvider.get(), (Optional) this.appHandlesOptionalProvider.get(), (Optional) this.hideDisplayCutoutControllerOptionalProvider.get(), (Optional) this.activityEmbeddingOptionalProvider.get(), (Optional) this.mixedTransitionHandlerProvider.get(), (Transitions) this.transitionsProvider.get(), (StartingWindowController) this.startingWindowProvider.get(), (ProtoLogController) this.protoLogControllerProvider.get(), (Optional) this.overriddenCreateTriggerProvider.get(), (Optional) this.hierarchyCreateTriggerProvider.get());
    }
}
