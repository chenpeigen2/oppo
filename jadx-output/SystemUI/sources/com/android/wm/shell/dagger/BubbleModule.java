package com.android.wm.shell.dagger;

import android.annotation.NonNull;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.os.Handler;
import android.os.UserManager;
import android.view.IWindowManager;
import android.view.WindowManager;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.policy.FoldLockSettingsObserver;
import com.android.internal.statusbar.IStatusBarService;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleDataRepository;
import com.android.wm.shell.bubbles.BubbleEducationController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.BubbleHelperImpl;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleResizabilityChecker;
import com.android.wm.shell.bubbles.BubbleRootTask;
import com.android.wm.shell.bubbles.BubbleTaskUnfoldTransitionMerger;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.appinfo.PackageManagerBubbleAppInfoProvider;
import com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserver;
import com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserverImpl;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import com.android.wm.shell.bubbles.storage.BubblePersistentRepository;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.bubbles.user.data.BubbleUserResolver;
import com.android.wm.shell.bubbles.user.data.UserManagerBubbleUserResolver;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewRootTask;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import dagger.Lazy;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BubbleModule {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BubbleTaskUnfoldTransitionMerger lambda$provideBubbleTaskUnfoldTransitionMerger$0(BubbleController bubbleController) {
        return bubbleController;
    }

    @WMSingleton
    public static BubbleController provideBubbleController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, BubbleData bubbleData, BubbleTransitions bubbleTransitions, FloatingContentCoordinator floatingContentCoordinator, IStatusBarService iStatusBarService, WindowManager windowManager, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, UserManager userManager, LauncherApps launcherApps, TaskStackListenerImpl taskStackListenerImpl, BubbleLogger bubbleLogger, ShellTaskOrganizer shellTaskOrganizer, BubblePositioner bubblePositioner, DisplayController displayController, @DynamicOverride Optional<OneHandedController> optional, DragAndDropController dragAndDropController, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler, @ShellBackgroundThread ShellExecutor shellExecutor2, @Bubbles TaskViewTransitions taskViewTransitions, Transitions transitions, SyncTransactionQueue syncTransactionQueue, IWindowManager iWindowManager, HomeIntentProvider homeIntentProvider, Lazy lazy, @NonNull Optional<ShellUnfoldProgressProvider> optional2, BubblesFoldLockSettingsObserver bubblesFoldLockSettingsObserver, BubbleSessionTracker bubbleSessionTracker, BubbleViewInfoTask.Factory factory, BubbleHelper bubbleHelper, BubbleFeatureConfig bubbleFeatureConfig) {
        return new BubbleController(context, shellInit, shellCommandHandler, shellController, bubbleData, null, floatingContentCoordinator, new BubbleDataRepository(launcherApps, shellExecutor, shellExecutor2, new BubblePersistentRepository(context)), bubbleTransitions, iStatusBarService, windowManager, displayInsetsController, displayImeController, userManager, launcherApps, bubbleLogger, taskStackListenerImpl, shellTaskOrganizer, bubblePositioner, displayController, optional, dragAndDropController, shellExecutor, handler, shellExecutor2, taskViewTransitions, transitions, syncTransactionQueue, iWindowManager, new BubbleResizabilityChecker(), homeIntentProvider, lazy, optional2, bubblesFoldLockSettingsObserver, bubbleSessionTracker, factory, bubbleHelper, bubbleFeatureConfig);
    }

    @WMSingleton
    public static BubbleData provideBubbleData(Context context, BubbleLogger bubbleLogger, BubblePositioner bubblePositioner, BubbleEducationController bubbleEducationController, BubbleAppInfoProvider bubbleAppInfoProvider, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2) {
        return new BubbleData(context, bubbleLogger, bubblePositioner, bubbleEducationController, bubbleAppInfoProvider, shellExecutor, shellExecutor2);
    }

    @WMSingleton
    public static BubbleEducationController provideBubbleEducationProvider(Context context) {
        return new BubbleEducationController(context);
    }

    @WMSingleton
    @Bubbles
    public static InstanceIdSequence provideBubbleInstanceIdSequence() {
        return new InstanceIdSequence(Integer.MAX_VALUE);
    }

    @WMSingleton
    public static BubblePositioner provideBubblePositioner(Context context, WindowManager windowManager) {
        return new BubblePositioner(context, windowManager);
    }

    @WMSingleton
    public static Optional<BubbleTaskUnfoldTransitionMerger> provideBubbleTaskUnfoldTransitionMerger(Optional<BubbleController> optional) {
        return optional.map(new BubbleModule$$ExternalSyntheticLambda0());
    }

    @WMSingleton
    public static BubbleTransitions provideBubbleTransitions(@NonNull Context context, @NonNull Transitions transitions, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull TaskViewRepository taskViewRepository, @NonNull BubbleData bubbleData, @NonNull @Bubbles TaskViewTransitions taskViewTransitions, @NonNull BubbleViewInfoTask.Factory factory, @NonNull BubbleHelper bubbleHelper) {
        return new BubbleTransitions(context, transitions, shellTaskOrganizer, taskViewRepository, bubbleData, taskViewTransitions, factory, bubbleHelper);
    }

    @Bubbles
    public static Optional<TaskViewRootTask> provideBubblesTaskViewRootTask(BubbleRootTask bubbleRootTask) {
        return Optional.of(bubbleRootTask);
    }

    @WMSingleton
    @Bubbles
    public static TaskViewTransitions provideBubblesTaskViewTransitions(@NonNull Transitions transitions, @NonNull TaskViewRepository taskViewRepository, @NonNull ShellTaskOrganizer shellTaskOrganizer, Optional<BubbleHelper> optional, @Bubbles Optional<TaskViewRootTask> optional2) {
        return new TaskViewTransitions(transitions, taskViewRepository, shellTaskOrganizer, optional, optional2);
    }

    @WMSingleton
    @Bubbles
    public static FoldLockSettingsObserver provideFoldLockSettingsObserver(Context context, @ShellMainThread Handler handler) {
        FoldLockSettingsObserver foldLockSettingsObserver = new FoldLockSettingsObserver(handler, context);
        foldLockSettingsObserver.register();
        return foldLockSettingsObserver;
    }

    @WMSingleton
    public static BubbleFeatureConfig providesBubbleFeatureConfig(Context context, DesktopState desktopState) {
        return new BubbleFeatureConfigImpl(context, desktopState);
    }

    public abstract BubbleAppInfoProvider bindBubbleAppInfoProvider(PackageManagerBubbleAppInfoProvider packageManagerBubbleAppInfoProvider);

    public abstract BubbleSessionTracker bindBubbleSessionTracker(BubbleSessionTrackerImpl bubbleSessionTrackerImpl);

    public abstract BubblesFoldLockSettingsObserver bindBubblesFoldLockSettingsObserver(BubblesFoldLockSettingsObserverImpl bubblesFoldLockSettingsObserverImpl);

    public abstract BubbleUserResolver bindUserResolver(UserManagerBubbleUserResolver userManagerBubbleUserResolver);

    @WMSingleton
    public abstract BubbleHelper provideBubbleHelper(BubbleHelperImpl bubbleHelperImpl);
}
