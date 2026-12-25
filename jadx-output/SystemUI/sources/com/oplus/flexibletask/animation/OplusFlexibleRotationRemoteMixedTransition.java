package com.oplus.flexibletask.animation;

import android.annotation.NonNull;
import android.os.Debug;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusFlexibleRotationRemoteMixedTransition extends OplusFlexibleRotationBaseMixedTransition {
    private boolean mIsClickHomeKeyToLauncher;

    public OplusFlexibleRotationRemoteMixedTransition(@NonNull ShellExecutor shellExecutor, IBinder iBinder, Transitions.TransitionHandler transitionHandler) {
        super(iBinder, 2, shellExecutor, transitionHandler);
        this.mIsClickHomeKeyToLauncher = false;
        this.mDefaultApplyFlexibleRotationImmediate = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reorganizeAnimation$0(WindowContainerTransaction windowContainerTransaction) {
        if (checkFinishTransitionOrOrScheduleTimeOut(windowContainerTransaction)) {
            return;
        }
        this.mInFlightSubAnimations--;
        LogUtils.d(this.mTag, "remote finish with flexible fixRotation subAnim=" + this.mInFlightSubAnimations + " ,callers=" + Debug.getCallers(10));
        if (this.mInFlightSubAnimations < 0) {
            return;
        }
        joinFinishArgs(windowContainerTransaction);
        if (this.mInFlightSubAnimations == 0) {
            unScheduleTimeOutRunnable();
            if (this.mOriginalHostFinishCallback != null) {
                WindowContainerTransaction windowContainerTransactionOnTransitionBeforeFinishCallback = this.mFlexibleTaskRotationController.onTransitionBeforeFinishCallback(this.mTransition, this.mFinishWCT, this.mIsClickHomeKeyToLauncher, this.mFinishT);
                if (windowContainerTransactionOnTransitionBeforeFinishCallback != null && windowContainerTransactionOnTransitionBeforeFinishCallback != this.mFinishWCT) {
                    this.mFinishWCT = windowContainerTransactionOnTransitionBeforeFinishCallback;
                }
                setTransitionFinishHandlerType(2);
                this.mOriginalHostFinishCallback.onTransitionFinished(this.mFinishWCT);
            } else {
                LogUtils.e(this.mTag, "some error occur original finishCallback is null.");
            }
            this.mFlexibleTaskRotationController.onActiveTransitionEnd(this.mTransition);
        }
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    public void cleanup() {
        super.cleanup();
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    @ShellMainThread
    public Transitions.TransitionFinishCallback reorganizeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl.Transaction transaction3;
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() || this.mFlexibleTaskRotationController == null) {
            return null;
        }
        if (this.mOriginalInfo == null) {
            this.mOriginalInfo = transitionInfo;
            transaction3 = transaction2;
            this.mFinishT = transaction3;
        } else {
            transaction3 = transaction2;
        }
        if (this.mOriginalHostFinishCallback == null) {
            this.mOriginalHostFinishCallback = transitionFinishCallback;
        }
        Integer num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, ShellContinuousTransitionController.GET_END_FIXED_ROTATION_FOR_INFO, null, new Object[0]);
        int iIntValue = num.intValue();
        String str = this.mTag;
        if (iIntValue == -1) {
            LogUtils.d(str, "not fixRotation remote scene.");
            return null;
        }
        LogUtils.d(str, "reorganizeAnimation isFixedRotationTransition=" + num);
        OplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0 oplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0 = new OplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0();
        oplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (!this.mFlexibleTaskRotationController.buildFlexibleTaskRotationAnimation(this.mTransition, transitionInfo, transaction, oplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0, this, this.mSplitFlexibleAnimList, transaction3)) {
            cleanup();
            return null;
        }
        unScheduleTimeOutRunnable();
        this.mWrapFinishCallback = oplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0;
        this.mInFlightSubAnimations++;
        this.mFlexibleTaskRotationController.startAnimationOrReverseIfNeed(this.mTransition, num.intValue(), transaction, this.mDefaultApplyFlexibleRotationImmediate, transaction2, null);
        this.mIsClickHomeKeyToLauncher = ((Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, ShellContinuousTransitionController.GET_IS_CLICK_HOME_KEY, null, new Object[0])).booleanValue();
        LogUtils.d(this.mTag, "reorganizeAnimation build success flexible fixRotation clickHomeKey=" + this.mIsClickHomeKeyToLauncher);
        return oplusFlexibleRotationRemoteMixedTransition$$ExternalSyntheticLambda0;
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    public void unBindFromHostTransition(Transitions.TransitionFinishCallback transitionFinishCallback, int i) {
        if (i == 0) {
            this.mIsClickHomeKeyToLauncher = false;
        }
        super.unBindFromHostTransition(transitionFinishCallback, i);
    }
}
