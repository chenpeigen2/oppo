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
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.splitscreen.tv.TvSplitMenuController;
import com.android.wm.shell.transition.Transitions;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvStageCoordinator extends StageCoordinator implements TvSplitMenuController.StageController {
    private final TvSplitMenuController mTvSplitMenuController;

    public TvStageCoordinator(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, ShellExecutor shellExecutor, Handler handler, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, SplitState splitState, SystemWindows systemWindows, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer) {
        super(context, i, syncTransactionQueue, shellTaskOrganizer, displayController, displayImeController, displayInsetsController, transitions, transactionPool, iconProvider, shellExecutor, handler, optional, launchAdjacentController, Optional.empty(), splitState, Optional.empty(), Optional.empty(), rootTaskDisplayAreaOrganizer, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, Optional.empty(), Optional.empty());
        this.mTvSplitMenuController = new TvSplitMenuController(context, this, systemWindows, handler);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinator, com.android.wm.shell.splitscreen.tv.TvSplitMenuController.StageController
    public void exitStage(@SplitScreenConstants.SplitPosition int i) {
        super.exitStage(i);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinator, com.android.wm.shell.splitscreen.tv.TvSplitMenuController.StageController
    public void grantFocusToStage(@SplitScreenConstants.SplitPosition int i) {
        super.grantFocusToStage(i);
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinator
    public void onSplitScreenEnter() {
        this.mTvSplitMenuController.addSplitMenuViewToSystemWindows();
        this.mTvSplitMenuController.registerBroadcastReceiver();
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinator
    public void onSplitScreenExit() {
        this.mTvSplitMenuController.unregisterBroadcastReceiver();
        this.mTvSplitMenuController.removeSplitMenuViewFromSystemWindows();
    }

    @Override // com.android.wm.shell.splitscreen.tv.TvSplitMenuController.StageController
    public void swapStages() {
        onDoubleTappedDivider();
    }
}
