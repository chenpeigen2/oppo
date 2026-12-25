package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.animation.DesktopToFullscreenTaskAnimator;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ExitDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    public static final int FULLSCREEN_ANIMATION_DURATION = 336;
    private final Context mContext;
    private final DisplayController mDisplayController;

    @ShellMainThread
    private final Handler mHandler;
    private final InteractionJankMonitor mInteractionJankMonitor;
    private final LatencyTracker mLatencyTracker;
    private Function0 mOnAnimationFinishedCallback;
    private OnTaskResizeAnimationListener mOnTaskResizeAnimationListener;
    private final List<IBinder> mPendingTransitionTokens;
    private Point mPosition;
    private final Supplier<SurfaceControl.Transaction> mTransactionSupplier;
    private final Transitions mTransitions;

    private ExitDesktopTaskTransitionHandler(Transitions transitions, Supplier<SurfaceControl.Transaction> supplier, Context context, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, DisplayController displayController) {
        this.mPendingTransitionTokens = new ArrayList();
        this.mTransitions = transitions;
        this.mTransactionSupplier = supplier;
        this.mContext = context;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mLatencyTracker = LatencyTracker.getInstance(context);
        this.mHandler = handler;
        this.mDisplayController = displayController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$startChangeTransition$0() {
        Function0 function0 = this.mOnAnimationFinishedCallback;
        if (function0 != null) {
            function0.invoke();
        }
        this.mInteractionJankMonitor.end(108);
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.mOnTaskResizeAnimationListener = onTaskResizeAnimationListener;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler;
        IBinder iBinder2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        ActivityManager.RunningTaskInfo taskInfo;
        boolean zStartChangeTransition = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if ((change.getFlags() & 2) == 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId != -1 && change.getMode() == 6) {
                exitDesktopTaskTransitionHandler = this;
                iBinder2 = iBinder;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
                zStartChangeTransition = exitDesktopTaskTransitionHandler.startChangeTransition(iBinder2, transitionInfo.getType(), change, transaction3, transaction4, transitionFinishCallback2) | zStartChangeTransition;
            } else {
                exitDesktopTaskTransitionHandler = this;
                iBinder2 = iBinder;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
            }
            this = exitDesktopTaskTransitionHandler;
            iBinder = iBinder2;
            transaction = transaction3;
            transaction2 = transaction4;
            transitionFinishCallback = transitionFinishCallback2;
        }
        ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler2 = this;
        exitDesktopTaskTransitionHandler2.mPendingTransitionTokens.remove(iBinder);
        if (zStartChangeTransition) {
            exitDesktopTaskTransitionHandler2.mLatencyTracker.onActionEnd(32);
        }
        return zStartChangeTransition;
    }

    @VisibleForTesting
    public boolean startChangeTransition(IBinder iBinder, int i, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!this.mPendingTransitionTokens.contains(iBinder)) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (!DesktopModeTransitionTypes.isExitDesktopModeTransition(i) || taskInfo.getWindowingMode() != 1) {
            return false;
        }
        this.mInteractionJankMonitor.begin(change.getLeash(), this.mContext, this.mHandler, 108);
        Context context = this.mContext;
        Supplier<SurfaceControl.Transaction> supplier = this.mTransactionSupplier;
        Objects.requireNonNull(supplier);
        EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 = new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1(0);
        enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1.f$0 = supplier;
        VarHandle.storeStoreFence();
        DesktopToFullscreenTaskAnimator desktopToFullscreenTaskAnimator = new DesktopToFullscreenTaskAnimator(context, enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1, this.mDisplayController, this.mOnTaskResizeAnimationListener);
        ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = new ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0();
        exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        desktopToFullscreenTaskAnimator.animate(change, transaction, transitionFinishCallback, exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0, this.mPosition);
        return true;
    }

    public IBinder startTransition(DesktopModeTransitionSource desktopModeTransitionSource, WindowContainerTransaction windowContainerTransaction, Point point, Function0 function0) {
        this.mLatencyTracker.onActionStart(32);
        this.mPosition = point;
        this.mOnAnimationFinishedCallback = function0;
        IBinder iBinderStartTransition = this.mTransitions.startTransition(DesktopModeTransitionTypes.getExitTransitionType(desktopModeTransitionSource), windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    public ExitDesktopTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, DisplayController displayController) {
        this(transitions, new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), context, interactionJankMonitor, handler, displayController);
    }
}
