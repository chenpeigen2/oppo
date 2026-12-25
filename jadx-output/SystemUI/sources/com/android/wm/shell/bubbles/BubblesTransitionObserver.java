package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.os.Binder;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BubblesTransitionObserver implements Transitions.TransitionObserver {
    private final BubbleController mBubbleController;
    private final BubbleData mBubbleData;
    private final TaskViewTransitions mTaskViewTransitions;

    public BubblesTransitionObserver(BubbleController bubbleController, BubbleData bubbleData, TaskViewTransitions taskViewTransitions) {
        this.mBubbleController = bubbleController;
        this.mBubbleData = bubbleData;
        this.mTaskViewTransitions = taskViewTransitions;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void collapseBubbleIfNeeded(android.window.TransitionInfo r11) {
        /*
            r10 = this;
            com.android.wm.shell.bubbles.BubbleController r0 = r10.mBubbleController
            boolean r0 = r0.isStackAnimating()
            if (r0 != 0) goto Lc7
            com.android.wm.shell.bubbles.BubbleData r0 = r10.mBubbleData
            boolean r0 = r0.isExpanded()
            if (r0 == 0) goto Lc7
            com.android.wm.shell.bubbles.BubbleData r0 = r10.mBubbleData
            com.android.wm.shell.bubbles.BubbleViewProvider r0 = r0.getSelectedBubble()
            if (r0 != 0) goto L1a
            goto Lc7
        L1a:
            com.android.wm.shell.bubbles.BubbleData r0 = r10.mBubbleData
            com.android.wm.shell.bubbles.BubbleViewProvider r0 = r0.getSelectedBubble()
            int r0 = r0.getTaskId()
            r1 = -1
            if (r0 != r1) goto L29
            goto Lc7
        L29:
            com.android.wm.shell.bubbles.BubbleController r1 = r10.mBubbleController
            int r1 = r1.getCurrentViewDisplayId()
            java.util.List r11 = r11.getChanges()
            java.util.Iterator r11 = r11.iterator()
        L37:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Lc7
            java.lang.Object r2 = r11.next()
            android.window.TransitionInfo$Change r2 = (android.window.TransitionInfo.Change) r2
            int r3 = r2.getMode()
            boolean r3 = com.android.wm.shell.shared.TransitionUtil.isOpeningType(r3)
            if (r3 != 0) goto L4e
            goto L37
        L4e:
            int r3 = r2.getEndDisplayId()
            if (r3 == r1) goto L55
            goto L37
        L55:
            android.app.ActivityManager$RunningTaskInfo r3 = r2.getTaskInfo()
            android.window.ActivityTransitionInfo r2 = r2.getActivityTransitionInfo()
            r4 = 1
            if (r3 == 0) goto L99
            int r2 = r3.taskId
            boolean r2 = r10.shouldBypassCollapseForTask(r2, r0)
            if (r2 == 0) goto L69
            goto L37
        L69:
            boolean r2 = com.android.wm.shell.shared.bubbles.BubbleFlagHelper.enableCreateAnyBubble()
            if (r2 == 0) goto La6
            com.android.wm.shell.bubbles.BubbleController r2 = r10.mBubbleController
            com.android.wm.shell.bubbles.BubbleHelper r2 = r2.getBubbleHelper()
            boolean r2 = r2.isAppBubbleTask(r3)
            if (r2 == 0) goto La6
            boolean[] r2 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled
            boolean r2 = r2[r4]
            if (r2 == 0) goto L37
            int r2 = r3.taskId
            long r2 = (long) r2
            com.android.wm.shell.protolog.ShellProtoLogGroup r4 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r9 = new java.lang.Object[]{r2}
            r5 = 5614878094421278147(0x4dec0de0c31a3dc3, double:2.363562588264865E67)
            r7 = 1
            com.android.internal.protolog.ProtoLogImpl_938057023.d(r4, r5, r7, r9)
            goto L37
        L99:
            if (r2 == 0) goto L37
            int r2 = r2.getTaskId()
            boolean r2 = r10.shouldBypassCollapseForTask(r2, r0)
            if (r2 == 0) goto La6
            goto L37
        La6:
            boolean[] r11 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled
            boolean r11 = r11[r4]
            if (r11 == 0) goto Lc1
            long r0 = (long) r0
            com.android.wm.shell.protolog.ShellProtoLogGroup r2 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r7 = new java.lang.Object[]{r11}
            r3 = 4449945987885578789(0x3dc1624c95983a25, double:3.162127738415431E-11)
            r5 = 1
            com.android.internal.protolog.ProtoLogImpl_938057023.d(r2, r3, r5, r7)
        Lc1:
            com.android.wm.shell.bubbles.BubbleData r10 = r10.mBubbleData
            r11 = 0
            r10.setExpanded(r11)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubblesTransitionObserver.collapseBubbleIfNeeded(android.window.TransitionInfo):void");
    }

    private void removeBubbleIfLaunchingToAnotherRootTask(TransitionInfo transitionInfo) {
        Bubble bubbleInStackWithTaskId;
        Iterator it = transitionInfo.getChanges().iterator();
        while (it.hasNext()) {
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) it.next()).getTaskInfo();
            if (taskInfo != null && (bubbleInStackWithTaskId = this.mBubbleData.getBubbleInStackWithTaskId(taskInfo.taskId)) != null && BubbleUtils.isBubbleMovedToAnotherRootTask(taskInfo, this.mBubbleController.getBubbleHelper())) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3402721898917449596L, 1L, Long.valueOf(taskInfo.taskId));
                }
                TaskViewTaskController controller = bubbleInStackWithTaskId.getTaskView().getController();
                ShellTaskOrganizer taskOrganizer = controller.getTaskOrganizer();
                WindowContainerTransaction exitBubbleTransaction = BubbleUtils.getExitBubbleTransaction(this.mBubbleController.getBubbleHelper(), taskInfo.token, bubbleInStackWithTaskId.getTaskView().getCaptionInsetsOwner(), false, false);
                Binder binder = new Binder();
                this.mTaskViewTransitions.enqueueRunningExternal(controller, binder);
                taskOrganizer.applyTransaction(exitBubbleTransaction);
                controller.notifyTaskRemovalStarted(taskInfo);
                this.mTaskViewTransitions.removePendingTransitions(controller);
                this.mTaskViewTransitions.onExternalDone(binder);
            }
        }
    }

    private boolean shouldBypassCollapseForTask(int i, int i2) {
        if (i == -1) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2914329121412363628L, 0L, null);
            }
            return true;
        }
        if (i == i2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5665885053458919595L, 1L, Long.valueOf(i));
            }
            return true;
        }
        if (!this.mBubbleController.getBubbleHelper().isAppBubbleRootTask(i)) {
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8632066407970032039L, 1L, Long.valueOf(i));
        }
        return true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        this.mBubbleController.handleFoldDisplayChangeTransitionFinished(iBinder);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        this.mBubbleController.handleBubbleBoundsMergedIntoFold(iBinder, iBinder2);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        collapseBubbleIfNeeded(transitionInfo);
        if (BubbleFlagHelper.enableCreateAnyBubble() && TransitionUtil.isOpeningType(transitionInfo.getType()) && this.mBubbleData.hasBubbles()) {
            removeBubbleIfLaunchingToAnotherRootTask(transitionInfo);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
    }
}
