package com.android.systemui.mediaprojection.taskswitcher.ui;

import android.app.NotificationManager;
import android.content.Context;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaskSwitcherNotificationCoordinator {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_ACTION_TASK = "extra_task";
    private static final String GO_BACK_ACTION = "com.android.systemui.mediaprojection.GO_BACK";
    private static final String SWITCH_ACTION = "com.android.systemui.mediaprojection.SWITCH_TASK";
    private static final String TAG = "TaskSwitchNotifCoord";
    private final CoroutineScope applicationScope;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final NotificationManager notificationManager;
    private final TaskSwitcherNotificationViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TaskSwitcherNotificationCoordinator(Context context, NotificationManager notificationManager, CoroutineScope coroutineScope, TaskSwitcherNotificationViewModel taskSwitcherNotificationViewModel, BroadcastDispatcher broadcastDispatcher) {
        this.context = context;
        this.notificationManager = notificationManager;
        this.applicationScope = coroutineScope;
        this.viewModel = taskSwitcherNotificationViewModel;
        this.broadcastDispatcher = broadcastDispatcher;
    }
}
