package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityOptions;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.UserHandle;
import android.util.ArraySet;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Display;
import android.view.IRemoteAnimationRunner;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.RemoteAnimationAdapter;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.window.IRemoteTransition;
import android.window.RemoteTransition;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.function.TriConsumer;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.animation.RemoteAnimationRunnerCompat;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.DockStateReader;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.api.CompatUIEvent;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUIRequest;
import com.android.wm.shell.compatui.api.CompatUITypeUtils;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import com.android.wm.shell.compatui.impl.CompatUIRequests;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CompatUIController implements DisplayController.OnDisplaysChangedListener, DisplayImeController.ImePositionProcessor, KeyguardChangeListener, CompatUIHandler {
    private static final int DISAPPEAR_DELAY_MS = 5000;
    private static final String TAG = "CompatUIController";

    @Nullable
    private LetterboxEduWindowManager mActiveLetterboxEduLayout;

    @Nullable
    private ReachabilityEduWindowManager mActiveReachabilityEduLayout;

    @NonNull
    private Lazy mActivityTransitionAnimatorLazy;

    @Nullable
    private Consumer<CompatUIEvent> mCallback;

    @NonNull
    private final CompatUIConfiguration mCompatUIConfiguration;

    @NonNull
    private final CompatUIShellCommandHandler mCompatUIShellCommandHandler;

    @NonNull
    private final CompatUIStatusManager mCompatUIStatusManager;

    @NonNull
    private final Context mContext;

    @NonNull
    private final DesktopState mDesktopState;

    @NonNull
    private final Optional<DesktopUserRepositories> mDesktopUserRepositories;

    @NonNull
    private final Function<Integer, Integer> mDisappearTimeSupplier;

    @NonNull
    private final DisplayController mDisplayController;

    @NonNull
    private final DisplayInsetsController mDisplayInsetsController;

    @NonNull
    private final DockStateReader mDockStateReader;
    private CompatUIControllerExt mExtImpl;

    @NonNull
    private final DisplayImeController mImeController;
    private boolean mIsFirstReachabilityEducationRunning;
    private boolean mIsInDesktopMode;
    private boolean mKeyguardShowing;

    @NonNull
    private final ShellExecutor mMainExecutor;

    @NonNull
    private final ShellController mShellController;

    @NonNull
    private Lazy mStartingWindowController;

    @NonNull
    private final SyncTransactionQueue mSyncQueue;
    private int mTopActivityTaskId;

    @NonNull
    private final Lazy mTransitionsLazy;

    @Nullable
    private UserAspectRatioSettingsWindowManager mUserAspectRatioSettingsLayout;
    private final Set<Integer> mDisplaysWithIme = new ArraySet(1);
    private final SparseArray<PerDisplayOnInsetsChangedListener> mOnInsetsChangedListeners = new SparseArray<>(0);
    private final SparseArray<CompatUIWindowManager> mActiveCompatLayouts = new SparseArray<>(0);
    private final SparseArray<RestartDialogWindowManager> mTaskIdToRestartDialogWindowManagerMap = new SparseArray<>(0);
    private final SparseArray<CompatUIInfo> mTaskIdToCompatUIInfoMap = new SparseArray<>(0);
    private Set<Integer> mSetOfTaskIdsShowingRestartDialog = new HashSet();
    private final SparseArray<WeakReference<Context>> mDisplayContextCache = new SparseArray<>(0);
    private boolean mHasShownUserAspectRatioSettingsButton = false;

    @NonNull
    private final CompatUIHintsState mCompatUIHintsState = new CompatUIHintsState();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class CompatUIHintsState {
        boolean mHasShownSizeCompatHint;
        boolean mHasShownUserAspectRatioSettingsButtonHint;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PerDisplayOnInsetsChangedListener implements DisplayInsetsController.OnInsetsChangedListener {
        final int mDisplayId;
        final InsetsState mInsetsState = new InsetsState();

        public PerDisplayOnInsetsChangedListener(int i) {
            this.mDisplayId = i;
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(InsetsState insetsState) {
            if (this.mInsetsState.equals(insetsState)) {
                return;
            }
            this.mInsetsState.set(insetsState);
            CompatUIController.this.updateDisplayLayout(this.mDisplayId);
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
            insetsChanged(insetsState);
        }

        public void register() {
            CompatUIController.this.mDisplayInsetsController.addInsetsChangedListener(this.mDisplayId, this);
        }

        public void unregister() {
            CompatUIController.this.mDisplayInsetsController.removeInsetsChangedListener(this.mDisplayId, this);
        }
    }

    public CompatUIController(@NonNull Context context, @NonNull ShellInit shellInit, @NonNull ShellController shellController, @NonNull DisplayController displayController, @NonNull DisplayInsetsController displayInsetsController, @NonNull DisplayImeController displayImeController, @NonNull SyncTransactionQueue syncTransactionQueue, @NonNull ShellExecutor shellExecutor, @NonNull Lazy lazy, @NonNull DockStateReader dockStateReader, @NonNull CompatUIConfiguration compatUIConfiguration, @NonNull CompatUIShellCommandHandler compatUIShellCommandHandler, @NonNull AccessibilityManager accessibilityManager, @NonNull CompatUIStatusManager compatUIStatusManager, @NonNull Optional<DesktopUserRepositories> optional, @NonNull DesktopState desktopState, @NonNull Lazy lazy2, @NonNull Lazy lazy3) {
        this.mContext = context;
        this.mShellController = shellController;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mImeController = displayImeController;
        this.mSyncQueue = syncTransactionQueue;
        this.mMainExecutor = shellExecutor;
        this.mTransitionsLazy = lazy;
        this.mDockStateReader = dockStateReader;
        this.mCompatUIConfiguration = compatUIConfiguration;
        this.mCompatUIShellCommandHandler = compatUIShellCommandHandler;
        CompatUIController$$ExternalSyntheticLambda9 compatUIController$$ExternalSyntheticLambda9 = new CompatUIController$$ExternalSyntheticLambda9();
        compatUIController$$ExternalSyntheticLambda9.f$0 = accessibilityManager;
        VarHandle.storeStoreFence();
        this.mDisappearTimeSupplier = compatUIController$$ExternalSyntheticLambda9;
        this.mCompatUIStatusManager = compatUIStatusManager;
        this.mDesktopUserRepositories = optional;
        this.mDesktopState = desktopState;
        this.mActivityTransitionAnimatorLazy = lazy2;
        this.mStartingWindowController = lazy3;
        CompatUIController$$ExternalSyntheticLambda10 compatUIController$$ExternalSyntheticLambda10 = new CompatUIController$$ExternalSyntheticLambda10();
        compatUIController$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(compatUIController$$ExternalSyntheticLambda10, this);
        this.mExtImpl = new CompatUIControllerExt(context, this, shellExecutor, displayController, syncTransactionQueue);
    }

    private void addOnInsetsChangedListener(int i) {
        PerDisplayOnInsetsChangedListener perDisplayOnInsetsChangedListener = new PerDisplayOnInsetsChangedListener(i);
        perDisplayOnInsetsChangedListener.register();
        this.mOnInsetsChangedListeners.put(i, perDisplayOnInsetsChangedListener);
    }

    private void createOrUpdateCompatLayout(@NonNull TaskInfo taskInfo, @Nullable ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        CompatUIWindowManager compatUIWindowManager = this.mActiveCompatLayouts.get(taskInfo.taskId);
        if (compatUIWindowManager != null) {
            if (!compatUIWindowManager.needsToBeRecreated(taskInfo, taskListener) && !this.mIsInDesktopMode) {
                if (compatUIWindowManager.updateCompatInfo(taskInfo, taskListener, showOnDisplay(compatUIWindowManager.getDisplayId()))) {
                    return;
                }
                this.mActiveCompatLayouts.remove(taskInfo.taskId);
                return;
            }
            this.mActiveCompatLayouts.remove(taskInfo.taskId);
            compatUIWindowManager.lambda$onDialogEnterAnimationEnded$0();
        }
        if (this.mIsInDesktopMode || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        CompatUIWindowManager compatUIWindowManagerCreateCompatUiWindowManager = createCompatUiWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        if (compatUIWindowManagerCreateCompatUiWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            this.mActiveCompatLayouts.put(taskInfo.taskId, compatUIWindowManagerCreateCompatUiWindowManager);
        }
    }

    private void createOrUpdateLetterboxEduLayout(@NonNull TaskInfo taskInfo, @Nullable ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        LetterboxEduWindowManager letterboxEduWindowManager = this.mActiveLetterboxEduLayout;
        if (letterboxEduWindowManager != null) {
            if (!letterboxEduWindowManager.needsToBeRecreated(taskInfo, taskListener) && !this.mIsInDesktopMode) {
                LetterboxEduWindowManager letterboxEduWindowManager2 = this.mActiveLetterboxEduLayout;
                if (letterboxEduWindowManager2.updateCompatInfo(taskInfo, taskListener, showOnDisplay(letterboxEduWindowManager2.getDisplayId()))) {
                    return;
                }
                this.mActiveLetterboxEduLayout.lambda$onDialogEnterAnimationEnded$0();
                this.mActiveLetterboxEduLayout = null;
                return;
            }
            this.mActiveLetterboxEduLayout.lambda$onDialogEnterAnimationEnded$0();
            this.mActiveLetterboxEduLayout = null;
        }
        if (this.mIsInDesktopMode || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        LetterboxEduWindowManager letterboxEduWindowManagerCreateLetterboxEduWindowManager = createLetterboxEduWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        if (letterboxEduWindowManagerCreateLetterboxEduWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            LetterboxEduWindowManager letterboxEduWindowManager3 = this.mActiveLetterboxEduLayout;
            if (letterboxEduWindowManager3 != null) {
                letterboxEduWindowManager3.lambda$onDialogEnterAnimationEnded$0();
            }
            this.mActiveLetterboxEduLayout = letterboxEduWindowManagerCreateLetterboxEduWindowManager;
        }
    }

    private void createOrUpdateReachabilityEduLayout(@NonNull TaskInfo taskInfo, @Nullable ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.mActiveReachabilityEduLayout;
        if (reachabilityEduWindowManager != null) {
            if (!reachabilityEduWindowManager.needsToBeRecreated(taskInfo, taskListener) && !this.mIsInDesktopMode) {
                ReachabilityEduWindowManager reachabilityEduWindowManager2 = this.mActiveReachabilityEduLayout;
                if (reachabilityEduWindowManager2.updateCompatInfo(taskInfo, taskListener, showOnDisplay(reachabilityEduWindowManager2.getDisplayId()))) {
                    return;
                }
                this.mActiveReachabilityEduLayout.lambda$onDialogEnterAnimationEnded$0();
                this.mActiveReachabilityEduLayout = null;
                return;
            }
            this.mActiveReachabilityEduLayout.lambda$onDialogEnterAnimationEnded$0();
            this.mActiveReachabilityEduLayout = null;
        }
        if (this.mIsInDesktopMode || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        ReachabilityEduWindowManager reachabilityEduWindowManagerCreateReachabilityEduWindowManager = createReachabilityEduWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        if (reachabilityEduWindowManagerCreateReachabilityEduWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            ReachabilityEduWindowManager reachabilityEduWindowManager3 = this.mActiveReachabilityEduLayout;
            if (reachabilityEduWindowManager3 != null) {
                reachabilityEduWindowManager3.lambda$onDialogEnterAnimationEnded$0();
            }
            this.mActiveReachabilityEduLayout = reachabilityEduWindowManagerCreateReachabilityEduWindowManager;
        }
    }

    private void createOrUpdateRestartDialogLayout(@NonNull TaskInfo taskInfo, @Nullable ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        RestartDialogWindowManager restartDialogWindowManager = this.mTaskIdToRestartDialogWindowManagerMap.get(taskInfo.taskId);
        boolean z = this.mIsInDesktopMode && !taskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        if (restartDialogWindowManager != null) {
            if (!restartDialogWindowManager.needsToBeRecreated(taskInfo, taskListener) && !z) {
                restartDialogWindowManager.setRequestRestartDialog(this.mSetOfTaskIdsShowingRestartDialog.contains(Integer.valueOf(taskInfo.taskId)));
                if (restartDialogWindowManager.updateCompatInfo(taskInfo, taskListener, showOnDisplay(restartDialogWindowManager.getDisplayId()))) {
                    return;
                }
                this.mTaskIdToRestartDialogWindowManagerMap.remove(taskInfo.taskId);
                return;
            }
            this.mTaskIdToRestartDialogWindowManagerMap.remove(taskInfo.taskId);
            restartDialogWindowManager.lambda$onDialogEnterAnimationEnded$0();
        }
        if (z || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        RestartDialogWindowManager restartDialogWindowManagerCreateRestartDialogWindowManager = createRestartDialogWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        restartDialogWindowManagerCreateRestartDialogWindowManager.setRequestRestartDialog(this.mSetOfTaskIdsShowingRestartDialog.contains(Integer.valueOf(taskInfo.taskId)));
        if (restartDialogWindowManagerCreateRestartDialogWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            this.mTaskIdToRestartDialogWindowManagerMap.put(taskInfo.taskId, restartDialogWindowManagerCreateRestartDialogWindowManager);
        }
    }

    private void createOrUpdateUserAspectRatioSettingsLayout(@NonNull TaskInfo taskInfo, @Nullable ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        boolean zOverridesShowAppHandle = this.mDesktopState.overridesShowAppHandle();
        if (doesUserAspectRatioSettingsLayoutExist()) {
            if (!this.mUserAspectRatioSettingsLayout.needsToBeRecreated(taskInfo, taskListener) && !this.mIsInDesktopMode && !zOverridesShowAppHandle) {
                UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mUserAspectRatioSettingsLayout;
                if (userAspectRatioSettingsWindowManager.updateCompatInfo(taskInfo, taskListener, showOnDisplay(userAspectRatioSettingsWindowManager.getDisplayId()))) {
                    return;
                }
                this.mUserAspectRatioSettingsLayout.lambda$onDialogEnterAnimationEnded$0();
                this.mUserAspectRatioSettingsLayout = null;
                return;
            }
            this.mUserAspectRatioSettingsLayout.lambda$onDialogEnterAnimationEnded$0();
            this.mUserAspectRatioSettingsLayout = null;
        }
        if (this.mIsInDesktopMode || zOverridesShowAppHandle || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManagerCreateUserAspectRatioSettingsWindowManager = createUserAspectRatioSettingsWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        if (userAspectRatioSettingsWindowManagerCreateUserAspectRatioSettingsWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            this.mUserAspectRatioSettingsLayout = userAspectRatioSettingsWindowManagerCreateUserAspectRatioSettingsWindowManager;
        }
    }

    private boolean doesUserAspectRatioSettingsLayoutExist() {
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mUserAspectRatioSettingsLayout;
        return (userAspectRatioSettingsWindowManager == null || userAspectRatioSettingsWindowManager.isAnimatingToHide()) ? false : true;
    }

    private void forAllLayouts(Predicate<CompatUIWindowManagerAbstract> predicate, Consumer<CompatUIWindowManagerAbstract> consumer) {
        for (int i = 0; i < this.mActiveCompatLayouts.size(); i++) {
            CompatUIWindowManager compatUIWindowManager = this.mActiveCompatLayouts.get(this.mActiveCompatLayouts.keyAt(i));
            if (compatUIWindowManager != null && predicate.test(compatUIWindowManager)) {
                consumer.accept(compatUIWindowManager);
            }
        }
        LetterboxEduWindowManager letterboxEduWindowManager = this.mActiveLetterboxEduLayout;
        if (letterboxEduWindowManager != null && predicate.test(letterboxEduWindowManager)) {
            consumer.accept(this.mActiveLetterboxEduLayout);
        }
        for (int i2 = 0; i2 < this.mTaskIdToRestartDialogWindowManagerMap.size(); i2++) {
            RestartDialogWindowManager restartDialogWindowManager = this.mTaskIdToRestartDialogWindowManagerMap.get(this.mTaskIdToRestartDialogWindowManagerMap.keyAt(i2));
            if (restartDialogWindowManager != null && predicate.test(restartDialogWindowManager)) {
                consumer.accept(restartDialogWindowManager);
            }
        }
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.mActiveReachabilityEduLayout;
        if (reachabilityEduWindowManager != null && predicate.test(reachabilityEduWindowManager)) {
            consumer.accept(this.mActiveReachabilityEduLayout);
        }
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mUserAspectRatioSettingsLayout;
        if (userAspectRatioSettingsWindowManager != null && predicate.test(userAspectRatioSettingsWindowManager)) {
            consumer.accept(this.mUserAspectRatioSettingsLayout);
        }
        this.mExtImpl.forAllLayouts(predicate, consumer);
    }

    private void forAllLayoutsOnDisplay(int i, Consumer<CompatUIWindowManagerAbstract> consumer) {
        CompatUIController$$ExternalSyntheticLambda0 compatUIController$$ExternalSyntheticLambda0 = new CompatUIController$$ExternalSyntheticLambda0();
        compatUIController$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        forAllLayouts(compatUIController$$ExternalSyntheticLambda0, consumer);
    }

    private Context getOrCreateDisplayContext(int i) {
        if (i == 0) {
            return this.mContext;
        }
        WeakReference<Context> weakReference = this.mDisplayContextCache.get(i);
        Context context = weakReference != null ? weakReference.get() : null;
        if (context == null) {
            Display display = ((DisplayManager) this.mContext.getSystemService(DisplayManager.class)).getDisplay(i);
            if (display != null) {
                Context contextCreateDisplayContext = this.mContext.createDisplayContext(display);
                this.mDisplayContextCache.put(i, new WeakReference<>(contextCreateDisplayContext));
                return contextCreateDisplayContext;
            }
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Cannot get context for display ", TAG);
        }
        return context;
    }

    private void handleDisplayCompatShowRestartDialog(CompatUIRequests.DisplayCompatShowRestartDialog displayCompatShowRestartDialog) {
        CompatUIInfo compatUIInfo = this.mTaskIdToCompatUIInfoMap.get(displayCompatShowRestartDialog.getTaskId());
        if (compatUIInfo == null) {
            return;
        }
        onRestartButtonClicked(new Pair<>(compatUIInfo.getTaskInfo(), compatUIInfo.getListener()));
    }

    private void initActivityTransitionAnimator() {
        ((ActivityTransitionAnimator) this.mActivityTransitionAnimatorLazy.get()).setCallback(new ActivityTransitionAnimator.Callback() { // from class: com.android.wm.shell.compatui.CompatUIController.1
            @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
            public int getBackgroundColor(TaskInfo taskInfo) {
                return CompatUIController.this.mStartingWindowController.get() == null ? SplashscreenContentDrawer.getSystemBGColor() : ((StartingWindowController) CompatUIController.this.mStartingWindowController.get()).asStartingSurface().getBackgroundColor(taskInfo);
            }

            @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
            @Deprecated
            public /* bridge */ /* synthetic */ void hideKeyguardWithAnimation(IRemoteAnimationRunner iRemoteAnimationRunner) {
                super.hideKeyguardWithAnimation(iRemoteAnimationRunner);
            }

            @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
            public /* bridge */ /* synthetic */ boolean isOnKeyguard() {
                return false;
            }

            @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
            public /* bridge */ /* synthetic */ boolean isTransitionInterrupt() {
                return false;
            }

            @Override // com.android.systemui.animation.ActivityTransitionAnimator.Callback
            public /* bridge */ /* synthetic */ void hideKeyguardWithAnimation(IRemoteTransition iRemoteTransition) {
                super.hideKeyguardWithAnimation(iRemoteTransition);
            }
        });
    }

    private boolean isImeShowingOnDisplay(int i) {
        return this.mDisplaysWithIme.contains(Integer.valueOf(i));
    }

    private boolean isInDesktopMode(@Nullable TaskInfo taskInfo) {
        return taskInfo != null && taskInfo.getWindowingMode() == 5 && this.mDesktopState.isDesktopModeSupportedOnDisplay(taskInfo.displayId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createLetterboxEduWindowManager$5(Pair pair) {
        createOrUpdateReachabilityEduLayout((TaskInfo) pair.first, (ShellTaskOrganizer.TaskListener) pair.second);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forAllLayouts$8(CompatUIWindowManagerAbstract compatUIWindowManagerAbstract) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forAllLayoutsOnDisplay$7(int i, CompatUIWindowManagerAbstract compatUIWindowManagerAbstract) {
        return compatUIWindowManagerAbstract.getDisplayId() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$launchUserAspectRatioSettings$6(TaskInfo taskInfo, RemoteAnimationAdapter remoteAnimationAdapter) {
        return Integer.valueOf(launchUserAspectRatioSettingsNoAnimation(this.mContext, taskInfo, remoteAnimationAdapter != null ? ActivityOptions.makeRemoteTransition(new RemoteTransition(RemoteAnimationRunnerCompat.wrap(remoteAnimationAdapter.getRunner()), remoteAnimationAdapter.getCallingApplication(), "SysUILaunch")) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$new$0(AccessibilityManager accessibilityManager, Integer num) {
        return Integer.valueOf(accessibilityManager.getRecommendedTimeoutMillis(5000, num.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDisplayRemoved$1(List list, CompatUIWindowManagerAbstract compatUIWindowManagerAbstract) {
        list.add(Integer.valueOf(compatUIWindowManagerAbstract.getTaskId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeVisibilityChanged$3(int i, CompatUIWindowManagerAbstract compatUIWindowManagerAbstract) {
        compatUIWindowManagerAbstract.updateVisibility(showOnDisplay(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onKeyguardVisibilityChanged$4(CompatUIWindowManagerAbstract compatUIWindowManagerAbstract) {
        compatUIWindowManagerAbstract.updateVisibility(showOnDisplay(compatUIWindowManagerAbstract.getDisplayId()));
    }

    private static int launchUserAspectRatioSettingsNoAnimation(@NonNull Context context, @NonNull TaskInfo taskInfo, @Nullable ActivityOptions activityOptions) {
        Intent intent = new Intent("android.settings.MANAGE_USER_ASPECT_RATIO_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(32768);
        ComponentName componentName = taskInfo.topActivity;
        if (componentName != null) {
            intent.setData(Uri.parse("package:" + componentName.getPackageName()));
        }
        UserHandle userHandleOf = UserHandle.of(taskInfo.userId);
        if (activityOptions == null) {
            activityOptions = ActivityOptions.makeBasic();
        }
        return context.startActivitiesAsUser(new Intent[]{intent}, activityOptions.toBundle(), userHandleOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mShellController.addKeyguardChangeListener(this);
        this.mDisplayController.addDisplayWindowListener(this);
        this.mImeController.addPositionProcessor(this);
        this.mCompatUIShellCommandHandler.onInit();
        initActivityTransitionAnimator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInitialReachabilityEduDismissed(@NonNull TaskInfo taskInfo, @NonNull ShellTaskOrganizer.TaskListener taskListener) {
        this.mIsFirstReachabilityEducationRunning = false;
        createOrUpdateUserAspectRatioSettingsLayout(taskInfo, taskListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRestartButtonClicked(Pair<TaskInfo, ShellTaskOrganizer.TaskListener> pair) {
        if (!this.mCompatUIConfiguration.isRestartDialogEnabled() || !this.mCompatUIConfiguration.shouldShowRestartDialogAgain((TaskInfo) pair.first)) {
            this.mCallback.accept(new CompatUIEvents.SizeCompatRestartButtonClicked(((TaskInfo) pair.first).taskId));
        } else {
            this.mSetOfTaskIdsShowingRestartDialog.add(Integer.valueOf(((TaskInfo) pair.first).taskId));
            onCompatInfoChanged(new CompatUIInfo((TaskInfo) pair.first, (ShellTaskOrganizer.TaskListener) pair.second));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRestartDialogCallback(Pair<TaskInfo, ShellTaskOrganizer.TaskListener> pair) {
        this.mTaskIdToRestartDialogWindowManagerMap.remove(((TaskInfo) pair.first).taskId);
        this.mCallback.accept(new CompatUIEvents.SizeCompatRestartButtonClicked(((TaskInfo) pair.first).taskId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRestartDialogDismissCallback(Pair<TaskInfo, ShellTaskOrganizer.TaskListener> pair) {
        this.mSetOfTaskIdsShowingRestartDialog.remove(Integer.valueOf(((TaskInfo) pair.first).taskId));
        onCompatInfoChanged(new CompatUIInfo((TaskInfo) pair.first, (ShellTaskOrganizer.TaskListener) pair.second));
    }

    private void removeOnInsetsChangedListener(int i) {
        PerDisplayOnInsetsChangedListener perDisplayOnInsetsChangedListener = this.mOnInsetsChangedListeners.get(i);
        if (perDisplayOnInsetsChangedListener == null) {
            return;
        }
        perDisplayOnInsetsChangedListener.unregister();
        this.mOnInsetsChangedListeners.remove(i);
    }

    private boolean showOnDisplay(int i) {
        return (this.mKeyguardShowing || isImeShowingOnDisplay(i)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDisplayLayout(int i) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        CompatUIController$$ExternalSyntheticLambda3 compatUIController$$ExternalSyntheticLambda3 = new CompatUIController$$ExternalSyntheticLambda3(0);
        compatUIController$$ExternalSyntheticLambda3.f$0 = displayLayout;
        VarHandle.storeStoreFence();
        forAllLayoutsOnDisplay(i, compatUIController$$ExternalSyntheticLambda3);
    }

    @VisibleForTesting
    public CompatUIWindowManager createCompatUiWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        Consumer<CompatUIEvent> consumer = this.mCallback;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        CompatUIHintsState compatUIHintsState = this.mCompatUIHintsState;
        CompatUIConfiguration compatUIConfiguration = this.mCompatUIConfiguration;
        CompatUIController$$ExternalSyntheticLambda2 compatUIController$$ExternalSyntheticLambda2 = new CompatUIController$$ExternalSyntheticLambda2(2);
        compatUIController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        return new CompatUIWindowManager(context, taskInfo, syncTransactionQueue, consumer, taskListener, displayLayout, compatUIHintsState, compatUIConfiguration, compatUIController$$ExternalSyntheticLambda2, this.mDesktopState);
    }

    @VisibleForTesting
    public LetterboxEduWindowManager createLetterboxEduWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        Transitions transitions = (Transitions) this.mTransitionsLazy.get();
        CompatUIController$$ExternalSyntheticLambda2 compatUIController$$ExternalSyntheticLambda2 = new CompatUIController$$ExternalSyntheticLambda2(5);
        compatUIController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        return new LetterboxEduWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, transitions, compatUIController$$ExternalSyntheticLambda2, this.mDockStateReader, this.mCompatUIConfiguration, this.mCompatUIStatusManager);
    }

    @VisibleForTesting
    public ReachabilityEduWindowManager createReachabilityEduWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        CompatUIConfiguration compatUIConfiguration = this.mCompatUIConfiguration;
        ShellExecutor shellExecutor = this.mMainExecutor;
        CompatUIController$$ExternalSyntheticLambda13 compatUIController$$ExternalSyntheticLambda13 = new CompatUIController$$ExternalSyntheticLambda13();
        compatUIController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        return new ReachabilityEduWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, compatUIConfiguration, shellExecutor, compatUIController$$ExternalSyntheticLambda13, this.mDisappearTimeSupplier);
    }

    @VisibleForTesting
    public RestartDialogWindowManager createRestartDialogWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        Transitions transitions = (Transitions) this.mTransitionsLazy.get();
        CompatUIController$$ExternalSyntheticLambda2 compatUIController$$ExternalSyntheticLambda2 = new CompatUIController$$ExternalSyntheticLambda2(3);
        compatUIController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda2 compatUIController$$ExternalSyntheticLambda22 = new CompatUIController$$ExternalSyntheticLambda2(4);
        compatUIController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        return new RestartDialogWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, transitions, compatUIController$$ExternalSyntheticLambda2, compatUIController$$ExternalSyntheticLambda22, this.mCompatUIConfiguration);
    }

    @NonNull
    @VisibleForTesting
    public UserAspectRatioSettingsWindowManager createUserAspectRatioSettingsWindowManager(@NonNull Context context, @NonNull TaskInfo taskInfo, @Nullable ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        CompatUIHintsState compatUIHintsState = this.mCompatUIHintsState;
        TriConsumer<TaskInfo, ShellTaskOrganizer.TaskListener, View> triConsumer = new TriConsumer<TaskInfo, ShellTaskOrganizer.TaskListener, View>() { // from class: com.android.wm.shell.compatui.CompatUIController.2
            public void accept(TaskInfo taskInfo2, ShellTaskOrganizer.TaskListener taskListener2, View view) {
                CompatUIController compatUIController = CompatUIController.this;
                compatUIController.launchUserAspectRatioSettings(compatUIController.mContext, taskInfo2, view);
            }
        };
        ShellExecutor shellExecutor = this.mMainExecutor;
        Function<Integer, Integer> function = this.mDisappearTimeSupplier;
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda1 = new CompatUIController$$ExternalSyntheticLambda1();
        compatUIController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda2 compatUIController$$ExternalSyntheticLambda2 = new CompatUIController$$ExternalSyntheticLambda2(0);
        compatUIController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        return new UserAspectRatioSettingsWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, compatUIHintsState, triConsumer, shellExecutor, function, compatUIController$$ExternalSyntheticLambda1, compatUIController$$ExternalSyntheticLambda2);
    }

    public CompatUIControllerExt getExtImpl() {
        return this.mExtImpl;
    }

    public int getTopActivityTaskId() {
        return this.mTopActivityTaskId;
    }

    public boolean hasShownUserAspectRatioSettingsButton() {
        return this.mHasShownUserAspectRatioSettingsButton;
    }

    public void launchUserAspectRatioSettings(@NonNull Context context, @NonNull TaskInfo taskInfo, @Nullable View view) {
        ActivityTransitionAnimator.Controller controllerFromView = ActivityTransitionAnimator.Controller.fromView(view, null);
        if (controllerFromView == null) {
            launchUserAspectRatioSettingsNoAnimation(context, taskInfo);
            return;
        }
        DelegateTransitionAnimatorController delegateTransitionAnimatorController = new DelegateTransitionAnimatorController(controllerFromView) { // from class: com.android.wm.shell.compatui.CompatUIController.3
            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public void onTransitionAnimationCancelled(Boolean bool) {
                if (CompatUIController.this.mUserAspectRatioSettingsLayout != null) {
                    CompatUIController.this.mUserAspectRatioSettingsLayout.setIsAnimatingToHide(false);
                    CompatUIController.this.mUserAspectRatioSettingsLayout.lambda$onDialogEnterAnimationEnded$0();
                    CompatUIController.this.mUserAspectRatioSettingsLayout = null;
                }
            }

            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
            public void onTransitionAnimationEnd(boolean z) {
                if (CompatUIController.this.mUserAspectRatioSettingsLayout != null) {
                    CompatUIController.this.mUserAspectRatioSettingsLayout.setIsAnimatingToHide(false);
                    CompatUIController.this.mUserAspectRatioSettingsLayout.lambda$onDialogEnterAnimationEnded$0();
                    CompatUIController.this.mUserAspectRatioSettingsLayout = null;
                }
            }
        };
        this.mUserAspectRatioSettingsLayout.setIsAnimatingToHide(true);
        ActivityTransitionAnimator activityTransitionAnimator = (ActivityTransitionAnimator) this.mActivityTransitionAnimatorLazy.get();
        CompatUIController$$ExternalSyntheticLambda15 compatUIController$$ExternalSyntheticLambda15 = new CompatUIController$$ExternalSyntheticLambda15();
        compatUIController$$ExternalSyntheticLambda15.f$0 = this;
        compatUIController$$ExternalSyntheticLambda15.f$1 = taskInfo;
        VarHandle.storeStoreFence();
        activityTransitionAnimator.startIntentWithAnimation((ActivityTransitionAnimator.Controller) delegateTransitionAnimatorController, true, (String) null, false, (Function1) compatUIController$$ExternalSyntheticLambda15);
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void onCompatInfoChanged(@NonNull CompatUIInfo compatUIInfo) {
        TaskInfo taskInfo = compatUIInfo.getTaskInfo();
        ShellTaskOrganizer.TaskListener listener = compatUIInfo.getListener();
        SparseArray<CompatUIInfo> sparseArray = this.mTaskIdToCompatUIInfoMap;
        if (listener == null) {
            sparseArray.delete(taskInfo.taskId);
        } else {
            sparseArray.put(taskInfo.taskId, compatUIInfo);
        }
        boolean zIsRestartMenuEnabledForDisplayMove = taskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        if (!taskInfo.appCompatTaskInfo.isTopActivityInSizeCompat() && !zIsRestartMenuEnabledForDisplayMove) {
            this.mSetOfTaskIdsShowingRestartDialog.remove(Integer.valueOf(taskInfo.taskId));
        }
        boolean zIsInDesktopMode = isInDesktopMode(taskInfo);
        this.mIsInDesktopMode = zIsInDesktopMode;
        if (taskInfo.configuration == null || listener == null || (zIsInDesktopMode && !zIsRestartMenuEnabledForDisplayMove)) {
            removeLayouts(taskInfo.taskId);
            return;
        }
        updateActiveTaskInfo(taskInfo);
        if (this.mExtImpl.isInZoomMode(taskInfo)) {
            removeLayouts(taskInfo.taskId);
            return;
        }
        this.mExtImpl.onCompatInfoChanged(taskInfo, listener);
        boolean z = false;
        if (this.mIsFirstReachabilityEducationRunning) {
            if (!taskInfo.appCompatTaskInfo.isFromLetterboxDoubleTap() && !taskInfo.appCompatTaskInfo.isTopActivityInSizeCompat()) {
                return;
            } else {
                this.mIsFirstReachabilityEducationRunning = false;
            }
        }
        if (taskInfo.appCompatTaskInfo.isTopActivityLetterboxed()) {
            if (taskInfo.appCompatTaskInfo.isLetterboxEducationEnabled()) {
                createOrUpdateLetterboxEduLayout(taskInfo, listener);
            } else if (!taskInfo.appCompatTaskInfo.isFromLetterboxDoubleTap()) {
                boolean zIsTopActivityPillarboxShaped = taskInfo.appCompatTaskInfo.isTopActivityPillarboxShaped();
                boolean z2 = zIsTopActivityPillarboxShaped && !this.mCompatUIConfiguration.hasSeenHorizontalReachabilityEducation(taskInfo);
                if (!zIsTopActivityPillarboxShaped && !this.mCompatUIConfiguration.hasSeenVerticalReachabilityEducation(taskInfo)) {
                    z = true;
                }
                if (z2 || z) {
                    this.mCompatUIConfiguration.setSeenLetterboxEducation(taskInfo.userId);
                    if (taskInfo.appCompatTaskInfo.isLetterboxDoubleTapEnabled()) {
                        this.mIsFirstReachabilityEducationRunning = true;
                        createOrUpdateReachabilityEduLayout(taskInfo, listener);
                        return;
                    }
                }
            }
        }
        createOrUpdateCompatLayout(taskInfo, listener);
        createOrUpdateRestartDialogLayout(taskInfo, listener);
        if (this.mCompatUIConfiguration.getHasSeenLetterboxEducation(taskInfo.userId)) {
            if (taskInfo.appCompatTaskInfo.isLetterboxDoubleTapEnabled()) {
                createOrUpdateReachabilityEduLayout(taskInfo, listener);
            }
            if (taskInfo.getWindowingMode() == 1) {
                if (taskInfo.appCompatTaskInfo.isFromLetterboxDoubleTap()) {
                    return;
                }
                createOrUpdateUserAspectRatioSettingsLayout(taskInfo, listener);
            } else if (doesUserAspectRatioSettingsLayoutExist()) {
                this.mUserAspectRatioSettingsLayout.lambda$onDialogEnterAnimationEnded$0();
                this.mUserAspectRatioSettingsLayout = null;
            }
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        addOnInsetsChangedListener(i);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        updateDisplayLayout(i);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        this.mDisplayContextCache.remove(i);
        removeOnInsetsChangedListener(i);
        ArrayList arrayList = new ArrayList();
        CompatUIController$$ExternalSyntheticLambda3 compatUIController$$ExternalSyntheticLambda3 = new CompatUIController$$ExternalSyntheticLambda3(1);
        compatUIController$$ExternalSyntheticLambda3.f$0 = arrayList;
        VarHandle.storeStoreFence();
        forAllLayoutsOnDisplay(i, compatUIController$$ExternalSyntheticLambda3);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            removeLayouts(((Integer) arrayList.get(size)).intValue());
        }
    }

    @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
    public void onImeVisibilityChanged(int i, boolean z) {
        Set<Integer> set = this.mDisplaysWithIme;
        if (z) {
            set.add(Integer.valueOf(i));
        } else {
            set.remove(Integer.valueOf(i));
        }
        CompatUIController$$ExternalSyntheticLambda8 compatUIController$$ExternalSyntheticLambda8 = new CompatUIController$$ExternalSyntheticLambda8();
        compatUIController$$ExternalSyntheticLambda8.f$0 = this;
        compatUIController$$ExternalSyntheticLambda8.f$1 = i;
        VarHandle.storeStoreFence();
        forAllLayoutsOnDisplay(i, compatUIController$$ExternalSyntheticLambda8);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mKeyguardShowing = z;
        CompatUIController$$ExternalSyntheticLambda2 compatUIController$$ExternalSyntheticLambda2 = new CompatUIController$$ExternalSyntheticLambda2(1);
        compatUIController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        forAllLayouts(compatUIController$$ExternalSyntheticLambda2);
    }

    @VisibleForTesting
    public void removeLayouts(int i) {
        CompatUIWindowManager compatUIWindowManager = this.mActiveCompatLayouts.get(i);
        if (compatUIWindowManager != null) {
            compatUIWindowManager.lambda$onDialogEnterAnimationEnded$0();
            this.mActiveCompatLayouts.remove(i);
        }
        removeLetterboxEdu(i);
        RestartDialogWindowManager restartDialogWindowManager = this.mTaskIdToRestartDialogWindowManagerMap.get(i);
        if (restartDialogWindowManager != null) {
            restartDialogWindowManager.lambda$onDialogEnterAnimationEnded$0();
            this.mTaskIdToRestartDialogWindowManagerMap.remove(i);
            this.mSetOfTaskIdsShowingRestartDialog.remove(Integer.valueOf(i));
        }
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.mActiveReachabilityEduLayout;
        if (reachabilityEduWindowManager != null && reachabilityEduWindowManager.getTaskId() == i) {
            this.mActiveReachabilityEduLayout.lambda$onDialogEnterAnimationEnded$0();
            this.mActiveReachabilityEduLayout = null;
        }
        if (doesUserAspectRatioSettingsLayoutExist() && this.mUserAspectRatioSettingsLayout.getTaskId() == i) {
            this.mUserAspectRatioSettingsLayout.lambda$onDialogEnterAnimationEnded$0();
            this.mUserAspectRatioSettingsLayout = null;
        }
        this.mExtImpl.removeLayouts(i);
    }

    @VisibleForTesting
    public void removeLetterboxEdu(int i) {
        LetterboxEduWindowManager letterboxEduWindowManager = this.mActiveLetterboxEduLayout;
        if (letterboxEduWindowManager != null) {
            if (letterboxEduWindowManager.getTaskId() == i || this.mIsInDesktopMode) {
                this.mActiveLetterboxEduLayout.lambda$onDialogEnterAnimationEnded$0();
                this.mActiveLetterboxEduLayout = null;
            }
        }
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void sendCompatUIRequest(CompatUIRequest compatUIRequest) {
        if (compatUIRequest.getRequestId() != 0) {
            return;
        }
        handleDisplayCompatShowRestartDialog((CompatUIRequests.DisplayCompatShowRestartDialog) CompatUITypeUtils.asTypeJava(compatUIRequest, CompatUIRequests.DisplayCompatShowRestartDialog.class));
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIHandler
    public void setCallback(@Nullable Consumer<CompatUIEvent> consumer) {
        this.mCallback = consumer;
    }

    public void setHasShownUserAspectRatioSettingsButton(boolean z) {
        this.mHasShownUserAspectRatioSettingsButton = z;
    }

    public void updateActiveTaskInfo(@NonNull TaskInfo taskInfo) {
        int i = this.mTopActivityTaskId;
        int i2 = taskInfo.taskId;
        if (i == i2 || taskInfo.isTopActivityTransparent || !taskInfo.isVisible || !taskInfo.isFocused) {
            return;
        }
        this.mTopActivityTaskId = i2;
        setHasShownUserAspectRatioSettingsButton(false);
    }

    public static int launchUserAspectRatioSettingsNoAnimation(@NonNull Context context, @NonNull TaskInfo taskInfo) {
        return launchUserAspectRatioSettingsNoAnimation(context, taskInfo, null);
    }

    private void forAllLayouts(Consumer<CompatUIWindowManagerAbstract> consumer) {
        forAllLayouts(new CompatUIController$$ExternalSyntheticLambda12(), consumer);
    }
}
