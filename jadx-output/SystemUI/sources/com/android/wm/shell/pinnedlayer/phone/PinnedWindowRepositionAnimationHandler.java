package com.android.wm.shell.pinnedlayer.phone;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskRepositionAnimationListener;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedWindowRepositionAnimationHandler implements Transitions.TransitionHandler {
    private OnTaskRepositionAnimationListener onTaskRepositionAnimationListener;
    private Rect startBounds;
    private final Transitions transitions;
    private final PinnedWindowRepositionAnimator windowRepositionAnimator;
    private Function1 onAnimationStartCallback = new PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda0(2);
    private Function1 onAnimationCanceled = new PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda0(3);

    public PinnedWindowRepositionAnimationHandler(Transitions transitions, PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator) {
        this.transitions = transitions;
        this.windowRepositionAnimator = pinnedWindowRepositionAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAnimationCanceled$lambda$1(SurfaceControl.Transaction transaction) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAnimationStartCallback$lambda$0(SurfaceControl.Transaction transaction) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$5(PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandler, int i, SurfaceControl.Transaction transaction) {
        pinnedWindowRepositionAnimationHandler.onAnimationStartCallback.invoke(transaction);
        OnTaskRepositionAnimationListener onTaskRepositionAnimationListener = pinnedWindowRepositionAnimationHandler.onTaskRepositionAnimationListener;
        if (onTaskRepositionAnimationListener != null) {
            onTaskRepositionAnimationListener.onAnimationStart(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$6(PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandler, int i, Transitions.TransitionFinishCallback transitionFinishCallback) {
        OnTaskRepositionAnimationListener onTaskRepositionAnimationListener = pinnedWindowRepositionAnimationHandler.onTaskRepositionAnimationListener;
        if (onTaskRepositionAnimationListener != null) {
            onTaskRepositionAnimationListener.onAnimationEnd(i);
        }
        pinnedWindowRepositionAnimationHandler.startBounds = null;
        transitionFinishCallback.onTransitionFinished(null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void startTransition$default(PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandler, TaskInfo taskInfo, Rect rect, Rect rect2, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 2) != 0) {
            rect = null;
        }
        Rect rect3 = rect;
        if ((i & 8) != 0) {
            function1 = new PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda0(0);
        }
        Function1 function13 = function1;
        if ((i & 16) != 0) {
            function12 = new PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda0(1);
        }
        pinnedWindowRepositionAnimationHandler.startTransition(taskInfo, rect3, rect2, function13, function12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startTransition$lambda$2(SurfaceControl.Transaction transaction) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startTransition$lambda$3(SurfaceControl.Transaction transaction) {
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (transaction != null) {
            this.onAnimationCanceled.invoke(transaction);
        }
    }

    public final void setOnTaskRepositionAnimationListener(OnTaskRepositionAnimationListener onTaskRepositionAnimationListener) {
        this.onTaskRepositionAnimationListener = onTaskRepositionAnimationListener;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TransitionInfo.Change) next).getMode() == 6) {
                break;
            }
        }
        TransitionInfo.Change change = (TransitionInfo.Change) next;
        if (change == null) {
            return false;
        }
        SurfaceControl leash = change.getLeash();
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return false;
        }
        int i = taskInfo.taskId;
        Rect startAbsBounds = this.startBounds;
        if (startAbsBounds == null) {
            startAbsBounds = change.getStartAbsBounds();
        }
        Rect rect = startAbsBounds;
        Rect endAbsBounds = change.getEndAbsBounds();
        transaction2.setPosition(leash, endAbsBounds.left, endAbsBounds.top);
        PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator = this.windowRepositionAnimator;
        PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda4 pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda4 = new PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda4();
        pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda4.f$0 = this;
        pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5 pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5 = new PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5();
        pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5.f$0 = this;
        pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5.f$1 = i;
        pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        PinnedWindowRepositionAnimator.start$default(pinnedWindowRepositionAnimator, leash, rect, endAbsBounds, transaction, null, pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda4, pinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda5, 16, null);
        return true;
    }

    public final void startTransition(TaskInfo taskInfo, Rect rect, Rect rect2, Function1 function1, Function1 function12) {
        this.startBounds = rect;
        this.onAnimationStartCallback = function1;
        this.onAnimationCanceled = function12;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(taskInfo.token, rect2);
        this.transitions.startTransition(6, windowContainerTransaction, this);
    }
}
