package com.android.wm.shell.dagger;

import com.android.wm.shell.bubbles.BubbleRootTask;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.common.QuitFocusedAppKeyGestureHandler;
import com.android.wm.shell.compatui.api.CompatUISharedRepositoryCleanUp;
import com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver;
import com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxCleanupAdapter;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskListenerAdapter;
import com.android.wm.shell.crashhandling.ShellCrashHandler;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.desktopmode.DesktopModeShellCommandHandler;
import com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler;
import com.android.wm.shell.desktopmode.api.impl.DesktopModeAidlProvider;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.desktopmode.education.AppToWebEducationController;
import com.android.wm.shell.draganddrop.DragAndDropController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideIndependentShellComponentsToCreateFactory implements Factory {
    private final Provider appToWebEducationControllerProvider;
    private final Provider bubbleRootTaskProvider;
    private final Provider clientFullscreenRequestControllerProvider;
    private final Provider compatUISharedStateManagerProvider;
    private final Provider desktopDisplayEventHandlerProvider;
    private final Provider desktopImeHandlerProvider;
    private final Provider desktopModeAidlProvider;
    private final Provider desktopModeKeyGestureHandlerProvider;
    private final Provider desktopModeShellCommandHandlerProvider;
    private final Provider desktopTasksTransitionHandlerProvider;
    private final Provider displayDisconnectTransitionHandlerProvider;
    private final Provider dragAndDropControllerProvider;
    private final Provider letterboxCleanupAdapterProvider;
    private final Provider letterboxCommandHandlerProvider;
    private final Provider letterboxTaskListenerAdapterProvider;
    private final Provider letterboxTransitionObserverProvider;
    private final Provider quitFocusedAppKeyGestureHandlerProvider;
    private final Provider shellCrashHandlerProvider;
    private final Provider systemModalsTransitionHandlerProvider;

    private WMShellModule_ProvideIndependentShellComponentsToCreateFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19) {
        this.dragAndDropControllerProvider = provider;
        this.letterboxTransitionObserverProvider = provider2;
        this.letterboxCommandHandlerProvider = provider3;
        this.letterboxTaskListenerAdapterProvider = provider4;
        this.letterboxCleanupAdapterProvider = provider5;
        this.compatUISharedStateManagerProvider = provider6;
        this.clientFullscreenRequestControllerProvider = provider7;
        this.desktopDisplayEventHandlerProvider = provider8;
        this.desktopModeKeyGestureHandlerProvider = provider9;
        this.systemModalsTransitionHandlerProvider = provider10;
        this.displayDisconnectTransitionHandlerProvider = provider11;
        this.desktopImeHandlerProvider = provider12;
        this.shellCrashHandlerProvider = provider13;
        this.appToWebEducationControllerProvider = provider14;
        this.quitFocusedAppKeyGestureHandlerProvider = provider15;
        this.bubbleRootTaskProvider = provider16;
        this.desktopModeAidlProvider = provider17;
        this.desktopTasksTransitionHandlerProvider = provider18;
        this.desktopModeShellCommandHandlerProvider = provider19;
    }

    public static WMShellModule_ProvideIndependentShellComponentsToCreateFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19) {
        return new WMShellModule_ProvideIndependentShellComponentsToCreateFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19);
    }

    public static Object provideIndependentShellComponentsToCreate(DragAndDropController dragAndDropController, DelegateLetterboxTransitionObserver delegateLetterboxTransitionObserver, LetterboxCommandHandler letterboxCommandHandler, LetterboxTaskListenerAdapter letterboxTaskListenerAdapter, LetterboxCleanupAdapter letterboxCleanupAdapter, Optional<CompatUISharedRepositoryCleanUp> optional, Optional<ClientFullscreenRequestController> optional2, Optional<DesktopDisplayEventHandler> optional3, Optional<DesktopModeKeyGestureHandler> optional4, Optional<SystemModalsTransitionHandler> optional5, Optional<DisplayDisconnectTransitionHandler> optional6, Optional<DesktopImeHandler> optional7, ShellCrashHandler shellCrashHandler, AppToWebEducationController appToWebEducationController, QuitFocusedAppKeyGestureHandler quitFocusedAppKeyGestureHandler, BubbleRootTask bubbleRootTask, DesktopModeAidlProvider desktopModeAidlProvider, DesktopTasksTransitionHandler desktopTasksTransitionHandler, DesktopModeShellCommandHandler desktopModeShellCommandHandler) {
        Object objProvideIndependentShellComponentsToCreate = WMShellModule.provideIndependentShellComponentsToCreate(dragAndDropController, delegateLetterboxTransitionObserver, letterboxCommandHandler, letterboxTaskListenerAdapter, letterboxCleanupAdapter, optional, optional2, optional3, optional4, optional5, optional6, optional7, shellCrashHandler, appToWebEducationController, quitFocusedAppKeyGestureHandler, bubbleRootTask, desktopModeAidlProvider, desktopTasksTransitionHandler, desktopModeShellCommandHandler);
        objProvideIndependentShellComponentsToCreate.getClass();
        return objProvideIndependentShellComponentsToCreate;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Object get() {
        return provideIndependentShellComponentsToCreate((DragAndDropController) this.dragAndDropControllerProvider.get(), (DelegateLetterboxTransitionObserver) this.letterboxTransitionObserverProvider.get(), (LetterboxCommandHandler) this.letterboxCommandHandlerProvider.get(), (LetterboxTaskListenerAdapter) this.letterboxTaskListenerAdapterProvider.get(), (LetterboxCleanupAdapter) this.letterboxCleanupAdapterProvider.get(), (Optional) this.compatUISharedStateManagerProvider.get(), (Optional) this.clientFullscreenRequestControllerProvider.get(), (Optional) this.desktopDisplayEventHandlerProvider.get(), (Optional) this.desktopModeKeyGestureHandlerProvider.get(), (Optional) this.systemModalsTransitionHandlerProvider.get(), (Optional) this.displayDisconnectTransitionHandlerProvider.get(), (Optional) this.desktopImeHandlerProvider.get(), (ShellCrashHandler) this.shellCrashHandlerProvider.get(), (AppToWebEducationController) this.appToWebEducationControllerProvider.get(), (QuitFocusedAppKeyGestureHandler) this.quitFocusedAppKeyGestureHandlerProvider.get(), (BubbleRootTask) this.bubbleRootTaskProvider.get(), (DesktopModeAidlProvider) this.desktopModeAidlProvider.get(), (DesktopTasksTransitionHandler) this.desktopTasksTransitionHandlerProvider.get(), (DesktopModeShellCommandHandler) this.desktopModeShellCommandHandlerProvider.get());
    }
}
