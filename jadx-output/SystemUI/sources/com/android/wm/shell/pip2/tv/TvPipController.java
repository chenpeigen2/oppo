package com.android.wm.shell.pip2.tv;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.RemoteAction;
import android.app.TaskInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.pip.PinnedStackListenerForwarder;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.tv.TvPipActionsProvider;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip.tv.TvPipNotificationController;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipController implements PipTransitionState.PipTransitionStateChangedListener, TvPipBoundsController.PipBoundsListener, TvPipMenuController.Delegate, DisplayController.OnDisplaysChangedListener, ConfigurationChangeListener, UserChangeListener {
    static final String ACTION_CLOSE_PIP = "com.android.wm.shell.pip.tv.notification.action.CLOSE_PIP";
    static final String ACTION_MOVE_PIP = "com.android.wm.shell.pip.tv.notification.action.MOVE_PIP";
    static final String ACTION_SHOW_PIP_MENU = "com.android.wm.shell.pip.tv.notification.action.SHOW_PIP_MENU";
    static final String ACTION_TOGGLE_EXPANDED_PIP = "com.android.wm.shell.pip.tv.notification.action.TOGGLE_EXPANDED_PIP";
    static final String ACTION_TO_FULLSCREEN = "com.android.wm.shell.pip.tv.notification.action.FULLSCREEN";
    private static final String TAG = "TvPip2Controller";
    private final ActionBroadcastReceiver mActionBroadcastReceiver;
    private final PipAppOpsListener mAppOpsListener;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private int mEduTextWindowExitAnimationDuration;
    private final TvPipImpl mImpl = new TvPipImpl(this);
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private int mPipForceCloseDelay;
    private final PipMediaController mPipMediaController;
    private final TvPipNotificationController mPipNotificationController;
    private final PipParamsChangedForwarder mPipParamsChangedForwarder;
    private final PipTransitionState mPipTransitionState;
    private int mResizeAnimationDuration;
    private final ShellController mShellController;
    private final TaskStackListenerImpl mTaskStackListener;
    private final TvPipActionsProvider mTvPipActionsProvider;
    private final TvPipBoundsAlgorithm mTvPipBoundsAlgorithm;
    private final TvPipBoundsController mTvPipBoundsController;
    private final TvPipBoundsState mTvPipBoundsState;
    private final TvPipMenuController mTvPipMenuController;
    private final TvPipScheduler mTvPipScheduler;
    private final WindowManagerShellWrapper mWmShellWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class TvPipImpl implements Pip {
        public TvPipImpl(TvPipController tvPipController) {
        }
    }

    private TvPipController(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, TvPipScheduler tvPipScheduler, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, Handler handler, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mMainHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mShellController = shellController;
        this.mDisplayController = displayController;
        this.mTvPipBoundsState = tvPipBoundsState;
        DisplayLayout displayLayout = new DisplayLayout(context, context.getDisplay());
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.setDisplayLayout(displayLayout);
        pipDisplayLayoutState.setDisplayId(context.getDisplayId());
        this.mTvPipBoundsAlgorithm = tvPipBoundsAlgorithm;
        this.mTvPipBoundsController = tvPipBoundsController;
        tvPipBoundsController.setListener(this);
        this.mPipMediaController = pipMediaController;
        TvPipController$$ExternalSyntheticLambda1 tvPipController$$ExternalSyntheticLambda1 = new TvPipController$$ExternalSyntheticLambda1();
        tvPipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        TvPipActionsProvider tvPipActionsProvider = new TvPipActionsProvider(context, pipMediaController, tvPipController$$ExternalSyntheticLambda1);
        this.mTvPipActionsProvider = tvPipActionsProvider;
        this.mPipNotificationController = tvPipNotificationController;
        tvPipNotificationController.setTvPipActionsProvider(tvPipActionsProvider);
        this.mTvPipMenuController = tvPipMenuController;
        tvPipMenuController.setDelegate(this);
        tvPipMenuController.setTvPipActionsProvider(tvPipActionsProvider);
        int i = 0;
        this.mActionBroadcastReceiver = new ActionBroadcastReceiver(this, i);
        this.mAppOpsListener = pipAppOpsListener;
        this.mTvPipScheduler = tvPipScheduler;
        this.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mWmShellWrapper = windowManagerShellWrapper;
        if (PipFlags.isPip2ExperimentEnabled()) {
            TvPipController$$ExternalSyntheticLambda2 tvPipController$$ExternalSyntheticLambda2 = new TvPipController$$ExternalSyntheticLambda2(i);
            tvPipController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(tvPipController$$ExternalSyntheticLambda2, this);
        }
    }

    private void closeCurrentPiP(int i) {
        if (this.mPipTransitionState.getPipTaskInfo().taskId != i) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2042705523370572252L, 0L, TAG);
            }
        } else {
            this.mTvPipMenuController.promoteMenuToTop();
            this.mTvPipScheduler.scheduleRemovePip(true);
            this.mTvPipMenuController.closeMenu();
            this.mPipNotificationController.dismiss();
        }
    }

    public static TvPipImpl create(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, TvPipScheduler tvPipScheduler, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, Handler handler, ShellExecutor shellExecutor) {
        if (context.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return new TvPipController(context, shellInit, shellController, tvPipBoundsState, pipDisplayLayoutState, tvPipBoundsAlgorithm, tvPipBoundsController, pipTransitionState, pipAppOpsListener, tvPipScheduler, tvPipMenuController, pipMediaController, tvPipNotificationController, taskStackListenerImpl, pipParamsChangedForwarder, displayController, windowManagerShellWrapper, handler, shellExecutor).mImpl;
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            return null;
        }
        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7965993850675970952L, 0L, TAG);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeAction(int i) {
        if (i == 0) {
            movePipToFullscreen(true);
            return;
        }
        if (i == 1) {
            closePip();
            return;
        }
        if (i == 2) {
            showPictureInPictureMenu(true);
        } else if (i == 3) {
            togglePipExpansion();
        } else {
            if (i != 5) {
                return;
            }
            customClosePip();
        }
    }

    private static TaskInfo getPinnedTaskInfo() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 593732231612152639L, 0L, TAG);
        }
        try {
            ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                return rootTaskInfo;
            }
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -293426943034444265L, 0L, TAG, String.valueOf(rootTaskInfo));
            return rootTaskInfo;
        } catch (RemoteException e) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                return null;
            }
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7464038242991552095L, 0L, TAG, String.valueOf(e));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$customClosePip$1() {
        closeCurrentPiP(this.mPipTransitionState.getPipTaskInfo().taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPipTargetBoundsChange$0(Rect rect, int i) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("pip_dest_bounds", rect);
        bundle.putInt("animating_bounds_change_duration", i);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void movePipToFullscreen(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5854831866013403547L, 0L, TAG);
        }
        this.mTvPipMenuController.promoteMenuToTop();
        this.mTvPipScheduler.scheduleExitPipViaExpand(z);
    }

    private void movePipToOppositeSide() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[2]) {
            ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2451630156161142713L, 0L, TAG);
        }
        if ((this.mTvPipBoundsState.getTvPipGravity() & 5) == 5) {
            movePip(21);
        } else if ((this.mTvPipBoundsState.getTvPipGravity() & 3) == 3) {
            movePip(22);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        reloadResources();
        registerPipParamsChangedListener(this.mPipParamsChangedForwarder);
        registerTaskStackListenerCallback(this.mTaskStackListener);
        registerWmShellPinnedStackListener(this.mWmShellWrapper);
        registerSessionListenerForCurrentUser();
        this.mDisplayController.addDisplayWindowListener(this);
        this.mShellController.addConfigurationChangeListener(this);
        this.mShellController.addUserChangeListener(this);
        PipAppOpsListener pipAppOpsListener = this.mAppOpsListener;
        TvPipController$$ExternalSyntheticLambda1 tvPipController$$ExternalSyntheticLambda1 = new TvPipController$$ExternalSyntheticLambda1();
        tvPipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipAppOpsListener.setCallback(tvPipController$$ExternalSyntheticLambda1);
    }

    private void registerPipParamsChangedListener(PipParamsChangedForwarder pipParamsChangedForwarder) {
        pipParamsChangedForwarder.addListener(new PipParamsChangedForwarder.PipParamsChangedCallback() { // from class: com.android.wm.shell.pip2.tv.TvPipController.2
            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onActionsChanged(List<RemoteAction> list, RemoteAction remoteAction) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5253360498779277152L, 0L, TvPipController.TAG);
                }
                TvPipController.this.mTvPipActionsProvider.setAppActions(list, remoteAction);
            }

            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onAspectRatioChanged(float f) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8110442340223104527L, 8L, TvPipController.TAG, Double.valueOf(f));
                }
                TvPipController.this.mTvPipBoundsState.setAspectRatio(f);
                if (TvPipController.this.mTvPipBoundsState.isTvPipExpanded()) {
                    return;
                }
                TvPipController.this.updatePinnedStackBounds();
            }

            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onExpandedAspectRatioChanged(float f) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8768939436785323649L, 8L, TvPipController.TAG, Double.valueOf(f));
                }
                if (TvPipController.this.mTvPipBoundsState.isTvExpandedPipSupported()) {
                    TvPipController.this.mTvPipBoundsState.setDesiredTvExpandedAspectRatio(f, false);
                    TvPipController.this.updateExpansionState();
                    if (TvPipController.this.mTvPipBoundsState.isTvPipExpanded() && f != 0.0f) {
                        TvPipController.this.mTvPipBoundsAlgorithm.updateExpandedPipSize();
                        TvPipController.this.updatePinnedStackBounds();
                    }
                    if (TvPipController.this.mTvPipBoundsState.isTvPipExpanded() && f == 0.0f) {
                        TvPipController.this.mTvPipBoundsAlgorithm.updateGravityOnExpansionToggled(false);
                        TvPipController.this.mTvPipBoundsState.setTvPipExpanded(false);
                        TvPipController.this.updatePinnedStackBounds();
                    }
                    if (TvPipController.this.mTvPipBoundsState.isTvPipExpanded() || f == 0.0f || TvPipController.this.mTvPipBoundsState.isTvPipManuallyCollapsed()) {
                        return;
                    }
                    TvPipController.this.mTvPipBoundsAlgorithm.updateExpandedPipSize();
                    TvPipController.this.mTvPipBoundsAlgorithm.updateGravityOnExpansionToggled(true);
                    TvPipController.this.mTvPipBoundsState.setTvPipExpanded(true);
                    TvPipController.this.updatePinnedStackBounds();
                }
            }
        });
    }

    private void registerSessionListenerForCurrentUser() {
        this.mPipMediaController.registerSessionListenerForCurrentUser();
    }

    private void registerTaskStackListenerCallback(TaskStackListenerImpl taskStackListenerImpl) {
        taskStackListenerImpl.addListener(new TaskStackListenerCallback() { // from class: com.android.wm.shell.pip2.tv.TvPipController.1
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
                if (runningTaskInfo.getWindowingMode() == 2) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5728559704964939377L, 0L, TvPipController.TAG);
                    }
                    TvPipController.this.movePipToFullscreen(z3);
                }
            }
        });
    }

    private void registerWmShellPinnedStackListener(WindowManagerShellWrapper windowManagerShellWrapper) {
        try {
            windowManagerShellWrapper.addPinnedStackListener(new PinnedStackListenerForwarder.PinnedTaskListener() { // from class: com.android.wm.shell.pip2.tv.TvPipController.3
                @Override // com.android.wm.shell.pip.PinnedStackListenerForwarder.PinnedTaskListener
                public void onImeVisibilityChanged(boolean z, int i) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4080944516479988313L, 28L, TvPipController.TAG, Boolean.valueOf(z), Long.valueOf(i));
                    }
                    if (z != TvPipController.this.mTvPipBoundsState.isImeShowing() || (z && i != TvPipController.this.mTvPipBoundsState.getImeHeight())) {
                        TvPipController.this.mTvPipBoundsState.setImeVisibility(z, i);
                        if (TvPipController.this.mPipTransitionState.isInPip()) {
                            TvPipController.this.updatePinnedStackBounds();
                        }
                    }
                }
            });
        } catch (RemoteException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7450460058076787979L, 0L, TAG, String.valueOf(e));
            }
        }
    }

    private void reloadResources() {
        Resources resources = this.mContext.getResources();
        this.mResizeAnimationDuration = resources.getInteger(R.integer.config_pipResizeAnimationDuration);
        this.mPipForceCloseDelay = resources.getInteger(R.integer.config_pipForceCloseDelay);
        this.mEduTextWindowExitAnimationDuration = resources.getInteger(R.integer.pip_edu_text_window_exit_animation_duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPictureInPictureMenu(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -558883925392736952L, 0L, TAG);
        }
        if (!this.mPipTransitionState.isInPip()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4171066826234646018L, 0L, TAG);
            }
        } else {
            TvPipMenuController tvPipMenuController = this.mTvPipMenuController;
            if (z) {
                tvPipMenuController.showMovementMenu();
            } else {
                tvPipMenuController.showMenu();
            }
            updatePinnedStackBounds();
        }
    }

    private void togglePipExpansion() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8209537543926920451L, 0L, TAG);
        }
        boolean zIsTvPipExpanded = this.mTvPipBoundsState.isTvPipExpanded();
        boolean z = !zIsTvPipExpanded;
        this.mTvPipBoundsState.setTvPipManuallyCollapsed(zIsTvPipExpanded);
        this.mTvPipBoundsAlgorithm.updateGravityOnExpansionToggled(z);
        this.mTvPipBoundsState.setTvPipExpanded(z);
        updatePinnedStackBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateExpansionState() {
        this.mTvPipActionsProvider.updateExpansionEnabled(this.mTvPipBoundsState.isTvExpandedPipSupported() && this.mTvPipBoundsState.getDesiredTvExpandedAspectRatio() != 0.0f);
    }

    private void updatePinnedStackBounds(int i, boolean z) {
        if (this.mPipTransitionState.isInPip()) {
            boolean zIsInMoveMode = this.mTvPipMenuController.isInMoveMode();
            this.mTvPipBoundsController.recalculatePipBounds(zIsInMoveMode, this.mTvPipMenuController.isMenuOpen() || zIsInMoveMode, i, z);
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void closeEduText() {
        updatePinnedStackBounds(this.mEduTextWindowExitAnimationDuration, false);
    }

    public void closePip() {
        closeCurrentPiP(this.mPipTransitionState.getPipTaskInfo().taskId);
    }

    public void customClosePip() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        TvPipController$$ExternalSyntheticLambda2 tvPipController$$ExternalSyntheticLambda2 = new TvPipController$$ExternalSyntheticLambda2(1);
        tvPipController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(tvPipController$$ExternalSyntheticLambda2, this.mPipForceCloseDelay);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void movePip(int i) {
        if (this.mTvPipBoundsAlgorithm.updateGravity(i)) {
            this.mTvPipMenuController.updateGravity(this.mTvPipBoundsState.getTvPipGravity());
            updatePinnedStackBounds();
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2002347423237815097L, 0L, TAG);
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6781892372629996485L, 0L, TAG);
        }
        int defaultGravity = this.mTvPipBoundsState.getDefaultGravity() & 7;
        reloadResources();
        this.mPipNotificationController.onConfigurationChanged();
        this.mTvPipBoundsAlgorithm.onConfigurationChanged(this.mContext);
        this.mTvPipBoundsState.onConfigurationChanged();
        this.mPipDisplayLayoutState.onConfigurationChanged();
        int defaultGravity2 = this.mTvPipBoundsState.getDefaultGravity() & 7;
        if (!this.mPipTransitionState.isInPip() || defaultGravity == defaultGravity2) {
            return;
        }
        movePipToOppositeSide();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onDensityOrFontScaleChanged() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3040945417088844295L, 0L, TAG);
        }
        updatePinnedStackBounds();
        this.mTvPipMenuController.reloadMenu();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6095726488020043946L, 20L, TAG, Long.valueOf(i), Long.valueOf(this.mPipDisplayLayoutState.getDisplayId()));
        }
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        Context context = this.mContext;
        pipDisplayLayoutState.setDisplayLayout(new DisplayLayout(context, context.getDisplay()));
        this.mPipDisplayLayoutState.setDisplayId(this.mContext.getDisplayId());
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void onInMoveModeChanged() {
        updatePinnedStackBounds();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onKeepClearAreasChanged(int i, Set<Rect> set, Set<Rect> set2) {
        if (this.mPipDisplayLayoutState.getDisplayId() == i) {
            this.mTvPipBoundsState.setKeepClearAreas(set, set2);
            updatePinnedStackBounds(this.mResizeAnimationDuration, false);
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void onMenuClosed() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3243666153775351179L, 0L, TAG);
        }
        updatePinnedStackBounds();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipBoundsController.PipBoundsListener
    public void onPipTargetBoundsChange(Rect rect, int i) {
        if (this.mPipTransitionState.isInPip()) {
            PipTransitionState pipTransitionState = this.mPipTransitionState;
            TvPipController$$ExternalSyntheticLambda0 tvPipController$$ExternalSyntheticLambda0 = new TvPipController$$ExternalSyntheticLambda0();
            tvPipController$$ExternalSyntheticLambda0.f$0 = this;
            tvPipController$$ExternalSyntheticLambda0.f$1 = rect;
            tvPipController$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            pipTransitionState.setOnIdlePipTransitionStateRunnable(tvPipController$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 == 3) {
            updateExpansionState();
            return;
        }
        if (i2 == 4) {
            this.mTvPipMenuController.onPipTransitionFinished(true);
            this.mTvPipActionsProvider.updatePipExpansionState(this.mTvPipBoundsState.isTvPipExpanded());
            TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1425406499182623219L, 0L, TAG, String.valueOf(pipTaskInfo));
            }
            if (pipTaskInfo == null || pipTaskInfo.topActivity == null) {
                return;
            }
            this.mPipMediaController.onActivityPinned();
            this.mActionBroadcastReceiver.register();
            this.mPipNotificationController.show(pipTaskInfo.topActivity.getPackageName());
            this.mTvPipBoundsController.reset();
            this.mAppOpsListener.onActivityPinned(pipTaskInfo.topActivity.getPackageName());
            return;
        }
        if (i2 == 5) {
            Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
            int i3 = bundle.getInt("animating_bounds_change_duration");
            if (rect != null) {
                this.mTvPipScheduler.scheduleAnimateResizePip(rect, i3);
                this.mTvPipMenuController.onPipTransitionToTargetBoundsStarted(rect);
                return;
            }
            return;
        }
        if (i2 == 7) {
            this.mTvPipMenuController.onPipTransitionFinished(false);
            this.mTvPipActionsProvider.updatePipExpansionState(this.mTvPipBoundsState.isTvPipExpanded());
            return;
        }
        if (i2 != 9) {
            return;
        }
        this.mTvPipMenuController.onPipTransitionFinished(false);
        this.mTvPipActionsProvider.updatePipExpansionState(this.mTvPipBoundsState.isTvPipExpanded());
        this.mAppOpsListener.onActivityUnpinned();
        this.mPipNotificationController.dismiss();
        this.mActionBroadcastReceiver.unregister();
        this.mTvPipMenuController.detach();
        this.mTvPipActionsProvider.reset();
        this.mTvPipBoundsState.resetTvPipState();
        this.mTvPipBoundsController.reset();
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        registerSessionListenerForCurrentUser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePinnedStackBounds() {
        updatePinnedStackBounds(this.mResizeAnimationDuration, true);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ActionBroadcastReceiver extends BroadcastReceiver {
        private static final String SYSTEMUI_PERMISSION = "com.android.systemui.permission.SELF";
        final IntentFilter mIntentFilter;
        boolean mRegistered;

        private ActionBroadcastReceiver() {
            IntentFilter intentFilter = new IntentFilter();
            this.mIntentFilter = intentFilter;
            intentFilter.addAction(TvPipController.ACTION_CLOSE_PIP);
            intentFilter.addAction(TvPipController.ACTION_SHOW_PIP_MENU);
            intentFilter.addAction(TvPipController.ACTION_MOVE_PIP);
            intentFilter.addAction(TvPipController.ACTION_TOGGLE_EXPANDED_PIP);
            intentFilter.addAction(TvPipController.ACTION_TO_FULLSCREEN);
            this.mRegistered = false;
        }

        private int getCorrespondingActionType(String str) {
            if (TvPipController.ACTION_CLOSE_PIP.equals(str)) {
                return 1;
            }
            if (TvPipController.ACTION_MOVE_PIP.equals(str)) {
                return 2;
            }
            if (TvPipController.ACTION_TOGGLE_EXPANDED_PIP.equals(str)) {
                return 3;
            }
            return TvPipController.ACTION_TO_FULLSCREEN.equals(str) ? 0 : 4;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8348217417521482995L, 0L, TvPipController.TAG, String.valueOf(action));
            }
            boolean zEquals = TvPipController.ACTION_SHOW_PIP_MENU.equals(action);
            TvPipController tvPipController = TvPipController.this;
            if (zEquals) {
                tvPipController.showPictureInPictureMenu(false);
            } else {
                tvPipController.executeAction(getCorrespondingActionType(action));
            }
        }

        public void register() {
            if (this.mRegistered) {
                return;
            }
            TvPipController.this.mContext.registerReceiverForAllUsers(this, this.mIntentFilter, "com.android.systemui.permission.SELF", TvPipController.this.mMainHandler, 4);
            this.mRegistered = true;
        }

        public void unregister() {
            if (this.mRegistered) {
                TvPipController.this.mContext.unregisterReceiver(this);
                this.mRegistered = false;
            }
        }

        public /* synthetic */ ActionBroadcastReceiver(TvPipController tvPipController, int i) {
            this();
        }
    }
}
