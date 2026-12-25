package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.logging.UiEventLogger;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.dagger.hierarchy.ContainerHierarchyDependency;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDragAndDropControllerFactory implements Factory {
    private final Provider bubbleFeatureConfigProvider;
    private final Provider containerHierarchyDependencyProvider;
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider dragToBubbleControllerLazyProvider;
    private final Provider globalDragListenerProvider;
    private final Provider iconProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;
    private final Provider uiEventLoggerProvider;

    private WMShellModule_ProvideDragAndDropControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.shellCommandHandlerProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
        this.displayControllerProvider = provider6;
        this.uiEventLoggerProvider = provider7;
        this.iconProvider = provider8;
        this.globalDragListenerProvider = provider9;
        this.transitionsProvider = provider10;
        this.dragToBubbleControllerLazyProvider = provider11;
        this.mainExecutorProvider = provider12;
        this.desktopStateProvider = provider13;
        this.bubbleFeatureConfigProvider = provider14;
        this.containerHierarchyDependencyProvider = provider15;
    }

    public static WMShellModule_ProvideDragAndDropControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        return new WMShellModule_ProvideDragAndDropControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static DragAndDropController provideDragAndDropController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, UiEventLogger uiEventLogger, IconProvider iconProvider, GlobalDragListener globalDragListener, Transitions transitions, Lazy lazy, ShellExecutor shellExecutor, DesktopState desktopState, BubbleFeatureConfig bubbleFeatureConfig, Optional<ContainerHierarchyDependency> optional) {
        DragAndDropController dragAndDropControllerProvideDragAndDropController = WMShellModule.provideDragAndDropController(context, shellInit, shellController, shellCommandHandler, shellTaskOrganizer, displayController, uiEventLogger, iconProvider, globalDragListener, transitions, lazy, shellExecutor, desktopState, bubbleFeatureConfig, optional);
        dragAndDropControllerProvideDragAndDropController.getClass();
        return dragAndDropControllerProvideDragAndDropController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DragAndDropController get() {
        return provideDragAndDropController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (UiEventLogger) this.uiEventLoggerProvider.get(), (IconProvider) this.iconProvider.get(), (GlobalDragListener) this.globalDragListenerProvider.get(), (Transitions) this.transitionsProvider.get(), DoubleCheck.lazy(this.dragToBubbleControllerLazyProvider), (ShellExecutor) this.mainExecutorProvider.get(), (DesktopState) this.desktopStateProvider.get(), (BubbleFeatureConfig) this.bubbleFeatureConfigProvider.get(), (Optional) this.containerHierarchyDependencyProvider.get());
    }
}
