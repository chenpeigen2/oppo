package com.oplus.flexibletask.animation;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.Debug;
import android.os.IBinder;
import android.os.Looper;
import android.util.ArraySet;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.transition.OplusTransitionReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusFlexibleRotationBaseMixedTransition {
    static final long FLEXIBLE_ROTATION_ANIM_TIME_OUT = 1000;
    static final int MAX_FLIGHT_SUB_ANIMATION_COUNT = 2;
    static final int MIXED_TYPE_DEFAULT = 0;
    static final int MIXED_TYPE_RECENT = 1;
    static final int MIXED_TYPE_REMOTE = 2;
    final OplusFlexibleTaskRotationController mFlexibleTaskRotationController;
    Transitions.TransitionHandler mHostHandler;
    Runnable mHostTimeOutRunnable;
    final ShellExecutor mMainExecutor;
    int mMixedType;
    final String mTag;
    final IBinder mTransition;
    final Transitions mTransitions;
    final ArraySet<OplusFlexibleRotationSpringAnimation> mSplitFlexibleAnimList = new ArraySet<>();
    final ArraySet<SurfaceControl.Transaction> mMergeFinishTransactionList = new ArraySet<>();
    boolean mDefaultApplyFlexibleRotationImmediate = false;
    boolean mCleanup = false;
    boolean mFlexibleRotationAnimHasRequestFinish = false;
    boolean mHasHostTransitionRequestFinish = false;
    int mCreateMixedTransitionReason = 0;
    int mInFlightSubAnimations = 0;
    TransitionInfo mOriginalInfo = null;
    WindowContainerTransaction mFinishWCT = null;
    SurfaceControl.Transaction mFinishT = null;
    Transitions.TransitionFinishCallback mOriginalHostFinishCallback = null;
    Transitions.TransitionFinishCallback mWrapFinishCallback = null;

    public OplusFlexibleRotationBaseMixedTransition(@NonNull IBinder iBinder, int i, @NonNull ShellExecutor shellExecutor, @NonNull Transitions.TransitionHandler transitionHandler) {
        this.mTransition = iBinder;
        this.mMixedType = i;
        this.mMainExecutor = shellExecutor;
        this.mHostHandler = transitionHandler;
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = OplusFlexibleTaskRotationController.getInstance();
        this.mFlexibleTaskRotationController = oplusFlexibleTaskRotationController;
        this.mTransitions = oplusFlexibleTaskRotationController.getTransitions();
        this.mTag = getClass().getSimpleName() + "[" + Integer.toHexString(iBinder.hashCode()) + "]";
    }

    private String convertTypeToString(int i) {
        return i != 1 ? i != 2 ? "Default" : "Remote" : "Recent";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unBindFromHostTransition$0(Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (transitionFinishCallback != null) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            OplusTransitionReflectionHelper.methodInvokeOnExt(windowContainerTransaction, OplusFlexibleTaskRotationController.METHOD_WCT_SET_FLEXIBLE_ROTATION_ANIM_FINISH, new Class[]{Boolean.TYPE}, Boolean.TRUE);
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        } else {
            int i = this.mInFlightSubAnimations;
            if (i == 2) {
                this.mInFlightSubAnimations = i - 1;
            }
        }
    }

    @ShellMainThread
    public void addFlightSubAnimations() {
        if (this.mInFlightSubAnimations < 2) {
            checkRunMainThread();
            LogUtils.d(this.mTag, " addFlightSubAnimations.");
            this.mInFlightSubAnimations++;
        } else {
            LogUtils.w(this.mTag, " addFlightSubAnimations error over max count, cur val=" + this.mInFlightSubAnimations);
        }
    }

    public boolean checkFinishTransitionOrOrScheduleTimeOut(WindowContainerTransaction windowContainerTransaction) {
        if (!isFlexibleRotationAnimRequestFinish(windowContainerTransaction)) {
            this.mHasHostTransitionRequestFinish = true;
            scheduleTimeOutRunnable();
            return false;
        }
        if (this.mFlexibleRotationAnimHasRequestFinish) {
            LogUtils.w(this.mTag, "has request finish once!");
            return true;
        }
        this.mFlexibleRotationAnimHasRequestFinish = true;
        return false;
    }

    public void checkRunMainThread() {
        Looper looper = this.mMainExecutor.getLooper();
        if (looper == null || looper.isCurrentThread()) {
            return;
        }
        LogUtils.w(this.mTag, " checkRunMainThread not call on main thread, callers=" + Debug.getCallers(10));
    }

    public void cleanup() {
        if (this.mCleanup) {
            return;
        }
        LogUtils.d(this.mTag, "cleanup start=" + Debug.getCallers(5));
        unBindFromHostTransition(this.mWrapFinishCallback, 2);
        unActiveAndReleaseAnimList();
        this.mWrapFinishCallback = null;
        this.mFlexibleRotationAnimHasRequestFinish = false;
        this.mCleanup = true;
    }

    @ShellMainThread
    public void handleBinderDied(IBinder iBinder) {
        if (iBinder != this.mTransition) {
            return;
        }
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController;
        if (oplusFlexibleTaskRotationController != null) {
            boolean zHandleBindDiedWithRelatedMixedTransition = oplusFlexibleTaskRotationController.handleBindDiedWithRelatedMixedTransition(this);
            LogUtils.d(this.mTag, "handleBinderDied animsBinded=" + zHandleBindDiedWithRelatedMixedTransition);
        }
        if (this.mInFlightSubAnimations > 0) {
            cleanup();
        }
    }

    @ShellMainThread
    public Transitions.TransitionFinishCallback handleMergeRecentsForFlexible(IBinder iBinder, TransitionInfo transitionInfo, IBinder iBinder2, int i, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, SurfaceControl.Transaction transaction3, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return null;
    }

    @ShellMainThread
    public void handleRecentCancel(IBinder iBinder, boolean z, boolean z2, String str) {
    }

    @ShellMainThread
    public void handleTransitionFinish(boolean z, boolean z2, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction) {
    }

    public final boolean isFlexibleRotationAnimRequestFinish(WindowContainerTransaction windowContainerTransaction) {
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController;
        if (windowContainerTransaction == null || (oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController) == null) {
            return false;
        }
        return oplusFlexibleTaskRotationController.isFlexibleRotationAnimRequestFinish(windowContainerTransaction);
    }

    public boolean isTransitionHandlerFinishNow(Runnable runnable) {
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    public final void joinFinishArgs(WindowContainerTransaction windowContainerTransaction) {
        if (windowContainerTransaction == null || isFlexibleRotationAnimRequestFinish(windowContainerTransaction)) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction2 = this.mFinishWCT;
        if (windowContainerTransaction2 == null) {
            this.mFinishWCT = windowContainerTransaction;
        } else {
            windowContainerTransaction2.merge(windowContainerTransaction, true);
        }
    }

    @ShellMainThread
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
    }

    @ShellMainThread
    public void notifyRecentsTransitionScene(int i, IBinder iBinder, SurfaceControl.Transaction transaction) {
    }

    @ShellMainThread
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
    }

    @ShellMainThread
    public Transitions.TransitionFinishCallback reorganizeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return null;
    }

    @ShellMainThread
    public void scheduleTimeOutRunnable() {
        if (this.mHostTimeOutRunnable != null) {
            unScheduleTimeOutRunnable();
        } else {
            this.mHostTimeOutRunnable = new Runnable() { // from class: com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition.1
                @Override // java.lang.Runnable
                public void run() {
                    LogUtils.i(OplusFlexibleRotationBaseMixedTransition.this.mTag, "timeout for=" + getClass());
                    OplusFlexibleRotationBaseMixedTransition oplusFlexibleRotationBaseMixedTransition = OplusFlexibleRotationBaseMixedTransition.this;
                    if (oplusFlexibleRotationBaseMixedTransition.mInFlightSubAnimations <= 0) {
                        return;
                    }
                    Transitions.TransitionFinishCallback transitionFinishCallback = oplusFlexibleRotationBaseMixedTransition.mWrapFinishCallback;
                    if (transitionFinishCallback != null) {
                        oplusFlexibleRotationBaseMixedTransition.unBindFromHostTransition(transitionFinishCallback, 1);
                    } else {
                        LogUtils.w(oplusFlexibleRotationBaseMixedTransition.mTag, "timeout for unknow state.");
                    }
                }
            };
        }
        LogUtils.d(this.mTag, "scheduleTimeOutRunnable caller=" + Debug.getCallers(5));
        this.mMainExecutor.executeDelayed(this.mHostTimeOutRunnable, FLEXIBLE_ROTATION_ANIM_TIME_OUT);
    }

    @ShellMainThread
    public final void setTransitionFinishHandlerType(int i) {
        if (this.mFinishWCT == null) {
            this.mFinishWCT = new WindowContainerTransaction();
        }
        OplusTransitionReflectionHelper.methodInvokeOnExt(this.mFinishWCT, FlexibleTaskTransitionUtils.METHOD_SET_FINISH_TRANSITION_HANDLER_TYPE, new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseMixedTransition{mixedType=");
        sb.append(convertTypeToString(this.mMixedType));
        sb.append(", transition=");
        sb.append(this.mTransition);
        sb.append(", subAnims=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mInFlightSubAnimations, '}');
    }

    public void unActiveAndReleaseAnimList() {
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController;
        if (oplusFlexibleTaskRotationController != null) {
            oplusFlexibleTaskRotationController.resetActiveMixedTransitionIfNeed(this.mTransition, false);
        }
        if (this.mSplitFlexibleAnimList.isEmpty()) {
            return;
        }
        Iterator<OplusFlexibleRotationSpringAnimation> it = this.mSplitFlexibleAnimList.iterator();
        while (it.hasNext()) {
            OplusFlexibleRotationSpringAnimation next = it.next();
            if (next != null) {
                next.notifyAnimInValid(this.mTransition, true);
            }
        }
    }

    @ShellMainThread
    public void unBindFromHostTransition(Transitions.TransitionFinishCallback transitionFinishCallback, int i) {
        LogUtils.d(this.mTag, "unBindFromHostTransition unBindReason=" + i + " ,oldFinishCallback=" + transitionFinishCallback + " ,this=" + this);
        ShellExecutor shellExecutor = this.mMainExecutor;
        OplusFlexibleRotationBaseMixedTransition$$ExternalSyntheticLambda0 oplusFlexibleRotationBaseMixedTransition$$ExternalSyntheticLambda0 = new OplusFlexibleRotationBaseMixedTransition$$ExternalSyntheticLambda0();
        oplusFlexibleRotationBaseMixedTransition$$ExternalSyntheticLambda0.f$0 = this;
        oplusFlexibleRotationBaseMixedTransition$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        shellExecutor.execute(oplusFlexibleRotationBaseMixedTransition$$ExternalSyntheticLambda0);
    }

    public boolean unScheduleTimeOutRunnable() {
        Runnable runnable = this.mHostTimeOutRunnable;
        if (runnable == null || !this.mMainExecutor.hasCallback(runnable)) {
            return false;
        }
        this.mMainExecutor.removeCallbacks(this.mHostTimeOutRunnable);
        return true;
    }
}
