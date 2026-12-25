package com.android.wm.shell.pip2.tv;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipInterpolators;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;
import com.android.wm.shell.pip2.animation.PipExpandAnimator;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.transition.PipTransitionUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipTransition extends PipTransitionController implements PipTransitionState.PipTransitionStateChangedListener {
    static final String ANIMATING_BOUNDS_CHANGE_DURATION = "animating_bounds_change_duration";
    static final String PIP_DESTINATION_BOUNDS = "pip_dest_bounds";
    static final String PIP_FINISH_TX = "pip_finish_tx";
    static final String PIP_START_TX = "pip_start_tx";
    private static final String PIP_TASK_INFO = "pip_task_info";
    private static final String PIP_TASK_LEASH = "pip_task_leash";
    private static final String TAG = "TvPip2Transition";
    private int mBoundsChangeDuration;
    private IBinder mBoundsChangeTransition;
    private final Context mContext;
    private ValueAnimator mCurrentAnimator;
    private IBinder mEnterTransition;
    private final long mExitFadeOutDuration;
    private IBinder mExitViaExpandTransition;
    private Transitions.TransitionFinishCallback mFinishCallback;
    private boolean mPendingRemoveWithFadeout;
    private final PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private final PipTransitionState mPipTransitionState;
    private IBinder mRemoveTransition;
    private final TvPipMenuController mTvPipMenuController;
    private final TvPipTaskListener mTvPipTaskListener;

    public TvPipTransition(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, @NonNull ShellInit shellInit, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull Transitions transitions, TvPipBoundsState tvPipBoundsState, TvPipMenuController tvPipMenuController, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipTaskListener tvPipTaskListener, PipTransitionState pipTransitionState) {
        super(shellInit, shellTaskOrganizer, transitions, tvPipBoundsState, tvPipMenuController, tvPipBoundsAlgorithm);
        this.mContext = context;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mTvPipMenuController = tvPipMenuController;
        this.mTvPipTaskListener = tvPipTaskListener;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mExitFadeOutDuration = context.getResources().getInteger(R.integer.config_tvPipExitFadeOutDuration);
    }

    private WindowContainerTransaction getEnterPipTransaction(@NonNull TransitionRequestInfo.PipChange pipChange) {
        ActivityManager.RunningTaskInfo taskInfo = pipChange.getTaskInfo();
        this.mPipTransitionState.setPipCandidateTaskInfo(taskInfo);
        TvPipBoundsState tvPipBoundsState = (TvPipBoundsState) this.mPipBoundsState;
        PictureInPictureParams pictureInPictureParams = taskInfo.pictureInPictureParams;
        this.mTvPipTaskListener.setPictureInPictureParams(pictureInPictureParams);
        tvPipBoundsState.setBoundsStateForEntry(taskInfo.topActivity, taskInfo.topActivityInfo, pictureInPictureParams, this.mPipBoundsAlgorithm);
        int i = -this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_menu_border_width);
        tvPipBoundsState.setPipMenuPermanentDecorInsets(Insets.of(i, i, i, i));
        tvPipBoundsState.setPipMenuTemporaryDecorInsets(Insets.of(0, 0, 0, -this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_menu_edu_text_view_height)));
        Rect entryDestinationBoundsIgnoringKeepClearAreas = this.mPipBoundsAlgorithm.getEntryDestinationBoundsIgnoringKeepClearAreas();
        tvPipBoundsState.setBounds(entryDestinationBoundsIgnoringKeepClearAreas);
        Insets insets = Insets.NONE;
        tvPipBoundsState.setPipMenuPermanentDecorInsets(insets);
        tvPipBoundsState.setPipMenuTemporaryDecorInsets(insets);
        WindowContainerToken taskFragmentToken = pipChange.getTaskFragmentToken();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.movePipActivityToPinnedRootTask(taskFragmentToken, entryDestinationBoundsIgnoringKeepClearAreas);
        windowContainerTransaction.deferConfigToTransitionEnd(taskFragmentToken);
        return windowContainerTransaction;
    }

    private boolean isPipTransitionAnimationOngoing() {
        return this.mFinishCallback != null;
    }

    private boolean isRemovePipTransition(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo.Change change;
        if (this.mPipTransitionState.getPipTaskToken() == null || (change = transitionInfo.getChange(this.mPipTransitionState.getPipTaskToken())) == null) {
            return false;
        }
        int mode = change.getMode();
        return transitionInfo.getType() == 1003 || mode == 2 || mode == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startBoundsChangeAnimation$5(SurfaceControl.Transaction transaction, Rect rect) {
        this.mTvPipMenuController.movePipMenu(transaction, rect, -1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startBoundsChangeAnimation$6(Rect rect) {
        this.mPipBoundsState.setBounds(rect);
        lambda$startRemoveAnimation$8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startEnterAnimation$1(Rect rect, ValueAnimator valueAnimator) {
        this.mTvPipMenuController.movePipMenu(null, rect, valueAnimator.getAnimatedFraction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExpandAnimation$3(ValueAnimator valueAnimator) {
        this.mTvPipMenuController.movePipMenu(null, null, 1.0f - valueAnimator.getAnimatedFraction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRemoveAnimation$7(ValueAnimator valueAnimator) {
        this.mTvPipMenuController.movePipMenu(null, null, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void prepareConfigAtEndActivity(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull TransitionInfo.Change change, @NonNull TransitionInfo.Change change2) {
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        PipUtils.calcEndTransform(change2, change, pointF, pointF2);
        transaction.setCrop(change2.getLeash(), null);
        transaction.setScale(change2.getLeash(), pointF.x, pointF.y);
        transaction.setPosition(change2.getLeash(), pointF2.x, pointF2.y);
        transaction2.setCrop(change2.getLeash(), null);
        transaction2.setScale(change2.getLeash(), pointF.x, pointF.y);
        transaction2.setPosition(change2.getLeash(), pointF2.x, pointF2.y);
    }

    private void removePipCandidateTaskIfNeeded() {
        if (this.mPipTransitionState.getState() != 2 || this.mPipTransitionState.getPipCandidateTaskInfo() == null || this.mPipTransitionState.getPipCandidateTaskInfo().getToken() == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.removeTask(this.mPipTransitionState.getPipCandidateTaskInfo().getToken());
        this.mTransitions.startTransition(2, windowContainerTransaction, null);
    }

    private boolean startBoundsChangeAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        int i = 0;
        if (pipChange == null) {
            Log.wtf(TAG, "TvPipTransition did not find a PiP change despite waiting for a scheduled\nbounds change PiP transition.\ncallers=" + Debug.getCallers(4));
            onTransitionAborted();
            return false;
        }
        this.mFinishCallback = transitionFinishCallback;
        SurfaceControl leash = pipChange.getLeash();
        Rect startAbsBounds = pipChange.getStartAbsBounds();
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        PipResizeAnimator pipResizeAnimator = new PipResizeAnimator(this.mContext, this.mPipSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, this.mBoundsChangeDuration, 0.0f);
        TvPipTransition$$ExternalSyntheticLambda4 tvPipTransition$$ExternalSyntheticLambda4 = new TvPipTransition$$ExternalSyntheticLambda4();
        tvPipTransition$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        pipResizeAnimator.setSyncMenuListener(tvPipTransition$$ExternalSyntheticLambda4);
        TvPipTransition$$ExternalSyntheticLambda5 tvPipTransition$$ExternalSyntheticLambda5 = new TvPipTransition$$ExternalSyntheticLambda5(i);
        tvPipTransition$$ExternalSyntheticLambda5.f$0 = this;
        tvPipTransition$$ExternalSyntheticLambda5.f$1 = endAbsBounds;
        VarHandle.storeStoreFence();
        pipResizeAnimator.setAnimationEndCallback(tvPipTransition$$ExternalSyntheticLambda5);
        this.mCurrentAnimator = pipResizeAnimator;
        pipResizeAnimator.start();
        return true;
    }

    private boolean startEnterAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            return false;
        }
        this.mFinishCallback = transitionFinishCallback;
        TransitionInfo.Change deferConfigActivityChange = PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getTaskInfo().getToken());
        if (deferConfigActivityChange == null) {
            return false;
        }
        SurfaceControl leash = pipChange.getLeash();
        this.mTvPipMenuController.attach(leash);
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        PipEnterAnimator pipEnterAnimator = new PipEnterAnimator(this.mContext, this.mPipSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, 0);
        prepareConfigAtEndActivity(transaction, transaction2, pipChange, deferConfigActivityChange);
        TvPipTransition$$ExternalSyntheticLambda5 tvPipTransition$$ExternalSyntheticLambda5 = new TvPipTransition$$ExternalSyntheticLambda5(1);
        tvPipTransition$$ExternalSyntheticLambda5.f$0 = pipEnterAnimator;
        tvPipTransition$$ExternalSyntheticLambda5.f$1 = pipChange;
        VarHandle.storeStoreFence();
        pipEnterAnimator.setAnimationStartCallback(tvPipTransition$$ExternalSyntheticLambda5);
        TvPipTransition$$ExternalSyntheticLambda7 tvPipTransition$$ExternalSyntheticLambda7 = new TvPipTransition$$ExternalSyntheticLambda7();
        tvPipTransition$$ExternalSyntheticLambda7.f$0 = this;
        tvPipTransition$$ExternalSyntheticLambda7.f$1 = endAbsBounds;
        VarHandle.storeStoreFence();
        pipEnterAnimator.addUpdateListener(tvPipTransition$$ExternalSyntheticLambda7);
        TvPipTransition$$ExternalSyntheticLambda1 tvPipTransition$$ExternalSyntheticLambda1 = new TvPipTransition$$ExternalSyntheticLambda1(2);
        tvPipTransition$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipEnterAnimator.setAnimationEndCallback(tvPipTransition$$ExternalSyntheticLambda1);
        this.mCurrentAnimator = pipEnterAnimator;
        pipEnterAnimator.start();
        return true;
    }

    private boolean startExpandAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl surfaceControl;
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, pipTaskToken);
        int i = 0;
        SurfaceControl leash = null;
        if (changeByToken == null) {
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) it.next();
                if (change.getTaskInfo() == null && change.getLastParent() != null && change.getLastParent().equals(pipTaskToken)) {
                    leash = change.getLeash();
                    changeByToken = change;
                    break;
                }
            }
            if (changeByToken == null) {
                return false;
            }
        }
        this.mPipTransitionState.setState(8);
        this.mFinishCallback = transitionFinishCallback;
        TransitionInfo.Root rootFor = TransitionUtil.getRootFor(changeByToken, transitionInfo);
        if (leash != null) {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName(leash + "_pip-leash").setContainerLayer().setParent(rootFor.getLeash()).build();
            transaction.reparent(leash, surfaceControlBuild);
            Point endRelOffset = changeByToken.getEndRelOffset();
            transaction.setPosition(leash, (float) endRelOffset.x, (float) endRelOffset.y);
            transaction.show(surfaceControlBuild);
            surfaceControl = surfaceControlBuild;
        } else {
            SurfaceControl leash2 = changeByToken.getLeash();
            transaction.reparent(leash2, rootFor.getLeash());
            surfaceControl = leash2;
        }
        transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
        Rect startAbsBounds = changeByToken.getStartAbsBounds();
        Rect endAbsBounds = changeByToken.getEndAbsBounds();
        PipExpandAnimator pipExpandAnimator = new PipExpandAnimator(this.mContext, this.mPipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, null, 0, false);
        TvPipTransition$$ExternalSyntheticLambda0 tvPipTransition$$ExternalSyntheticLambda0 = new TvPipTransition$$ExternalSyntheticLambda0(i);
        tvPipTransition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pipExpandAnimator.addUpdateListener(tvPipTransition$$ExternalSyntheticLambda0);
        TvPipTransition$$ExternalSyntheticLambda1 tvPipTransition$$ExternalSyntheticLambda1 = new TvPipTransition$$ExternalSyntheticLambda1(i);
        tvPipTransition$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipExpandAnimator.setAnimationEndCallback(tvPipTransition$$ExternalSyntheticLambda1);
        this.mCurrentAnimator = pipExpandAnimator;
        pipExpandAnimator.start();
        return true;
    }

    private boolean startRemoveAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, this.mPipTransitionState.getPipTaskToken());
        if (changeByToken == null) {
            return false;
        }
        this.mFinishCallback = transitionFinishCallback;
        Rect startAbsBounds = changeByToken.getStartAbsBounds();
        transaction.setWindowCrop(changeByToken.getLeash(), startAbsBounds.width(), startAbsBounds.height());
        transaction2.setAlpha(changeByToken.getLeash(), 0.0f);
        int i = 1;
        if (this.mPendingRemoveWithFadeout) {
            this.mPendingRemoveWithFadeout = false;
            PipAlphaAnimator pipAlphaAnimator = new PipAlphaAnimator(this.mContext, this.mPipSurfaceTransactionHelper, changeByToken.getLeash(), transaction, transaction2, 1);
            pipAlphaAnimator.setInterpolator(TvPipInterpolators.EXIT);
            pipAlphaAnimator.setDuration(this.mExitFadeOutDuration);
            TvPipTransition$$ExternalSyntheticLambda0 tvPipTransition$$ExternalSyntheticLambda0 = new TvPipTransition$$ExternalSyntheticLambda0(i);
            tvPipTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            pipAlphaAnimator.addUpdateListener(tvPipTransition$$ExternalSyntheticLambda0);
            TvPipTransition$$ExternalSyntheticLambda1 tvPipTransition$$ExternalSyntheticLambda1 = new TvPipTransition$$ExternalSyntheticLambda1(i);
            tvPipTransition$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            pipAlphaAnimator.setAnimationEndCallback(tvPipTransition$$ExternalSyntheticLambda1);
            this.mCurrentAnimator = pipAlphaAnimator;
            pipAlphaAnimator.start();
        } else {
            transaction.setAlpha(changeByToken.getLeash(), 0.0f);
            transaction.apply();
            lambda$startRemoveAnimation$8();
        }
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void end() {
        ValueAnimator valueAnimator = this.mCurrentAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mCurrentAnimator = null;
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    /* renamed from: finishTransition, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$startRemoveAnimation$8() {
        int state = this.mPipTransitionState.getState();
        int i = state != 3 ? state != 6 ? state != 8 ? 0 : 9 : 7 : 4;
        if (i == 0 && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
            ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4558421801190305859L, 0L, TAG, String.valueOf(Debug.getCallers(4)));
        }
        this.mPipTransitionState.setState(i);
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback != null) {
            this.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        if (this.mPipTransitionState.getState() == 2) {
            return null;
        }
        if (requestHasPipEnter(transitionRequestInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3427195535649289425L, 0L, TAG);
            }
            this.mEnterTransition = iBinder;
            this.mPipTransitionState.setState(2);
            return getEnterPipTransaction(transitionRequestInfo.getPipChange());
        }
        if (!TransitionUtil.isClosingType(transitionRequestInfo.getType()) || transitionRequestInfo.getTriggerTask() == null || !transitionRequestInfo.getTriggerTask().getToken().equals(this.mPipTransitionState.getPipTaskToken())) {
            return null;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8822698705665604864L, 0L, TAG);
        }
        this.mRemoveTransition = iBinder;
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1929270248165882049L, 0L, TAG);
        }
        ValueAnimator valueAnimator = this.mCurrentAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.mCurrentAnimator.end();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onInit() {
        if (PipFlags.isPip2ExperimentEnabled()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8717838334408144670L, 0L, TAG);
            }
            this.mTransitions.addHandler(this);
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 != 3) {
            if (i2 == 6) {
                Preconditions.checkState(this.mPipTransitionState.getPinnedTaskLeash() != null, "Unexpected state for " + this.mPipTransitionState);
                return;
            }
            if (i2 != 9) {
                return;
            }
            this.mPipTransitionState.setPinnedTaskLeash(null);
            this.mPipTransitionState.setPipTaskInfo(null);
            this.mPipTransitionState.setPipCandidateTaskInfo(null);
            return;
        }
        Preconditions.checkState(bundle != null, "No extra bundle for " + this.mPipTransitionState);
        this.mPipTransitionState.setPinnedTaskLeash((SurfaceControl) bundle.getParcelable(PIP_TASK_LEASH, SurfaceControl.class));
        this.mPipTransitionState.setPipTaskInfo((TaskInfo) bundle.getParcelable(PIP_TASK_INFO, TaskInfo.class));
        if (this.mPipTransitionState.getPipTaskToken() != null && this.mPipTransitionState.getPinnedTaskLeash() != null) {
            z = true;
        }
        Preconditions.checkState(z, "Unexpected state for " + this.mPipTransitionState);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onTransitionAborted() {
        int i;
        int state = this.mPipTransitionState.getState();
        if (state != 2) {
            i = state != 5 ? 0 : 7;
        } else if (this.mPipTransitionState.getPipTaskToken() != null) {
            i = 4;
        } else {
            removePipCandidateTaskIfNeeded();
            i = 9;
        }
        if (i == 0) {
            Log.wtf(TAG, "PipTransitionState resolved to an undefined state in abortTransition().\ncallers=" + Debug.getCallers(4));
        }
        this.mPipTransitionState.setState(i);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (z) {
            if (iBinder == this.mRemoveTransition) {
                this.mRemoveTransition = null;
                this.mPendingRemoveWithFadeout = false;
                this.mPipTransitionState.setState(9);
            } else if (iBinder == this.mBoundsChangeTransition || this.mPipTransitionState.getState() == 2) {
                onTransitionAborted();
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (isPipTransitionAnimationOngoing()) {
            Log.wtf(TAG, "PipTransition tried to startAnimation while another PiP animation was playing.\ncallers=" + Debug.getCallers(4));
            return false;
        }
        if (iBinder == this.mEnterTransition || transitionInfo.getType() == 10) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -837119215779103807L, 0L, TAG);
            }
            this.mEnterTransition = null;
            TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
            if (pipChange != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(PIP_TASK_LEASH, pipChange.getLeash());
                bundle.putParcelable(PIP_TASK_INFO, pipChange.getTaskInfo());
                this.mPipTransitionState.lambda$postState$0(3, bundle);
                return startEnterAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            Log.wtf(TAG, "TvPipTransition did not find a PiP change despite waiting for a scheduled\nenter PiP transition.\ncallers=" + Debug.getCallers(4));
            onTransitionAborted();
            return false;
        }
        if (iBinder == this.mExitViaExpandTransition) {
            this.mExitViaExpandTransition = null;
            return startExpandAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (iBinder != this.mBoundsChangeTransition) {
            if (iBinder != this.mRemoveTransition && !isRemovePipTransition(transitionInfo)) {
                return false;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 680158117729417690L, 0L, TAG);
            }
            this.mRemoveTransition = null;
            this.mPipTransitionState.setState(8);
            return startRemoveAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3031999557699977190L, 0L, TAG);
        }
        this.mBoundsChangeTransition = null;
        TransitionInfo.Change pipChange2 = PipTransitionUtils.getPipChange(transitionInfo);
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(PIP_START_TX, transaction);
        bundle2.putParcelable(PIP_FINISH_TX, transaction2);
        bundle2.putParcelable(PIP_DESTINATION_BOUNDS, pipChange2.getEndAbsBounds());
        bundle2.putInt(ANIMATING_BOUNDS_CHANGE_DURATION, this.mBoundsChangeDuration);
        this.mPipTransitionState.lambda$postState$0(6, bundle2);
        return startBoundsChangeAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public IBinder startExpandTransition(WindowContainerTransaction windowContainerTransaction, boolean z, boolean z2) {
        if (windowContainerTransaction == null) {
            return null;
        }
        this.mPipTransitionState.setState(8);
        IBinder iBinderStartTransition = this.mTransitions.startTransition(1001, windowContainerTransaction, z2 ? this : null);
        this.mExitViaExpandTransition = iBinderStartTransition;
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startPipBoundsChangeTransition(WindowContainerTransaction windowContainerTransaction, int i) {
        if (windowContainerTransaction == null) {
            return;
        }
        this.mBoundsChangeTransition = this.mTransitions.startTransition(Transitions.TRANSIT_PIP_BOUNDS_CHANGE, windowContainerTransaction, this);
        this.mBoundsChangeDuration = i;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startRemoveTransition(WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (windowContainerTransaction == null) {
            return;
        }
        this.mPendingRemoveWithFadeout = z;
        this.mRemoveTransition = this.mTransitions.startTransition(1003, windowContainerTransaction, this);
    }
}
