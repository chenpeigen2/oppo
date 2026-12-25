package com.oplus.flexibletask.animation;

import android.annotation.NonNull;
import android.os.Debug;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.transition.ShellContinuousTransitionUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusFlexibleRotationRecentsMixedTransition extends OplusFlexibleRotationBaseMixedTransition {
    private static final int STATE_NEW_TASK = 1;
    private boolean mForceEndMixedTransition;
    private boolean mForceSkipToEndFlexibleRotationAnim;
    private boolean mHasFlexibleFixRotationInRecents;
    private boolean mHasRequestStartRotationAnim;
    private final RecentsTransitionHandler mRecentsTransitionHandler;
    private int mReverseToOpenRotation;
    private final SurfaceControl.Transaction mRotationStartT;
    private int mToLauncherRotation;
    private boolean mWillFinishToHome;
    private boolean mWillRecentToLastFinish;

    public OplusFlexibleRotationRecentsMixedTransition(@NonNull ShellExecutor shellExecutor, IBinder iBinder, @NonNull Transitions.TransitionHandler transitionHandler, int i) {
        super(iBinder, 1, shellExecutor, transitionHandler);
        this.mRotationStartT = new SurfaceControl.Transaction();
        this.mHasFlexibleFixRotationInRecents = false;
        this.mReverseToOpenRotation = -1;
        this.mToLauncherRotation = -1;
        this.mForceSkipToEndFlexibleRotationAnim = true;
        this.mHasRequestStartRotationAnim = false;
        this.mForceEndMixedTransition = false;
        this.mWillFinishToHome = false;
        this.mWillRecentToLastFinish = false;
        this.mCreateMixedTransitionReason = i;
        this.mRecentsTransitionHandler = (RecentsTransitionHandler) transitionHandler;
        this.mDefaultApplyFlexibleRotationImmediate = true;
    }

    private void cancelToOriginalAnimImmediate(String str, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (this.mHasFlexibleFixRotationInRecents) {
            String str2 = this.mTag;
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("cancelToOriginalAnimImmediate reason=", str, " ,inFlightSubAnimations=");
            sbM.append(this.mInFlightSubAnimations);
            LogUtils.i(str2, sbM.toString());
            OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController;
            if (oplusFlexibleTaskRotationController != null) {
                oplusFlexibleTaskRotationController.cancelAndEndAnimationImmediate(str, transaction, transaction2);
            }
        }
    }

    private boolean forceSkipToEndWhilePlaying() {
        return this.mFlexibleTaskRotationController.isPlayingRotationAnim() && this.mForceSkipToEndFlexibleRotationAnim;
    }

    private void handleFinishRecents(boolean z, boolean z2, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction) {
        boolean z3;
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            checkRunMainThread();
            String str = this.mTag;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("handleFinishRecents returnToApp=", ", toHome=", " ,willFinishToHome=", z, z2);
            sbM.append(this.mWillFinishToHome);
            sbM.append(" ,mWillRecentToLastFinish=");
            sbM.append(this.mWillRecentToLastFinish);
            sbM.append(" ,callers=");
            sbM.append(Debug.getCallers(10));
            LogUtils.d(str, sbM.toString());
            if (this.mFlexibleTaskRotationController == null) {
                return;
            }
            boolean z4 = false;
            if (this.mHasRequestStartRotationAnim) {
                z3 = false;
            } else {
                if (z || this.mWillRecentToLastFinish) {
                    cancelToOriginalAnimImmediate(OplusFlexibleTaskRotationController.REASON_HANDLE_RECENT_TO_LAST_TASK, transaction, null);
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.mForceEndMixedTransition = true;
            }
            if (!z3 && this.mWillRecentToLastFinish) {
                cancelToOriginalAnimImmediate(OplusFlexibleTaskRotationController.REASON_HANDLE_RECENT_TO_LAST_TASK, transaction, null);
                this.mForceEndMixedTransition = true;
            }
            OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController;
            IBinder iBinder = this.mTransition;
            if (!z && this.mWillFinishToHome) {
                z4 = true;
            }
            oplusFlexibleTaskRotationController.onTransitionBeforeFinishCallback(iBinder, windowContainerTransaction, z4, transaction);
        }
    }

    private Transitions.TransitionFinishCallback handleMergeInfo(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        OplusFlexibleRotationRecentsMixedTransition oplusFlexibleRotationRecentsMixedTransition;
        Transitions.TransitionFinishCallback transitionFinishCallbackRequestMixedTransitionForRecentMerge = null;
        if (this.mWrapFinishCallback != null) {
            ArrayList<TransitionInfo.Change> arrayList = new ArrayList<>();
            ArrayList<TransitionInfo.Change> arrayList2 = new ArrayList<>();
            this.mFlexibleTaskRotationController.traverseInfoChanges(transitionInfo, arrayList2, arrayList);
            boolean zIsEmpty = arrayList.isEmpty();
            OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController;
            if (zIsEmpty) {
                oplusFlexibleRotationRecentsMixedTransition = this;
                oplusFlexibleTaskRotationController.removeFlexibleFixRotationChangeFromInfo(transitionInfo, arrayList2);
            } else {
                oplusFlexibleRotationRecentsMixedTransition = this;
                transitionFinishCallbackRequestMixedTransitionForRecentMerge = oplusFlexibleTaskRotationController.requestMixedTransitionForRecentMerge(oplusFlexibleRotationRecentsMixedTransition, iBinder, transitionInfo, transaction, transaction2, this.mOriginalHostFinishCallback);
            }
            LogUtils.i(oplusFlexibleRotationRecentsMixedTransition.mTag, "handleMergeRecentsForFlexible remoteOpenRequestedFromLauncher newWrapFinishCallback=" + transitionFinishCallbackRequestMixedTransitionForRecentMerge);
        }
        return transitionFinishCallbackRequestMixedTransitionForRecentMerge;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reorganizeAnimation$0(WindowContainerTransaction windowContainerTransaction) {
        if (checkFinishTransitionOrOrScheduleTimeOut(windowContainerTransaction)) {
            return;
        }
        this.mInFlightSubAnimations--;
        LogUtils.i(this.mTag, "recent finish with flexible fixRotation subAnim=" + this.mInFlightSubAnimations + " ,mNeedEndRotation=" + this.mForceSkipToEndFlexibleRotationAnim + " ,forceEndMixedTransition=" + this.mForceEndMixedTransition + " ,wct=" + windowContainerTransaction + " ,hasHostTransitionRequestFinish=" + this.mHasHostTransitionRequestFinish + " ,callers=" + Debug.getCallers(10));
        if (this.mInFlightSubAnimations < 0) {
            return;
        }
        joinFinishArgs(windowContainerTransaction);
        if (this.mHasHostTransitionRequestFinish && this.mInFlightSubAnimations >= 1) {
            if (forceSkipToEndWhilePlaying()) {
                this.mFlexibleTaskRotationController.skipToEndFirstStageAnim(this.mTransition);
                LogUtils.d(this.mTag, "isPlayingRotationAnim need skipToEnd and immediately call transitionFinish.");
                this.mInFlightSubAnimations = 0;
            } else if (this.mForceEndMixedTransition) {
                this.mInFlightSubAnimations = 0;
            }
        }
        if (this.mInFlightSubAnimations == 0) {
            if (forceSkipToEndWhilePlaying()) {
                this.mFlexibleTaskRotationController.skipToEndFirstStageAnim(this.mTransition);
                LogUtils.d(this.mTag, "isPlayingRotationAnim need skipToEnd and immediately call transitionFinish");
            }
            unScheduleTimeOutRunnable();
            this.mMergeFinishTransactionList.clear();
            if (this.mOriginalHostFinishCallback != null) {
                setTransitionFinishHandlerType(1);
                this.mOriginalHostFinishCallback.onTransitionFinished(this.mFinishWCT);
            } else {
                LogUtils.e(this.mTag, "some error occur original finishCallback is null.");
            }
            this.mFlexibleTaskRotationController.onActiveTransitionEnd(this.mTransition);
        }
    }

    private void startFlexibleFixRotationAnim(IBinder iBinder, int i, SurfaceControl.Transaction transaction) {
        OplusFlexibleTaskRotationController oplusFlexibleTaskRotationController = this.mFlexibleTaskRotationController;
        if (oplusFlexibleTaskRotationController != null) {
            this.mForceSkipToEndFlexibleRotationAnim = true;
            if (oplusFlexibleTaskRotationController.startAnimationOrReverseIfNeed(iBinder, i, this.mRotationStartT, this.mDefaultApplyFlexibleRotationImmediate, transaction, this.mMergeFinishTransactionList)) {
                unScheduleTimeOutRunnable();
                this.mHasRequestStartRotationAnim = true;
            }
        }
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    public void cleanup() {
        super.cleanup();
        this.mHasFlexibleFixRotationInRecents = false;
        this.mRotationStartT.close();
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    @ShellMainThread
    public Transitions.TransitionFinishCallback handleMergeRecentsForFlexible(IBinder iBinder, TransitionInfo transitionInfo, IBinder iBinder2, int i, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, SurfaceControl.Transaction transaction3, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            return null;
        }
        if (this.mFlexibleTaskRotationController == null || transitionInfo == null || iBinder == null) {
            LogUtils.e(this.mTag, "handleMergeRecentsForFlexible params error, controller=" + this.mFlexibleTaskRotationController + " ,mergeInfo=" + transitionInfo + " ,recentTransition=" + iBinder);
            return null;
        }
        checkRunMainThread();
        boolean zIsStartFromRecentsSlide = ShellContinuousTransitionUtils.isStartFromRecentsSlide(transitionInfo);
        Transitions transitions = this.mTransitions;
        boolean z = transitions != null && transitions.isRemoteOpenRequestedFrom(iBinder2, "QuickstepLaunch");
        String str = this.mTag;
        StringBuilder sb = new StringBuilder("handleMergeRecentsForFlexible mergedToken=");
        sb.append(iBinder2);
        sb.append(" ,startFromRecentsSlide=");
        sb.append(zIsStartFromRecentsSlide);
        sb.append(" ,state=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, " ,remoteOpenRequestedFromLauncher=", " ,mToLauncherRotation=", sb, z);
        sb.append(this.mToLauncherRotation);
        sb.append(" ,wrapFinishCallback=");
        sb.append(this.mWrapFinishCallback);
        sb.append(" ,hasStarted=");
        sb.append(this.mHasRequestStartRotationAnim);
        sb.append(" ,reason=");
        sb.append(this.mCreateMixedTransitionReason);
        sb.append(" ,mergeInfo=");
        sb.append(transitionInfo);
        LogUtils.d(str, sb.toString());
        Integer num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, ShellContinuousTransitionController.GET_END_FIXED_ROTATION_FOR_INFO, null, new Object[0]);
        boolean z2 = i == 1;
        if (num.intValue() == -1) {
            if (z2 && zIsStartFromRecentsSlide) {
                cancelToOriginalAnimImmediate(OplusFlexibleTaskRotationController.REASON_HANDLE_MERGE_RECENTS_FOR_FLEXIBLE, transaction2, transaction);
            }
            return null;
        }
        if (!this.mHasRequestStartRotationAnim && this.mCreateMixedTransitionReason == 0 && !zIsStartFromRecentsSlide) {
            LogUtils.i(this.mTag, "handleMergeRecentsForFlexible not start anim.");
            return null;
        }
        Transitions.TransitionFinishCallback transitionFinishCallbackHandleMergeInfo = handleMergeInfo(iBinder, transitionInfo, transaction, transaction3);
        if (transitionFinishCallbackHandleMergeInfo == null && z2) {
            this.mReverseToOpenRotation = num.intValue();
        }
        this.mMergeFinishTransactionList.add(transaction2);
        this.mWillFinishToHome = this.mToLauncherRotation == num.intValue();
        startFlexibleFixRotationAnim(iBinder, num.intValue(), transaction3);
        if (z) {
            this.mForceSkipToEndFlexibleRotationAnim = true;
            return transitionFinishCallbackHandleMergeInfo;
        }
        if (z2) {
            this.mForceSkipToEndFlexibleRotationAnim = false;
        }
        return transitionFinishCallbackHandleMergeInfo;
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    public void handleRecentCancel(IBinder iBinder, boolean z, boolean z2, String str) {
        this.mForceEndMixedTransition = true;
        cancelToOriginalAnimImmediate(OplusFlexibleTaskRotationController.REASON_HANDLE_MERGE_RECENTS_FOR_FLEXIBLE, this.mFinishT, null);
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    @ShellMainThread
    public void handleTransitionFinish(boolean z, boolean z2, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        Transitions.ActiveTransition tmpRemote;
        RecentsTransitionHandler.RecentsController recentController = this.mRecentsTransitionHandler.getRecentController(this.mTransition);
        if (recentController != null && (tmpRemote = recentController.getTmpRemote()) != null) {
            LogUtils.i(this.mTag, "handleTransitionFinish current recent transition=" + this.mTransition + " has tmpRemote=" + tmpRemote);
            this.mForceEndMixedTransition = true;
        }
        handleFinishRecents(z, z2, windowContainerTransaction, transaction);
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    public void notifyRecentsTransitionScene(int i, IBinder iBinder, SurfaceControl.Transaction transaction) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2()) {
            String str = this.mTag;
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "notifyRecentsTransitionScene scene=", " ,info=");
            sbM.append(this.mOriginalInfo);
            sbM.append(" ,transition=");
            sbM.append(this.mTransition);
            LogUtils.d(str, sbM.toString());
            this.mWillRecentToLastFinish = false;
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                    this.mWillFinishToHome = true;
                    startFlexibleFixRotationAnim(this.mTransition, this.mToLauncherRotation, transaction);
                    break;
                case 5:
                    this.mWillFinishToHome = false;
                    this.mForceSkipToEndFlexibleRotationAnim = true;
                    this.mWillRecentToLastFinish = true;
                    break;
                case 6:
                    this.mWillFinishToHome = false;
                    startFlexibleFixRotationAnim(this.mTransition, this.mReverseToOpenRotation, transaction);
                    break;
                default:
                    LogUtils.d(this.mTag, "notifyRecentsTransitionScene unKnown scene=" + i);
                    break;
            }
        }
    }

    @Override // com.oplus.flexibletask.animation.OplusFlexibleRotationBaseMixedTransition
    public Transitions.TransitionFinishCallback reorganizeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2() && this.mRecentsTransitionHandler != null && this.mFlexibleTaskRotationController != null) {
            if (this.mOriginalInfo == null) {
                this.mOriginalInfo = transitionInfo;
                this.mFinishT = transaction2;
            }
            if (this.mOriginalHostFinishCallback == null) {
                this.mOriginalHostFinishCallback = transitionFinishCallback;
            }
            Integer num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, ShellContinuousTransitionController.GET_END_FIXED_ROTATION_FOR_INFO, null, new Object[0]);
            if (num.intValue() != -1) {
                this.mHasRequestStartRotationAnim = false;
                OplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0 oplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0 = new OplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0();
                oplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                int recentStartRotation = this.mFlexibleTaskRotationController.getRecentStartRotation();
                int iIntValue = num.intValue();
                if (this.mCreateMixedTransitionReason == 1) {
                    this.mReverseToOpenRotation = iIntValue;
                    this.mToLauncherRotation = recentStartRotation;
                } else {
                    this.mReverseToOpenRotation = recentStartRotation;
                    this.mToLauncherRotation = iIntValue;
                }
                LogUtils.i(this.mTag, "reorganizeAnimation endFixRotation=" + num + " ,fromR=" + this.mReverseToOpenRotation + " ,toR=" + this.mToLauncherRotation + " ,wrapFinishCallback=" + oplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0);
                this.mInFlightSubAnimations = this.mInFlightSubAnimations + 1;
                if (!this.mFlexibleTaskRotationController.buildFlexibleTaskRotationAnimation(this.mTransition, transitionInfo, this.mRotationStartT, oplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0, this, this.mSplitFlexibleAnimList, transaction2)) {
                    this.mHasFlexibleFixRotationInRecents = false;
                    cleanup();
                    return null;
                }
                unScheduleTimeOutRunnable();
                this.mFlexibleRotationAnimHasRequestFinish = false;
                this.mWrapFinishCallback = oplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0;
                this.mHasFlexibleFixRotationInRecents = true;
                LogUtils.i(this.mTag, "reorganizeAnimation build success flexible fixRotation");
                return oplusFlexibleRotationRecentsMixedTransition$$ExternalSyntheticLambda0;
            }
            LogUtils.d(this.mTag, "not fixRotation recent scene.");
        }
        return null;
    }
}
