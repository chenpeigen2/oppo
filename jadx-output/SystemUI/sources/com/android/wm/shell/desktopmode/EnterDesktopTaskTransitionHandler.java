package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.os.IBinder;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class EnterDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    private static final String TAG = "EnterDesktopTaskTransitionHandler";
    private final Context mContext;
    private final InteractionJankMonitor mInteractionJankMonitor;
    private final LatencyTracker mLatencyTracker;
    private OnTaskResizeAnimationListener mOnTaskResizeAnimationListener;
    private final List<IBinder> mPendingTransitionTokens;
    private int mToDesktopAnimationDurationMs;
    private final Supplier<SurfaceControl.Transaction> mTransactionSupplier;
    private final Transitions mTransitions;

    public EnterDesktopTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker, Supplier<SurfaceControl.Transaction> supplier) {
        this.mPendingTransitionTokens = new ArrayList();
        this.mContext = context;
        this.mTransitions = transitions;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mLatencyTracker = latencyTracker;
        this.mTransactionSupplier = supplier;
        this.mToDesktopAnimationDurationMs = context.getResources().getInteger(R.integer.to_desktop_animation_duration_ms);
    }

    private boolean animateMoveToDesktop(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = 0;
        if (this.mOnTaskResizeAnimationListener == null) {
            Slog.e(TAG, "onTaskResizeAnimationListener is not available for this transition");
            return false;
        }
        Context context = this.mContext;
        Supplier<SurfaceControl.Transaction> supplier = this.mTransactionSupplier;
        Objects.requireNonNull(supplier);
        EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 = new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1(i);
        enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1.f$0 = supplier;
        VarHandle.storeStoreFence();
        EnterDesktopTaskAnimator enterDesktopTaskAnimator = new EnterDesktopTaskAnimator(context, enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1, this.mOnTaskResizeAnimationListener);
        EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda12 = new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1(1);
        enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        enterDesktopTaskAnimator.animate(change, transaction, transaction2, transitionFinishCallback, enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda12);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$animateMoveToDesktop$0() {
        this.mInteractionJankMonitor.end(AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        this.mInteractionJankMonitor.end(SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
        return Unit.INSTANCE;
    }

    private boolean startChangeTransition(IBinder iBinder, int i, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!this.mPendingTransitionTokens.contains(iBinder)) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (DesktopModeTransitionTypes.isEnterDesktopModeTransition(i) && taskInfo.getWindowingMode() == 5) {
            return animateMoveToDesktop(change, transaction, transaction2, transitionFinishCallback);
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public IBinder moveToDesktop(WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource) {
        IBinder iBinderStartTransition = this.mTransitions.startTransition(DesktopModeTransitionTypes.getEnterTransitionType(desktopModeTransitionSource), windowContainerTransaction, this);
        this.mPendingTransitionTokens.add(iBinderStartTransition);
        return iBinderStartTransition;
    }

    public void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.mOnTaskResizeAnimationListener = onTaskResizeAnimationListener;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler;
        IBinder iBinder2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        ActivityManager.RunningTaskInfo taskInfo;
        boolean zStartChangeTransition = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if ((change.getFlags() & 2) == 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId != -1 && change.getMode() == 6) {
                enterDesktopTaskTransitionHandler = this;
                iBinder2 = iBinder;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
                zStartChangeTransition = enterDesktopTaskTransitionHandler.startChangeTransition(iBinder2, transitionInfo.getType(), change, transaction3, transaction4, transitionFinishCallback2) | zStartChangeTransition;
            } else {
                enterDesktopTaskTransitionHandler = this;
                iBinder2 = iBinder;
                transaction3 = transaction;
                transaction4 = transaction2;
                transitionFinishCallback2 = transitionFinishCallback;
            }
            this = enterDesktopTaskTransitionHandler;
            iBinder = iBinder2;
            transaction = transaction3;
            transaction2 = transaction4;
            transitionFinishCallback = transitionFinishCallback2;
        }
        EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler2 = this;
        IBinder iBinder3 = iBinder;
        if (zStartChangeTransition && transitionInfo.getType() == 1101) {
            enterDesktopTaskTransitionHandler2.mLatencyTracker.onActionEnd(31);
        }
        enterDesktopTaskTransitionHandler2.mPendingTransitionTokens.remove(iBinder3);
        return zStartChangeTransition;
    }

    public EnterDesktopTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker) {
        this(transitions, context, interactionJankMonitor, latencyTracker, new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0());
    }
}
