package com.android.wm.shell.splitscreen.tv;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvSplitScreenController extends SplitScreenController {
    private final IActivityTaskManager mActivityTaskManager;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private final DisplayImeController mDisplayImeController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final IconProvider mIconProvider;
    private final LaunchAdjacentController mLaunchAdjacentController;
    private final MSDLPlayer mMSDLPlayer;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final Optional<RecentTasksController> mRecentTasksOptional;
    private final RootDisplayAreaOrganizer mRootDisplayAreaOrganizer;
    private final RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    private final SplitState mSplitState;
    private final SyncTransactionQueue mSyncQueue;
    private final SystemWindows mSystemWindows;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TransactionPool mTransactionPool;
    private final Transitions mTransitions;

    public TvSplitScreenController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, MultiInstanceHelper multiInstanceHelper, SplitState splitState, ShellExecutor shellExecutor, Handler handler, SystemWindows systemWindows, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer) {
        super(context, shellInit, shellCommandHandler, shellController, shellTaskOrganizer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, displayImeController, displayInsetsController, null, transitions, transactionPool, iconProvider, optional, launchAdjacentController, Optional.empty(), Optional.empty(), Optional.empty(), null, multiInstanceHelper, splitState, shellExecutor, handler, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, Optional.empty(), Optional.empty(), Optional.empty());
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mTransitions = transitions;
        this.mTransactionPool = transactionPool;
        this.mIconProvider = iconProvider;
        this.mRecentTasksOptional = optional;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mSplitState = splitState;
        this.mMSDLPlayer = mSDLPlayer;
        this.mMainHandler = handler;
        this.mSystemWindows = systemWindows;
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mRootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
        this.mActivityTaskManager = iActivityTaskManager;
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreenController
    public StageCoordinator createStageCoordinator() {
        return new TvStageCoordinator(this.mContext, 0, this.mSyncQueue, this.mTaskOrganizer, this.mDisplayController, this.mDisplayImeController, this.mDisplayInsetsController, this.mTransitions, this.mTransactionPool, this.mIconProvider, this.mMainExecutor, this.mMainHandler, this.mRecentTasksOptional, this.mLaunchAdjacentController, this.mSplitState, this.mSystemWindows, this.mRootTDAOrganizer, this.mRootDisplayAreaOrganizer, getDesktopState(), this.mActivityTaskManager, this.mMSDLPlayer);
    }
}
