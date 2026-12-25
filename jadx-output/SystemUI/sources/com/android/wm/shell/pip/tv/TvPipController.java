package com.android.wm.shell.pip.tv;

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
import android.os.Handler;
import android.os.RemoteException;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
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
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.tv.TvPipBoundsController;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipController implements PipTransitionController.PipTransitionCallback, TvPipBoundsController.PipBoundsListener, TvPipMenuController.Delegate, DisplayController.OnDisplaysChangedListener, ConfigurationChangeListener, UserChangeListener {
    static final String ACTION_CLOSE_PIP = "com.android.wm.shell.pip.tv.notification.action.CLOSE_PIP";
    static final String ACTION_MOVE_PIP = "com.android.wm.shell.pip.tv.notification.action.MOVE_PIP";
    static final String ACTION_SHOW_PIP_MENU = "com.android.wm.shell.pip.tv.notification.action.SHOW_PIP_MENU";
    static final String ACTION_TOGGLE_EXPANDED_PIP = "com.android.wm.shell.pip.tv.notification.action.TOGGLE_EXPANDED_PIP";
    static final String ACTION_TO_FULLSCREEN = "com.android.wm.shell.pip.tv.notification.action.FULLSCREEN";
    private static final int NONEXISTENT_TASK_ID = -1;
    private static final int STATE_NO_PIP = 0;
    private static final int STATE_PIP = 1;
    private static final int STATE_PIP_MENU = 2;
    private static final String TAG = "TvPipController";
    private final ActionBroadcastReceiver mActionBroadcastReceiver;
    private final PipAppOpsListener mAppOpsListener;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private int mEduTextWindowExitAnimationDuration;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private int mPipForceCloseDelay;
    private final PipMediaController mPipMediaController;
    private final TvPipNotificationController mPipNotificationController;
    private final PipParamsChangedForwarder mPipParamsChangedForwarder;
    private final PipTaskOrganizer mPipTaskOrganizer;
    private final PipTransitionController mPipTransitionController;
    private final PipTransitionState mPipTransitionState;
    private int mResizeAnimationDuration;
    private final ShellController mShellController;
    private final TaskStackListenerImpl mTaskStackListener;
    private final TvPipActionsProvider mTvPipActionsProvider;
    private final TvPipBoundsAlgorithm mTvPipBoundsAlgorithm;
    private final TvPipBoundsController mTvPipBoundsController;
    private final TvPipBoundsState mTvPipBoundsState;
    private final TvPipMenuController mTvPipMenuController;
    private final WindowManagerShellWrapper mWmShellWrapper;
    private final TvPipImpl mImpl = new TvPipImpl(this);
    private int mState = 0;
    private int mPinnedTaskId = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class TvPipImpl implements Pip {
        public TvPipImpl(TvPipController tvPipController) {
        }
    }

    private TvPipController(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, PipTaskOrganizer pipTaskOrganizer, PipTransitionController pipTransitionController, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, Handler handler, ShellExecutor shellExecutor) {
        int i = 0;
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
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
        TvPipController$$ExternalSyntheticLambda0 tvPipController$$ExternalSyntheticLambda0 = new TvPipController$$ExternalSyntheticLambda0();
        tvPipController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        TvPipActionsProvider tvPipActionsProvider = new TvPipActionsProvider(context, pipMediaController, tvPipController$$ExternalSyntheticLambda0);
        this.mTvPipActionsProvider = tvPipActionsProvider;
        this.mPipNotificationController = tvPipNotificationController;
        tvPipNotificationController.setTvPipActionsProvider(tvPipActionsProvider);
        this.mTvPipMenuController = tvPipMenuController;
        tvPipMenuController.setDelegate(this);
        tvPipMenuController.setTvPipActionsProvider(tvPipActionsProvider);
        this.mActionBroadcastReceiver = new ActionBroadcastReceiver(this, i);
        this.mAppOpsListener = pipAppOpsListener;
        this.mPipTaskOrganizer = pipTaskOrganizer;
        this.mPipTransitionController = pipTransitionController;
        this.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mWmShellWrapper = windowManagerShellWrapper;
        TvPipController$$ExternalSyntheticLambda1 tvPipController$$ExternalSyntheticLambda1 = new TvPipController$$ExternalSyntheticLambda1(i);
        tvPipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(tvPipController$$ExternalSyntheticLambda1, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIfPinnedTaskIsGone() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7413414301213376598L, 0L, TAG);
        }
        if (isPipShown() && getPinnedTaskInfo() == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 866645933854045784L, 0L, TAG);
            }
            onPipDisappeared();
        }
    }

    private void closeCurrentPiP(int i) {
        if (this.mPinnedTaskId != i) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8311709406698945574L, 0L, TAG);
            }
        } else {
            this.mPipTaskOrganizer.removePip();
            this.mTvPipMenuController.closeMenu();
            this.mPipNotificationController.dismiss();
        }
    }

    public static TvPipImpl create(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, PipTaskOrganizer pipTaskOrganizer, PipTransitionController pipTransitionController, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, Handler handler, ShellExecutor shellExecutor) {
        if (context.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return new TvPipController(context, shellInit, shellController, tvPipBoundsState, pipDisplayLayoutState, tvPipBoundsAlgorithm, tvPipBoundsController, pipTransitionState, pipAppOpsListener, pipTaskOrganizer, pipTransitionController, tvPipMenuController, pipMediaController, tvPipNotificationController, taskStackListenerImpl, pipParamsChangedForwarder, displayController, windowManagerShellWrapper, handler, shellExecutor).mImpl;
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            return null;
        }
        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6441558363058980342L, 0L, TAG);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeAction(int i) {
        if (i == 0) {
            movePipToFullscreen();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static TaskInfo getPinnedTaskInfo() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8230849722508131652L, 0L, TAG);
        }
        try {
            ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                return rootTaskInfo;
            }
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5121940486929958371L, 0L, TAG, String.valueOf(rootTaskInfo));
            return rootTaskInfo;
        } catch (RemoteException e) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                return null;
            }
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7131281476699307189L, 0L, TAG, String.valueOf(e));
            return null;
        }
    }

    private boolean isPipShown() {
        return this.mState != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$customClosePip$0() {
        closeCurrentPiP(this.mPinnedTaskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void movePipToFullscreen() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8197731963348764407L, 0L, TAG, String.valueOf(stateToName(this.mState)));
        }
        this.mPipTaskOrganizer.exitPip(this.mResizeAnimationDuration, false);
    }

    private void movePipToOppositeSide() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[2]) {
            ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6846639975632912401L, 0L, TAG);
        }
        if ((this.mTvPipBoundsState.getTvPipGravity() & 5) == 5) {
            movePip(21);
        } else if ((this.mTvPipBoundsState.getTvPipGravity() & 3) == 3) {
            movePip(22);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mPipTransitionController.registerPipTransitionCallback(this, this.mMainExecutor);
        reloadResources();
        registerPipParamsChangedListener(this.mPipParamsChangedForwarder);
        registerTaskStackListenerCallback(this.mTaskStackListener);
        registerWmShellPinnedStackListener(this.mWmShellWrapper);
        registerSessionListenerForCurrentUser();
        this.mDisplayController.addDisplayWindowListener(this);
        this.mShellController.addConfigurationChangeListener(this);
        this.mShellController.addUserChangeListener(this);
        PipAppOpsListener pipAppOpsListener = this.mAppOpsListener;
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        Objects.requireNonNull(pipTaskOrganizer);
        TvPipController$$ExternalSyntheticLambda0 tvPipController$$ExternalSyntheticLambda0 = new TvPipController$$ExternalSyntheticLambda0();
        tvPipController$$ExternalSyntheticLambda0.f$0 = pipTaskOrganizer;
        VarHandle.storeStoreFence();
        pipAppOpsListener.setCallback(tvPipController$$ExternalSyntheticLambda0);
    }

    private void onPipDisappeared() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6495626433647293780L, 0L, TAG, String.valueOf(stateToName(this.mState)));
        }
        this.mPipNotificationController.dismiss();
        this.mActionBroadcastReceiver.unregister();
        this.mTvPipMenuController.detach();
        this.mTvPipActionsProvider.reset();
        this.mTvPipBoundsState.resetTvPipState();
        this.mTvPipBoundsController.reset();
        setState(0);
        this.mPinnedTaskId = -1;
    }

    private void registerPipParamsChangedListener(PipParamsChangedForwarder pipParamsChangedForwarder) {
        pipParamsChangedForwarder.addListener(new PipParamsChangedForwarder.PipParamsChangedCallback() { // from class: com.android.wm.shell.pip.tv.TvPipController.2
            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onActionsChanged(List<RemoteAction> list, RemoteAction remoteAction) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 279437643836701163L, 0L, TvPipController.TAG);
                }
                TvPipController.this.mTvPipActionsProvider.setAppActions(list, remoteAction);
            }

            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onAspectRatioChanged(float f) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7595442758990706037L, 8L, TvPipController.TAG, Double.valueOf(f));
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
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3647187700805484128L, 8L, TvPipController.TAG, Double.valueOf(f));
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
        taskStackListenerImpl.addListener(new TaskStackListenerCallback() { // from class: com.android.wm.shell.pip.tv.TvPipController.1
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityPinned(String str, int i, int i2, int i3) {
                TaskInfo pinnedTaskInfo = TvPipController.getPinnedTaskInfo();
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2373672439175067448L, 0L, TvPipController.TAG, String.valueOf(pinnedTaskInfo));
                }
                if (pinnedTaskInfo == null || pinnedTaskInfo.topActivity == null) {
                    return;
                }
                TvPipController.this.mPinnedTaskId = pinnedTaskInfo.taskId;
                TvPipController.this.mPipMediaController.onActivityPinned();
                TvPipController.this.mActionBroadcastReceiver.register();
                TvPipController.this.mPipNotificationController.show(pinnedTaskInfo.topActivity.getPackageName());
                TvPipController.this.mTvPipBoundsController.reset();
                TvPipController.this.mAppOpsListener.onActivityPinned(str);
            }

            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
                if (runningTaskInfo.getWindowingMode() == 2) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4979873993535796922L, 0L, TvPipController.TAG);
                    }
                    TvPipController.this.movePipToFullscreen();
                }
            }

            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityUnpinned() {
                TvPipController.this.mAppOpsListener.onActivityUnpinned();
            }

            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onTaskStackChanged() {
                TvPipController.this.checkIfPinnedTaskIsGone();
            }
        });
    }

    private void registerWmShellPinnedStackListener(WindowManagerShellWrapper windowManagerShellWrapper) {
        try {
            windowManagerShellWrapper.addPinnedStackListener(new PinnedStackListenerForwarder.PinnedTaskListener() { // from class: com.android.wm.shell.pip.tv.TvPipController.3
                @Override // com.android.wm.shell.pip.PinnedStackListenerForwarder.PinnedTaskListener
                public void onImeVisibilityChanged(boolean z, int i) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1892833290182379896L, 28L, TvPipController.TAG, Boolean.valueOf(z), Long.valueOf(i));
                    }
                    if (z != TvPipController.this.mTvPipBoundsState.isImeShowing() || (z && i != TvPipController.this.mTvPipBoundsState.getImeHeight())) {
                        TvPipController.this.mTvPipBoundsState.setImeVisibility(z, i);
                        if (TvPipController.this.mState != 0) {
                            TvPipController.this.updatePinnedStackBounds();
                        }
                    }
                }
            });
        } catch (RemoteException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3755187530225272513L, 0L, TAG, String.valueOf(e));
            }
        }
    }

    private void reloadResources() {
        Resources resources = this.mContext.getResources();
        this.mResizeAnimationDuration = resources.getInteger(R.integer.config_pipResizeAnimationDuration);
        this.mPipForceCloseDelay = resources.getInteger(R.integer.config_pipForceCloseDelay);
        this.mEduTextWindowExitAnimationDuration = resources.getInteger(R.integer.pip_edu_text_window_exit_animation_duration);
    }

    private void setState(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8948713808089106786L, 0L, TAG, String.valueOf(stateToName(i)), String.valueOf(stateToName(this.mState)));
        }
        this.mState = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPictureInPictureMenu(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3296017463145675055L, 0L, TAG, String.valueOf(stateToName(this.mState)));
        }
        if (this.mState == 0) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5901316893469128733L, 0L, TAG);
            }
        } else {
            setState(2);
            TvPipMenuController tvPipMenuController = this.mTvPipMenuController;
            if (z) {
                tvPipMenuController.showMovementMenu();
            } else {
                tvPipMenuController.showMenu();
            }
            updatePinnedStackBounds();
        }
    }

    private static String stateToName(int i) {
        if (i == 0) {
            return "NO_PIP";
        }
        if (i == 1) {
            return "PIP";
        }
        if (i == 2) {
            return "PIP_MENU";
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown state "));
        return null;
    }

    private void togglePipExpansion() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4505438844166324675L, 0L, TAG);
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
        if (this.mState == 0) {
            return;
        }
        boolean zIsInMoveMode = this.mTvPipMenuController.isInMoveMode();
        this.mTvPipBoundsController.recalculatePipBounds(zIsInMoveMode, this.mState == 2 || zIsInMoveMode, i, z);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void closeEduText() {
        updatePinnedStackBounds(this.mEduTextWindowExitAnimationDuration, false);
    }

    public void closePip() {
        closeCurrentPiP(this.mPinnedTaskId);
    }

    public void customClosePip() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        TvPipController$$ExternalSyntheticLambda1 tvPipController$$ExternalSyntheticLambda1 = new TvPipController$$ExternalSyntheticLambda1(1);
        tvPipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(tvPipController$$ExternalSyntheticLambda1, this.mPipForceCloseDelay);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void movePip(int i) {
        if (this.mTvPipBoundsAlgorithm.updateGravity(i)) {
            this.mTvPipMenuController.updateGravity(this.mTvPipBoundsState.getTvPipGravity());
            updatePinnedStackBounds();
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4164776735959008824L, 0L, TAG);
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5562260811422645888L, 0L, TAG, String.valueOf(stateToName(this.mState)));
        }
        int defaultGravity = this.mTvPipBoundsState.getDefaultGravity() & 7;
        reloadResources();
        this.mPipNotificationController.onConfigurationChanged();
        this.mTvPipBoundsAlgorithm.onConfigurationChanged(this.mContext);
        this.mTvPipBoundsState.onConfigurationChanged();
        this.mPipDisplayLayoutState.onConfigurationChanged();
        int defaultGravity2 = this.mTvPipBoundsState.getDefaultGravity() & 7;
        if (!isPipShown() || defaultGravity == defaultGravity2) {
            return;
        }
        movePipToOppositeSide();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onDensityOrFontScaleChanged() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3309627691538201658L, 0L, TAG);
        }
        updatePinnedStackBounds();
        this.mTvPipMenuController.reloadMenu();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2093080420658199149L, 20L, TAG, Long.valueOf(i), Long.valueOf(this.mPipDisplayLayoutState.getDisplayId()));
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
            boolean z = !Objects.equals(set2, this.mTvPipBoundsState.getUnrestrictedKeepClearAreas());
            this.mTvPipBoundsState.setKeepClearAreas(set, set2);
            updatePinnedStackBounds(this.mResizeAnimationDuration, z);
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuController.Delegate
    public void onMenuClosed() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5090719682485828719L, 0L, TAG, String.valueOf(stateToName(this.mState)));
        }
        setState(1);
        updatePinnedStackBounds();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipBoundsController.PipBoundsListener
    public void onPipTargetBoundsChange(Rect rect, int i) {
        if (this.mPipTransitionState.hasEnteredPip()) {
            this.mPipTaskOrganizer.scheduleAnimateResizePip(rect, i, null);
            this.mTvPipMenuController.onPipTransitionToTargetBoundsStarted(rect);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public void onPipTransitionCanceled(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -220013165965133148L, 0L, TAG, String.valueOf(stateToName(this.mState)));
        }
        this.mTvPipActionsProvider.updatePipExpansionState(this.mTvPipBoundsState.isTvPipExpanded());
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public void onPipTransitionFinished(int i) {
        boolean zIsInPipDirection = PipAnimationController.isInPipDirection(i);
        if (zIsInPipDirection && this.mState == 0) {
            setState(1);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4758155527551501124L, 16L, TAG, String.valueOf(stateToName(this.mState)), Long.valueOf(i));
        }
        this.mTvPipMenuController.onPipTransitionFinished(zIsInPipDirection);
        this.mTvPipActionsProvider.updatePipExpansionState(this.mTvPipBoundsState.isTvPipExpanded());
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public void onPipTransitionStarted(int i, Rect rect) {
        if (PipAnimationController.isInPipDirection(i) && this.mState == 0) {
            updateExpansionState();
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3544185389804343122L, 16L, TAG, String.valueOf(stateToName(this.mState)), Long.valueOf(i));
        }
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
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7771329283681077830L, 0L, TvPipController.TAG, String.valueOf(action));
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
