package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.transition.Transitions;
import com.oplus.onehanded.OneHandedConstant;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowDragTransitionHandler implements Transitions.TransitionHandler {
    private final InteractionJankMonitor interactionJankMonitor;
    private final MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController;

    public WindowDragTransitionHandler(MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, InteractionJankMonitor interactionJankMonitor) {
        this.multiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        this.interactionJankMonitor = interactionJankMonitor;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (transaction != null) {
            this.multiDisplayDragMoveIndicatorController.disposeAllIndicators(transaction);
        }
        this.interactionJankMonitor.end(OneHandedConstant.ARROW_BITMAP_WIDTH);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            Rect endAbsBounds = change.getEndAbsBounds();
            Point endRelOffset = change.getEndRelOffset();
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null) {
                this.multiDisplayDragMoveIndicatorController.onDragEnd(taskInfo.taskId, transaction2);
            }
        }
        this.interactionJankMonitor.end(OneHandedConstant.ARROW_BITMAP_WIDTH);
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        return true;
    }
}
