package com.android.wm.shell.splitscreen;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StageCoordinator2 extends StageCoordinator {
    public StageCoordinator2(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, ShellExecutor shellExecutor, Handler handler, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, SplitState splitState, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<PackageUpdateController> optional6) {
        super(context, i, syncTransactionQueue, shellTaskOrganizer, displayController, displayImeController, displayInsetsController, transitions, transactionPool, iconProvider, shellExecutor, handler, optional, launchAdjacentController, optional2, splitState, optional3, optional4, rootTaskDisplayAreaOrganizer, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, optional5, optional6);
    }

    public StageCoordinator2(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, SplitLayout splitLayout, Transitions transitions, TransactionPool transactionPool, ShellExecutor shellExecutor, Handler handler, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, SplitState splitState, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<PackageUpdateController> optional6) {
        super(context, i, syncTransactionQueue, shellTaskOrganizer, stageTaskListener, stageTaskListener2, displayController, displayImeController, displayInsetsController, splitLayout, transitions, transactionPool, shellExecutor, handler, optional, launchAdjacentController, optional2, splitState, optional3, optional4, rootTaskDisplayAreaOrganizer, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, optional5, optional6);
    }
}
