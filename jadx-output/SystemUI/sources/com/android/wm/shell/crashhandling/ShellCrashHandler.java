package com.android.wm.shell.crashhandling;

import android.app.ActivityManager;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.NoOpTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShellCrashHandler {
    private final Optional<BubbleHelper> bubbleHelper;
    private final DesktopState desktopState;
    private final HomeIntentProvider homeIntentProvider;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Transitions transitions;

    public ShellCrashHandler(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, HomeIntentProvider homeIntentProvider, DesktopState desktopState, Optional<BubbleHelper> optional, ShellInit shellInit) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.transitions = transitions;
        this.homeIntentProvider = homeIntentProvider;
        this.desktopState = desktopState;
        this.bubbleHelper = optional;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.crashhandling.ShellCrashHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                ShellCrashHandler.this.onInit();
            }
        }, this);
    }

    private final WindowContainerTransaction addLaunchHomePendingIntent(WindowContainerTransaction windowContainerTransaction, int i) {
        HomeIntentProvider.addLaunchHomePendingIntent$default(this.homeIntentProvider, windowContainerTransaction, i, null, 4, null);
        return windowContainerTransaction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBubbleTaskCleanup(BubbleHelper bubbleHelper) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Iterator<ActivityManager.RunningTaskInfo> it = this.shellTaskOrganizer.getRunningTasks().iterator();
        while (it.hasNext()) {
            ActivityManager.RunningTaskInfo next = it.next();
            if (bubbleHelper.isAppBubbleTask(next)) {
                BubbleHelper bubbleHelper2 = bubbleHelper;
                windowContainerTransaction.merge(BubbleUtils.getExitBubbleTransaction$default(bubbleHelper2, next.token, null, false, false, 24, null), true);
                bubbleHelper = bubbleHelper2;
            }
        }
        if (windowContainerTransaction.isEmpty()) {
            return;
        }
        addLaunchHomePendingIntent(windowContainerTransaction, 0);
        this.transitions.startTransition(6, windowContainerTransaction, new NoOpTransitionHandler());
    }

    private final void handleCrashIfNeeded() {
        this.bubbleHelper.ifPresent(new Consumer() { // from class: com.android.wm.shell.crashhandling.ShellCrashHandler.handleCrashIfNeeded.1
            @Override // java.util.function.Consumer
            public final void accept(BubbleHelper bubbleHelper) {
                ShellCrashHandler.this.handleBubbleTaskCleanup(bubbleHelper);
            }
        });
        handlePipTaskCleanup();
    }

    private final void handlePipTaskCleanup() {
        Iterator<ActivityManager.RunningTaskInfo> it = this.shellTaskOrganizer.getRunningTasks().iterator();
        while (it.hasNext()) {
            ActivityManager.RunningTaskInfo next = it.next();
            if (next.getWindowingMode() == 2) {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.removeTask(next.token);
                this.transitions.startTransition(2, windowContainerTransaction, null);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        handleCrashIfNeeded();
    }
}
