package com.android.wm.shell.pip2.phone;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.transition.ContentPipHandler;
import com.android.wm.shell.pip2.phone.transition.PipDisplayChangeObserver;
import com.android.wm.shell.pip2.phone.transition.PipExpandHandler;
import com.android.wm.shell.pip2.phone.transition.PipRemoveHandler;
import com.android.wm.shell.pip2.phone.transition.PipTransitionUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import com.oplus.pip2.OplusPipShellExt$$ExternalSyntheticLambda0;
import com.oplus.transition.WCTExtInfoReflectionHelper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipTransition extends PipTransitionController implements PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    static final String ANIMATING_BOUNDS_CHANGE_DURATION = "animating_bounds_change_duration";
    static final int BOUNDS_CHANGE_JUMPCUT_DURATION = 0;
    private static final long BOUNDS_CHANGE_SCHEDULE_TIMEOUT_MS = 2000;
    static final String PIP_DESTINATION_BOUNDS = "pip_dest_bounds";
    static final String PIP_FINISH_TX = "pip_finish_tx";
    static final String PIP_START_TX = "pip_start_tx";
    private static final String PIP_TASK_INFO = "pip_task_info";
    private static final String PIP_TASK_LEASH = "pip_task_leash";
    private static final String TAG = "PipTransition";
    private int mBoundsChangeDuration;
    private final Runnable mBoundsChangeScheduleTimeout;
    private IBinder mBoundsChangeTransition;
    private final ContentPipHandler mContentPipHandler;
    private Context mContext;
    private final DisplayController mDisplayController;
    private int mEnterAnimationType;
    private IBinder mEnterTransition;
    private IBinder mExitViaExpandTransition;
    private final PipExpandHandler mExpandHandler;
    private Transitions.TransitionFinishCallback mFinishCallback;
    private final PipDesktopState mPipDesktopState;
    private final PipDisplayChangeObserver mPipDisplayChangeObserver;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipDisplayTransferHandler mPipDisplayTransferHandler;
    private boolean mPipEnterAnimatorEnding;
    private final PipInteractionHandler mPipInteractionHandler;
    private final PipScheduler mPipScheduler;
    private final PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private final PipTaskListener mPipTaskListener;
    private final PipTransitionState mPipTransitionState;
    private final PipRemoveHandler mRemoveHandler;
    private final Optional<SplitScreenController> mSplitScreenControllerOptional;
    private ValueAnimator mTransitionAnimator;

    public PipTransition(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, @NonNull ShellInit shellInit, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull Transitions transitions, PipBoundsState pipBoundsState, PipMenuController pipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, PipTaskListener pipTaskListener, PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState, PipUiStateChangeController pipUiStateChangeController, DisplayController displayController, Optional<SplitScreenController> optional, PipDesktopState pipDesktopState, DesktopTasksTransitionHandler desktopTasksTransitionHandler, PipInteractionHandler pipInteractionHandler, PipDisplayTransferHandler pipDisplayTransferHandler) {
        super(shellInit, shellTaskOrganizer, transitions, pipBoundsState, pipMenuController, pipBoundsAlgorithm);
        this.mBoundsChangeDuration = 0;
        this.mEnterAnimationType = 0;
        this.mPipEnterAnimatorEnding = false;
        this.mContext = context;
        this.mPipTaskListener = pipTaskListener;
        this.mPipScheduler = pipScheduler;
        pipScheduler.setPipTransitionController(this);
        this.mPipTransitionState = pipTransitionState;
        PipTransition$$ExternalSyntheticLambda0 pipTransition$$ExternalSyntheticLambda0 = new PipTransition$$ExternalSyntheticLambda0(0);
        pipTransition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBoundsChangeScheduleTimeout = pipTransition$$ExternalSyntheticLambda0;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mDisplayController = displayController;
        this.mSplitScreenControllerOptional = optional;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipDesktopState = pipDesktopState;
        this.mPipInteractionHandler = pipInteractionHandler;
        this.mPipDisplayTransferHandler = pipDisplayTransferHandler;
        this.mExpandHandler = new PipExpandHandler(this.mContext, pipSurfaceTransactionHelper, pipBoundsState, pipBoundsAlgorithm, pipTransitionState, pipDisplayLayoutState, pipDesktopState, pipInteractionHandler, pipScheduler, optional, displayController);
        this.mRemoveHandler = new PipRemoveHandler(this.mContext, pipSurfaceTransactionHelper, pipBoundsState, pipTransitionState, pipInteractionHandler);
        this.mContentPipHandler = new ContentPipHandler(this.mContext, pipSurfaceTransactionHelper, pipTransitionState);
        this.mPipDisplayChangeObserver = new PipDisplayChangeObserver(pipTransitionState, pipBoundsState);
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        Transitions transitions2 = this.mTransitions;
        PipBoundsState pipBoundsState2 = this.mPipBoundsState;
        PipBoundsAlgorithm pipBoundsAlgorithm2 = this.mPipBoundsAlgorithm;
        PipTransition$$ExternalSyntheticLambda1 pipTransition$$ExternalSyntheticLambda1 = new PipTransition$$ExternalSyntheticLambda1();
        pipTransition$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        oplusPipShellExt.mTransitions = transitions2;
        oplusPipShellExt.mPipBoundsState = pipBoundsState2;
        oplusPipShellExt.mPipBoundsAlgorithm = pipBoundsAlgorithm2;
        oplusPipShellExt.mPipTransitionState = pipTransitionState;
        oplusPipShellExt.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        oplusPipShellExt.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        oplusPipShellExt.mPipScheduler = pipScheduler;
        oplusPipShellExt.mPipAnimationOngoing = pipTransition$$ExternalSyntheticLambda1;
        oplusPipShellExt.mTransitions.registerObserver(oplusPipShellExt);
    }

    private void cleanUpPrevPipIfPresent(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        TransitionInfo.Change change;
        TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
        if (pipTaskInfo == null) {
            return;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                change = null;
                break;
            }
            change = (TransitionInfo.Change) it.next();
            if (change.getTaskInfo() != null && change.getTaskInfo().getTaskId() == pipTaskInfo.getTaskId() && TransitionUtil.isClosingMode(change.getMode())) {
                break;
            }
        }
        if (change == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4975475248582636552L, 1L, Long.valueOf(pipTaskInfo.getTaskId()));
        }
        this.mPipTransitionState.setState(8);
        this.mPipTransitionState.setState(9);
        transaction.setAlpha(change.getLeash(), 0.0f);
        transaction2.setAlpha(change.getLeash(), 0.0f);
    }

    private void cleanUpState(Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mFinishCallback = transitionFinishCallback;
        this.mPipBoundsState.setLastPipComponentName(null);
        this.mPipTransitionState.setState(8);
        lambda$startRemoveAnimation$8();
        PipBoundsAlgorithm.resetMobileScreenSharePip();
        this.mPipBoundsAlgorithm.resetMobileScreenShareRect();
    }

    @NonNull
    private Rect getAdjustedSourceRectHint(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, TransitionInfo.Change change2) {
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        PictureInPictureParams pictureInPictureParams = change.getTaskInfo().pictureInPictureParams;
        Rect validSourceHintRect = PipBoundsAlgorithm.getValidSourceHintRect(pictureInPictureParams, startAbsBounds, endAbsBounds);
        Rect rect = new Rect();
        if (validSourceHintRect == null || change2 == null) {
            rect.set(PipUtils.getPseudoSourceRectHint(startAbsBounds, this.mPipBoundsAlgorithm.getAspectRatioOrDefault(pictureInPictureParams)));
            return rect;
        }
        rect.set(validSourceHintRect);
        TransitionInfo.Change changeByToken = change2.getLastParent() != null ? PipTransitionUtils.getChangeByToken(transitionInfo, change2.getLastParent()) : null;
        Rect rect2 = changeByToken != null ? changeByToken.getTaskInfo().displayCutoutInsets : change.getTaskInfo().displayCutoutInsets;
        if (rect2 != null && PipTransitionUtils.getFixedRotationDelta(transitionInfo, change, this.mPipDisplayLayoutState) == 1) {
            OplusPipShellExt.getInstance().getClass();
            if (startAbsBounds != null) {
                if (validSourceHintRect.left > startAbsBounds.left || validSourceHintRect.width() < startAbsBounds.width()) {
                    rect.offset(rect2.left, rect2.top);
                } else {
                    int i = rect2.top;
                    if (i != 0) {
                        rect.offset(0, i);
                        LogUtil.logD("OplusPipShellExt", "adjustSrcHint cutout skipLeft hint=" + validSourceHintRect + " start=" + startAbsBounds + " cutout=" + rect2 + " out=" + rect);
                    }
                }
            }
        }
        if (this.mPipDesktopState.isDesktopWindowingPipEnabled()) {
            rect.offset(-change2.getStartAbsBounds().left, -change2.getStartAbsBounds().top);
        }
        return rect;
    }

    private WindowContainerTransaction getEnterPipTransaction(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo.PipChange pipChange) {
        DisplayLayout displayLayout;
        ActivityManager.RunningTaskInfo taskInfo = pipChange.getTaskInfo();
        this.mPipTransitionState.setPipCandidateTaskInfo(taskInfo);
        PictureInPictureParams pictureInPictureParams = taskInfo.pictureInPictureParams;
        this.mPipTaskListener.setPictureInPictureParams(pictureInPictureParams);
        this.mPipBoundsState.setBoundsStateForEntry(taskInfo.topActivity, taskInfo.topActivityInfo, pictureInPictureParams, this.mPipBoundsAlgorithm);
        if (this.mPipDesktopState.isDesktopWindowingPipEnabled() && taskInfo.displayId != this.mPipDisplayLayoutState.getDisplayId() && (displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId)) != null) {
            this.mPipDisplayLayoutState.setDisplayId(taskInfo.displayId);
            this.mPipDisplayLayoutState.setDisplayLayout(displayLayout);
        }
        if (!this.mPipTransitionState.isInSwipePipToHomeTransition()) {
            PipBoundsState pipBoundsState = this.mPipBoundsState;
            pipBoundsState.updateMinMaxSize(pipBoundsState.getAspectRatio());
        }
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        ComponentName componentName = taskInfo.topActivity;
        int displayId = this.mPipDisplayLayoutState.getDisplayId();
        Rect swipePipToHomeDestinationBounds = this.mPipTransitionState.getSwipePipToHomeDestinationBounds();
        float aspectRatio = oplusPipShellExt.mPipBoundsState.getAspectRatio();
        boolean z = !swipePipToHomeDestinationBounds.isEmpty() && oplusPipShellExt.mPipBoundsAlgorithm.checkBoundsAspectRatio(swipePipToHomeDestinationBounds, aspectRatio);
        if (!swipePipToHomeDestinationBounds.isEmpty() && !z) {
            LogUtil.logD("OplusPipShellExt", "Ignore stale swipe bounds=" + swipePipToHomeDestinationBounds + ", targetAspectRatio=" + aspectRatio);
        }
        Rect rect = null;
        if (!oplusPipShellExt.mCachedUserPipBounds.isEmpty() && componentName != null && Objects.equals(oplusPipShellExt.mCachedUserPipComponent, componentName)) {
            PipController pipController = oplusPipShellExt.mPipController;
            if (pipController == null || !pipController.isFixedRotationInTransit(displayId)) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(displayId, "getCachedUserPipBoundsForEnter skip, no fixed rotation in transit displayId=", " cached=");
                sbM.append(oplusPipShellExt.mCachedUserPipBounds);
                LogUtil.logD("OplusPipShellExt", sbM.toString());
            } else {
                boolean zCheckBoundsAspectRatio = oplusPipShellExt.mPipBoundsAlgorithm.checkBoundsAspectRatio(oplusPipShellExt.mCachedUserPipBounds, aspectRatio);
                Rect rect2 = oplusPipShellExt.mCachedUserPipBounds;
                if (zCheckBoundsAspectRatio) {
                    LogUtil.logD("OplusPipShellExt", "getCachedUserPipBoundsForEnter cached=" + rect2 + " displayId=" + displayId);
                    rect = new Rect(oplusPipShellExt.mCachedUserPipBounds);
                } else {
                    LogUtil.logD("OplusPipShellExt", "Skip cached enter bounds=" + rect2 + " targetAspectRatio=" + aspectRatio);
                }
            }
        }
        Rect rect3 = rect != null ? rect : z ? new Rect(swipePipToHomeDestinationBounds) : oplusPipShellExt.mPipBoundsAlgorithm.getEntryDestinationBounds();
        LogUtil.logD("OplusPipShellExt", "resolveEnterPipDestinationBounds entryBounds=" + rect3 + " canUseCachedSwipeBounds=" + z + " cachedSwipeBounds=" + swipePipToHomeDestinationBounds + " cachedUserBounds=" + rect);
        this.mPipBoundsState.setBounds(rect3);
        WindowContainerToken taskFragmentToken = pipChange.getTaskFragmentToken();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.movePipActivityToPinnedRootTask(taskFragmentToken, rect3);
        windowContainerTransaction.deferConfigToTransitionEnd(taskFragmentToken);
        LogUtil.logD(TAG, "getEnterPipTransaction pipChange=" + pipChange + " entryBounds=" + rect3);
        return windowContainerTransaction;
    }

    private boolean handleSwipePipToHomeTransition(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            return false;
        }
        TransitionInfo.Change deferConfigActivityChange = PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getTaskInfo().getToken());
        if (deferConfigActivityChange == null) {
            Log.wtf(TAG, "PipTransition.handleSwipePipToHomeTransition() didn't detect\na config-at-end PiP activity, so activity leash manipulations are skipped.\ntransitionInfo=" + transitionInfo + ", callers=" + Debug.getCallers(4));
        }
        this.mFinishCallback = transitionFinishCallback;
        SurfaceControl leash = PipTransitionUtils.getLeash(pipChange);
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        SurfaceControl swipePipToHomeOverlay = this.mPipTransitionState.getSwipePipToHomeOverlay();
        if (swipePipToHomeOverlay != null) {
            int overlaySize = PipAppIconOverlay.getOverlaySize(this.mPipTransitionState.getSwipePipToHomeAppBounds(), endAbsBounds);
            transaction.reparent(swipePipToHomeOverlay, leash).setLayer(swipePipToHomeOverlay, Integer.MAX_VALUE).setScale(swipePipToHomeOverlay, 1.0f, 1.0f).setPosition(swipePipToHomeOverlay, (endAbsBounds.width() - overlaySize) / 2.0f, (endAbsBounds.height() - overlaySize) / 2.0f);
        }
        int fixedRotationDelta = PipTransitionUtils.getFixedRotationDelta(transitionInfo, pipChange, this.mPipDisplayLayoutState);
        if (fixedRotationDelta != 0) {
            updatePipChangesForFixedRotation(transitionInfo, pipChange, deferConfigActivityChange);
        }
        PipTransitionUtils.getPipParams(pipChange).copyOnlySet(new PictureInPictureParams.Builder().setSourceRectHint(getAdjustedSourceRectHint(transitionInfo, pipChange, deferConfigActivityChange)).build());
        if (deferConfigActivityChange != null) {
            prepareConfigAtEndActivity(transaction, transaction2, pipChange, deferConfigActivityChange);
        }
        transaction.merge(transaction2);
        PipEnterAnimator pipEnterAnimator = new PipEnterAnimator(this.mContext, this.mPipSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, fixedRotationDelta);
        pipEnterAnimator.setEnterStartState(pipChange);
        pipEnterAnimator.onEnterAnimationUpdate(1.0f, transaction);
        transaction.apply();
        int i = 1;
        if (swipePipToHomeOverlay != null) {
            PipScheduler pipScheduler = this.mPipScheduler;
            PipTransition$$ExternalSyntheticLambda2 pipTransition$$ExternalSyntheticLambda2 = new PipTransition$$ExternalSyntheticLambda2(i);
            pipTransition$$ExternalSyntheticLambda2.f$0 = swipePipToHomeOverlay;
            VarHandle.storeStoreFence();
            pipScheduler.startOverlayFadeoutAnimation(swipePipToHomeOverlay, true, pipTransition$$ExternalSyntheticLambda2);
        }
        lambda$startRemoveAnimation$8();
        OplusPipShellExt.getInstance().setRecentToPipTransition(null);
        return true;
    }

    private boolean isAutoEnterInButtonNavigation(@NonNull TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo taskInfo = transitionRequestInfo.getPipChange() != null ? transitionRequestInfo.getPipChange().getTaskInfo() : null;
        return taskInfo != null && taskInfo.pictureInPictureParams != null && transitionRequestInfo.getType() == 1 && taskInfo.pictureInPictureParams.isAutoEnterEnabled();
    }

    private boolean isEnterPictureInPictureModeRequest(@NonNull TransitionRequestInfo transitionRequestInfo) {
        return transitionRequestInfo.getType() == 10;
    }

    private boolean isLegacyEnter(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange != null) {
            if (this.mEnterAnimationType == 1) {
                setEnterAnimationType(0);
                return true;
            }
            OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
            oplusPipShellExt.getClass();
            if (transitionInfo != null && oplusPipShellExt.mPipTransitionState.isRecentAnimating()) {
                oplusPipShellExt.mPipTransitionState.setIsRecentAnimating(false);
                if (!oplusPipShellExt.mPipTransitionState.isInSwipePipToHomeTransition() && !PipTransitionUtils.getPipParams(pipChange).isAutoEnterEnabled() && TransitionUtil.isOpeningMode(pipChange.getMode()) && PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getTaskInfo().getToken()) != null) {
                    return true;
                }
            }
            if ((TransitionUtil.isOpeningMode(pipChange.getMode()) || pipChange.getMode() == 6) && PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getContainer()) == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPipTransitionAnimationOngoing() {
        return this.mFinishCallback != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleSwipePipToHomeTransition$2(SurfaceControl surfaceControl) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.remove(surfaceControl);
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.mPipTransitionState.getState() != 5) {
            return;
        }
        Log.e(TAG, "SCHEDULED_BOUNDS_CHANGE timeout, abort to restore pip touch");
        onTransitionAborted();
        this.mBoundsChangeTransition = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startBoundsTypeEnterAnimation$4(PipEnterAnimator pipEnterAnimator) {
        int i = 0;
        if (pipEnterAnimator.getContentOverlayLeash() != null) {
            PipScheduler pipScheduler = this.mPipScheduler;
            SurfaceControl contentOverlayLeash = pipEnterAnimator.getContentOverlayLeash();
            PipTransition$$ExternalSyntheticLambda2 pipTransition$$ExternalSyntheticLambda2 = new PipTransition$$ExternalSyntheticLambda2(i);
            pipTransition$$ExternalSyntheticLambda2.f$0 = pipEnterAnimator;
            VarHandle.storeStoreFence();
            pipScheduler.startOverlayFadeoutAnimation(contentOverlayLeash, true, pipTransition$$ExternalSyntheticLambda2);
        }
        this.mPipEnterAnimatorEnding = true;
        lambda$startRemoveAnimation$8();
        this.mPipEnterAnimatorEnding = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSubHandlerAnimation$1(WindowContainerTransaction windowContainerTransaction) {
        lambda$startRemoveAnimation$8();
    }

    private void prepareConfigAtEndActivity(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull TransitionInfo.Change change, @NonNull TransitionInfo.Change change2) {
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        PipUtils.calcEndTransform(change2, change, pointF, pointF2);
        if (change2.getLeash() != null) {
            transaction.setCrop(change2.getLeash(), null);
            transaction.setScale(change2.getLeash(), pointF.x, pointF.y);
            transaction.setPosition(change2.getLeash(), pointF2.x, pointF2.y);
            transaction2.setCrop(change2.getLeash(), null);
            transaction2.setScale(change2.getLeash(), pointF.x, pointF.y);
            transaction2.setPosition(change2.getLeash(), pointF2.x, pointF2.y);
        }
    }

    private void prepareOtherTargetTransforms(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (TransitionUtil.isOpeningType(transitionInfo.getType())) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (change.getLeash() != null && TransitionUtil.isOpeningMode(change.getMode())) {
                    transaction.setAlpha(change.getLeash(), 1.0f);
                }
            }
        }
    }

    private void removePipCandidateTaskIfNeeded() {
        if (this.mPipTransitionState.getState() != 2 || this.mPipTransitionState.getPipCandidateTaskInfo() == null || this.mPipTransitionState.getPipCandidateTaskInfo().getToken() == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.removeTask(this.mPipTransitionState.getPipCandidateTaskInfo().getToken());
        this.mTransitions.startTransition(2, windowContainerTransaction, null);
    }

    private boolean shouldCleanUp(TransitionInfo transitionInfo) {
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, this.mPipTransitionState.getPipTaskToken());
        return (changeByToken == null || changeByToken.getTaskInfo() == null || changeByToken.getTaskInfo().getWindowingMode() == 2) ? false : true;
    }

    private boolean startAlphaTypeEnterAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        SurfaceControl.Transaction transaction3;
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            return false;
        }
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        int i = 1;
        if (oplusPipShellExt.mTransitions.isRemoteOpenRequestedFrom(iBinder, "SysUILaunch")) {
            SurfaceControl.Transaction transaction4 = oplusPipShellExt.mSurfaceControlTransactionFactory.getTransaction();
            SurfaceControl pinnedTaskLeash = oplusPipShellExt.mPipTransitionState.getPinnedTaskLeash();
            if (pinnedTaskLeash != null && pinnedTaskLeash.isValid()) {
                oplusPipShellExt.mPipSurfaceTransactionHelper.round(transaction2, pinnedTaskLeash, true);
                oplusPipShellExt.mPipSurfaceTransactionHelper.shadow(transaction2, pinnedTaskLeash, true);
            }
            transaction3 = transaction4;
            transitionFinishCallback2 = transitionFinishCallback;
        } else {
            transitionFinishCallback2 = transitionFinishCallback;
            transaction3 = transaction2;
        }
        this.mFinishCallback = transitionFinishCallback2;
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        if (pipChange.getEndRotation() != -1 && pipChange.getStartRotation() != pipChange.getEndRotation()) {
            endAbsBounds.set(this.mPipBoundsState.getBounds());
        }
        SurfaceControl pinnedTaskLeash2 = this.mPipTransitionState.getPinnedTaskLeash();
        Preconditions.checkNotNull(pinnedTaskLeash2, "Leash is null for alpha transition.");
        int fixedRotationDelta = PipTransitionUtils.getFixedRotationDelta(transitionInfo, pipChange, this.mPipDisplayLayoutState);
        if (fixedRotationDelta != 0) {
            updatePipChangesForFixedRotation(transitionInfo, pipChange, new TransitionInfo.Change((WindowContainerToken) null, new SurfaceControl()));
        }
        transaction.setWindowCrop(pinnedTaskLeash2, endAbsBounds.width(), endAbsBounds.height());
        if (fixedRotationDelta != 0) {
            int i2 = fixedRotationDelta != 3 ? fixedRotationDelta : -1;
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            matrix.setTranslate(endAbsBounds.left, endAbsBounds.top);
            matrix.postRotate((-i2) * 90.0f);
            transaction.setMatrix(pinnedTaskLeash2, matrix, fArr);
            transaction2.setMatrix(pinnedTaskLeash2, matrix, fArr);
        } else {
            transaction.setPosition(pinnedTaskLeash2, endAbsBounds.left, endAbsBounds.top);
            transaction2.setPosition(pinnedTaskLeash2, endAbsBounds.left, endAbsBounds.top);
        }
        PipAlphaAnimator pipAlphaAnimator = new PipAlphaAnimator(this.mContext, this.mPipSurfaceTransactionHelper, pinnedTaskLeash2, transaction, transaction3, 0);
        PipTransition$$ExternalSyntheticLambda0 pipTransition$$ExternalSyntheticLambda0 = new PipTransition$$ExternalSyntheticLambda0(i);
        pipTransition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pipAlphaAnimator.setAnimationEndCallback(pipTransition$$ExternalSyntheticLambda0);
        cacheAndStartTransitionAnimator(pipAlphaAnimator);
        return true;
    }

    private boolean startBoundsChangeAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            Log.wtf(TAG, "PipTransition did not find a PiP change despite waiting for a scheduled\nbounds change PiP transition.\ncallers=" + Debug.getCallers(4));
            onTransitionAborted();
            return false;
        }
        OplusPipShellExt.getInstance().getClass();
        if (transitionInfo != null && pipChange.getStartRotation() != pipChange.getEndRotation() && TransitionUtil.hasDisplayChange(transitionInfo)) {
            LogUtil.logD("OplusPipShellExt", "not consumer display rotation change transition");
            onTransitionAborted();
            return false;
        }
        this.mFinishCallback = transitionFinishCallback;
        TransitionInfo.Change deferConfigActivityChange = PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getTaskInfo().getToken());
        if (deferConfigActivityChange != null) {
            pipChange.getTaskInfo().pictureInPictureParams = null;
            prepareConfigAtEndActivity(transaction, transaction2, pipChange, deferConfigActivityChange);
        }
        transaction.setWindowCrop(pipChange.getLeash(), pipChange.getEndAbsBounds().width(), pipChange.getEndAbsBounds().height());
        Bundle bundle = new Bundle();
        bundle.putParcelable(PIP_START_TX, transaction);
        bundle.putParcelable(PIP_FINISH_TX, transaction2);
        bundle.putParcelable(PIP_DESTINATION_BOUNDS, pipChange.getEndAbsBounds());
        int i = this.mBoundsChangeDuration;
        if (i > 0) {
            bundle.putInt(ANIMATING_BOUNDS_CHANGE_DURATION, i);
            this.mBoundsChangeDuration = 0;
        }
        this.mPipTransitionState.lambda$postState$0(6, bundle);
        return true;
    }

    private boolean startBoundsTypeEnterAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change deferConfigActivityChange;
        Rect rect;
        PictureInPictureParams pictureInPictureParams;
        Rect bounds;
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        int i = 0;
        if (pipChange == null || (deferConfigActivityChange = PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getTaskInfo().getToken())) == null) {
            return false;
        }
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(deferConfigActivityChange);
        boolean zIsFlexibleEnterPip = FlexibleTaskTransitionUtils.isFlexibleEnterPip(flexibleTaskBundleFromChange);
        if (zIsFlexibleEnterPip) {
            float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange);
            FlexibleUtils.scaleBounds(flexibleTaskScale, pipChange.getStartAbsBounds());
            FlexibleUtils.scaleBounds(flexibleTaskScale, deferConfigActivityChange.getStartAbsBounds());
        }
        TransitionInfo.Change changeByToken = deferConfigActivityChange.getLastParent() != null ? PipTransitionUtils.getChangeByToken(transitionInfo, deferConfigActivityChange.getLastParent()) : null;
        if (changeByToken != null && TransitionUtil.isClosingMode(changeByToken.getMode())) {
            transaction.setAlpha(changeByToken.getLeash(), 0.0f);
        }
        this.mFinishCallback = transitionFinishCallback;
        SurfaceControl leash = PipTransitionUtils.getLeash(pipChange);
        Rect startAbsBounds = pipChange.getStartAbsBounds();
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        if (pipChange.getEndRotation() != -1 && pipChange.getStartRotation() != pipChange.getEndRotation() && (bounds = this.mPipBoundsState.getBounds()) != null && !bounds.isEmpty()) {
            Rect endAbsBounds2 = deferConfigActivityChange.getEndAbsBounds();
            int i2 = endAbsBounds2.left - endAbsBounds.left;
            int i3 = endAbsBounds2.top - endAbsBounds.top;
            LogUtil.logD(TAG, "override enter end bounds for same-transition rotation from=" + endAbsBounds + " to=" + bounds + " startRot=" + pipChange.getStartRotation() + " endRot=" + pipChange.getEndRotation());
            endAbsBounds.set(bounds);
            endAbsBounds2.set(bounds);
            endAbsBounds2.offset(i2, i3);
        }
        PictureInPictureParams pipParams = PipTransitionUtils.getPipParams(pipChange);
        Rect adjustedSourceRectHint = getAdjustedSourceRectHint(transitionInfo, pipChange, deferConfigActivityChange);
        int fixedRotationDelta = PipTransitionUtils.getFixedRotationDelta(transitionInfo, pipChange, this.mPipDisplayLayoutState);
        if (fixedRotationDelta != 0) {
            updatePipChangesForFixedRotation(transitionInfo, pipChange, deferConfigActivityChange);
        }
        PipEnterAnimator pipEnterAnimator = new PipEnterAnimator(this.mContext, this.mPipSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, fixedRotationDelta);
        if (zIsFlexibleEnterPip || PipBoundsAlgorithm.getValidSourceHintRect(pipParams, startAbsBounds, endAbsBounds) == null) {
            rect = adjustedSourceRectHint;
            pictureInPictureParams = pipParams;
            pipEnterAnimator.setAppIconContentOverlay(this.mContext, startAbsBounds, endAbsBounds, pipChange.getTaskInfo().topActivityInfo, this.mPipBoundsState.getLauncherState().getAppIconSizePx(), transitionInfo.getRoot(TransitionUtil.rootIndexFor(pipChange, transitionInfo)).getLeash(), zIsFlexibleEnterPip);
        } else {
            pictureInPictureParams = pipParams;
            rect = adjustedSourceRectHint;
        }
        pictureInPictureParams.copyOnlySet(new PictureInPictureParams.Builder().setSourceRectHint(rect).build());
        prepareConfigAtEndActivity(transaction, transaction2, pipChange, deferConfigActivityChange);
        PipTransition$$ExternalSyntheticLambda6 pipTransition$$ExternalSyntheticLambda6 = new PipTransition$$ExternalSyntheticLambda6(i);
        pipTransition$$ExternalSyntheticLambda6.f$0 = pipEnterAnimator;
        pipTransition$$ExternalSyntheticLambda6.f$1 = pipChange;
        VarHandle.storeStoreFence();
        pipEnterAnimator.setAnimationStartCallback(pipTransition$$ExternalSyntheticLambda6);
        PipTransition$$ExternalSyntheticLambda6 pipTransition$$ExternalSyntheticLambda62 = new PipTransition$$ExternalSyntheticLambda6(1);
        pipTransition$$ExternalSyntheticLambda62.f$1 = this;
        pipTransition$$ExternalSyntheticLambda62.f$0 = pipEnterAnimator;
        VarHandle.storeStoreFence();
        pipEnterAnimator.setAnimationEndCallback(pipTransition$$ExternalSyntheticLambda62);
        cacheAndStartTransitionAnimator(pipEnterAnimator);
        return true;
    }

    private boolean startSubHandlerAnimation(Transitions.TransitionHandler transitionHandler, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mFinishCallback = transitionFinishCallback;
        PipTransition$$ExternalSyntheticLambda5 pipTransition$$ExternalSyntheticLambda5 = new PipTransition$$ExternalSyntheticLambda5();
        pipTransition$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        if (transitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, pipTransition$$ExternalSyntheticLambda5)) {
            return true;
        }
        this.mFinishCallback = null;
        return false;
    }

    private void updatePipChangesForFixedRotation(TransitionInfo transitionInfo, TransitionInfo.Change change, TransitionInfo.Change change2) {
        ComponentName componentName;
        TransitionInfo.Change changeFindFixedRotationChange = findFixedRotationChange(transitionInfo);
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect endAbsBounds2 = change2 != null ? change2.getEndAbsBounds() : null;
        Point point = endAbsBounds2 != null ? new Point(endAbsBounds2.left - endAbsBounds.left, endAbsBounds2.top - endAbsBounds.top) : null;
        int startRotation = change.getStartRotation();
        int endFixedRotation = changeFindFixedRotationChange != null ? changeFindFixedRotationChange.getEndFixedRotation() : this.mPipDisplayLayoutState.getRotation();
        if (startRotation == endFixedRotation) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 9071552513400647833L, 5L, Long.valueOf(startRotation), Long.valueOf(endFixedRotation), String.valueOf(changeFindFixedRotationChange));
        }
        this.mPipTransitionState.setInFixedRotation(true);
        this.mPipDisplayLayoutState.rotateTo(endFixedRotation);
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        oplusPipShellExt.getClass();
        ComponentName componentName2 = change.getTaskInfo() != null ? change.getTaskInfo().topActivity : null;
        if (!oplusPipShellExt.mCachedUserPipBounds.isEmpty() && (componentName = oplusPipShellExt.mCachedUserPipComponent) != null && componentName.equals(componentName2) && oplusPipShellExt.mCachedUserPipRotation == endFixedRotation && pipBoundsAlgorithm.checkBoundsAspectRatio(oplusPipShellExt.mCachedUserPipBounds, oplusPipShellExt.mPipBoundsState.getAspectRatio())) {
            LogUtil.logD("OplusPipShellExt", "updateEndBoundsForFixedRotation restore cache " + oplusPipShellExt.mCachedUserPipBounds + " endRot=" + endFixedRotation + " outEndBounds=" + endAbsBounds);
            endAbsBounds.set(oplusPipShellExt.mCachedUserPipBounds);
        } else {
            pipBoundsAlgorithm.applySnapFraction(endAbsBounds, pipBoundsAlgorithm.getSnapFraction(pipDisplayLayoutState.adjustDestinationBoundsForRotate(pipBoundsAlgorithm.getEntryDestinationBounds(), endFixedRotation)));
        }
        this.mPipBoundsState.setBounds(endAbsBounds);
        boolean z = endFixedRotation - startRotation == -3;
        Rect displayBounds = this.mPipDisplayLayoutState.getDisplayBounds();
        endAbsBounds.offset(z ? 0 : -displayBounds.width(), z ? -displayBounds.height() : 0);
        if (point != null) {
            endAbsBounds2.offsetTo(endAbsBounds.left + point.x, endAbsBounds.top + point.y);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void augmentRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo, @NonNull WindowContainerTransaction windowContainerTransaction) {
        if (isAutoEnterInButtonNavigation(transitionRequestInfo) || isEnterPictureInPictureModeRequest(transitionRequestInfo)) {
            OplusPipShellExt.getInstance().getClass();
            if (OplusPipShellExt.interceptEnterPip(transitionRequestInfo)) {
                LogUtil.logD(TAG, "interceptEnterPip with remoteTransition.");
                return;
            }
            windowContainerTransaction.merge(getEnterPipTransaction(iBinder, transitionRequestInfo.getPipChange()), true);
            this.mEnterTransition = iBinder;
            this.mPipTransitionState.setState(2);
        }
    }

    public void cacheAndStartTransitionAnimator(@NonNull ValueAnimator valueAnimator) {
        this.mTransitionAnimator = valueAnimator;
        valueAnimator.start();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void end() {
        ValueAnimator valueAnimator = this.mTransitionAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.mTransitionAnimator.end();
        this.mTransitionAnimator = null;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    /* renamed from: finishTransition */
    public void lambda$startRemoveAnimation$8() {
        int state = this.mPipTransitionState.getState();
        int i = 0;
        if (state == 1) {
            int i2 = this.mPipEnterAnimatorEnding ? 4 : 0;
            this.mPipEnterAnimatorEnding = false;
            i = i2;
        } else if (state == 3) {
            i = 4;
        } else if (state == 6 || state == 7) {
            i = 7;
        } else if (state == 8) {
            i = 9;
        }
        if (i == 0) {
            Log.wtf(TAG, "PipTransitionState resolved to an undefined state in finishTransition().\ncallers=" + Debug.getCallers(4));
        }
        this.mPipTransitionState.setState(i);
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback != null) {
            this.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    public PipTransitionState getPipTransitionState() {
        return this.mPipTransitionState;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        if (this.mPipTransitionState.getState() != 2) {
            if (isAutoEnterInButtonNavigation(transitionRequestInfo) || isEnterPictureInPictureModeRequest(transitionRequestInfo)) {
                OplusPipShellExt.getInstance().getClass();
                if (OplusPipShellExt.interceptEnterPip(transitionRequestInfo)) {
                    LogUtil.logD(TAG, "interceptEnterPip with remoteTransition.");
                    return null;
                }
                this.mEnterTransition = iBinder;
                this.mPipTransitionState.setState(2);
                return getEnterPipTransaction(iBinder, transitionRequestInfo.getPipChange());
            }
            WindowContainerTransaction windowContainerTransactionHandleRequest = this.mExpandHandler.handleRequest(iBinder, transitionRequestInfo);
            if (windowContainerTransactionHandleRequest != null) {
                this.mExitViaExpandTransition = iBinder;
                return windowContainerTransactionHandleRequest;
            }
            WindowContainerTransaction windowContainerTransactionHandleRequest2 = this.mRemoveHandler.handleRequest(iBinder, transitionRequestInfo);
            if (windowContainerTransactionHandleRequest2 != null) {
                return windowContainerTransactionHandleRequest2;
            }
        }
        return null;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isEnteringPip(@NonNull TransitionInfo.Change change, int i) {
        if (this.mPipTransitionState.getState() != 2 || change.getTaskInfo() == null || change.getTaskInfo().getWindowingMode() != 2) {
            return false;
        }
        if (i == 10 || i == 1 || i == 3 || i == 6) {
            return true;
        }
        Slog.e(TAG, "Found new PIP in transition with mis-matched type=" + Transitions.transitTypeToString(i), new Throwable());
        return false;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isInPip() {
        return this.mPipTransitionState.isInPip();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isInSwipePipToHomeTransition() {
        return this.mPipTransitionState.isInSwipePipToHomeTransition();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isPackageActiveInPip(String str) {
        TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
        return str != null && pipTaskInfo != null && this.mPipTransitionState.isInPip() && str.equals(ComponentUtils.getPackageName(pipTaskInfo.baseIntent));
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isTaskActiveInPip(int i) {
        TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
        return pipTaskInfo != null && this.mPipTransitionState.isInPip() && i == pipTaskInfo.getTaskId();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.mPipDisplayTransferHandler.isPipRemovedMidDisplayTransfer(transitionInfo)) {
            end();
            return;
        }
        if (transitionInfo.getType() == 1001) {
            end();
        }
        this.mExpandHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) {
        this.mContext = context;
        this.mExpandHandler.onDisplayIdChanged(context);
        this.mRemoveHandler.onDisplayIdChanged(context);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onInit() {
        if (PipFlags.isPip2ExperimentEnabled()) {
            this.mTransitions.addHandler(this);
            this.mTransitions.registerObserver(this.mPipDisplayChangeObserver);
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i == 5) {
            this.mTransitions.getMainExecutor().removeCallbacks(this.mBoundsChangeScheduleTimeout);
        }
        if (i2 == 5) {
            this.mTransitions.getMainExecutor().removeCallbacks(this.mBoundsChangeScheduleTimeout);
            this.mTransitions.getMainExecutor().executeDelayed(this.mBoundsChangeScheduleTimeout, BOUNDS_CHANGE_SCHEDULE_TIMEOUT_MS);
        }
        if (i2 == 3) {
            Preconditions.checkState(bundle != null, "No extra bundle for " + this.mPipTransitionState);
            this.mPipTransitionState.setPinnedTaskLeash((SurfaceControl) bundle.getParcelable(PIP_TASK_LEASH, SurfaceControl.class));
            this.mPipTransitionState.setPipTaskInfo((TaskInfo) bundle.getParcelable(PIP_TASK_INFO, TaskInfo.class));
            if (this.mPipTransitionState.getPipTaskToken() != null && this.mPipTransitionState.getPinnedTaskLeash() != null) {
                z = true;
            }
            Preconditions.checkState(z, "Unexpected state for " + this.mPipTransitionState);
            this.mPipInteractionHandler.begin(this.mPipTransitionState.getPinnedTaskLeash(), 2);
            return;
        }
        if (i2 == 4) {
            this.mPipInteractionHandler.end();
            return;
        }
        if (i2 == 6) {
            Preconditions.checkState(this.mPipTransitionState.getPinnedTaskLeash() != null, "Unexpected state for " + this.mPipTransitionState);
            this.mPipInteractionHandler.begin(this.mPipTransitionState.getPinnedTaskLeash(), 4);
            return;
        }
        if (i2 == 7) {
            if (i == 6) {
                this.mPipInteractionHandler.end();
            }
        } else {
            if (i2 != 9) {
                return;
            }
            this.mPipTransitionState.setPinnedTaskLeash(null);
            this.mPipTransitionState.setPipTaskInfo(null);
            this.mPipTransitionState.setPipCandidateTaskInfo(null);
        }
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
        if (i == 0 && state == 7) {
            LogUtil.logD(TAG, "PipTransitionState resolved to an undefined state in abortTransition(),current is already CHANGED_PIP_BOUNDS, just return and will not set next state");
            return;
        }
        if (i == 0) {
            Log.wtf(TAG, "PipTransitionState resolved to an undefined state in abortTransition().\ncallers=" + Debug.getCallers(4));
        }
        this.mPipTransitionState.setState(i);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (z) {
            if (this.mRemoveHandler.isRemoveTransition(iBinder)) {
                this.mRemoveHandler.onTransitionConsumed(iBinder, z, transaction);
            } else if (iBinder == this.mBoundsChangeTransition || this.mPipTransitionState.getState() == 2) {
                onTransitionAborted();
            }
            OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
            if (iBinder != oplusPipShellExt.mRecentToPipTransition) {
                return;
            }
            oplusPipShellExt.mRecentToPipTransition = null;
            if (oplusPipShellExt.mPipTransitionState.getState() == 1 || oplusPipShellExt.mPipTransitionState.getState() == 2) {
                ShellExecutor mainExecutor = oplusPipShellExt.mPipScheduler.getMainExecutor();
                OplusPipShellExt$$ExternalSyntheticLambda0 oplusPipShellExt$$ExternalSyntheticLambda0 = new OplusPipShellExt$$ExternalSyntheticLambda0();
                oplusPipShellExt$$ExternalSyntheticLambda0.f$0 = oplusPipShellExt;
                VarHandle.storeStoreFence();
                mainExecutor.execute(oplusPipShellExt$$ExternalSyntheticLambda0);
                if (oplusPipShellExt.mPipTransitionState.isInSwipePipToHomeTransition()) {
                    oplusPipShellExt.mPipTransitionState.resetSwipePipToHomeState();
                }
                oplusPipShellExt.mPipTransitionState.setState(0);
            }
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void setEnterAnimationType(int i) {
        this.mEnterAnimationType = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (isPipTransitionAnimationOngoing()) {
            Log.wtf(TAG, "PipTransition tried to startAnimation while another PiP animation was playing.\ncallers=" + Debug.getCallers(4));
            return false;
        }
        if (iBinder != this.mEnterTransition && transitionInfo.getType() != 10) {
            if (iBinder == this.mExitViaExpandTransition) {
                this.mExitViaExpandTransition = null;
                return this.mExpandHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            if (iBinder == this.mBoundsChangeTransition) {
                this.mBoundsChangeTransition = null;
                return startBoundsChangeAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            if (startSubHandlerAnimation(this.mRemoveHandler, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback)) {
                return true;
            }
            if (!shouldCleanUp(transitionInfo)) {
                syncPipSurfaceState(transitionInfo, transaction, transaction2);
                return false;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5325424418800415354L, 0L, String.valueOf(this.mPipTransitionState));
            }
            transaction.apply();
            cleanUpState(transitionFinishCallback);
            return true;
        }
        this.mEnterTransition = null;
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            Log.wtf(TAG, "PipTransition did not find a PiP change despite waiting for a scheduled\nenter PiP transition.\ncallers=" + Debug.getCallers(4));
            onTransitionAborted();
            return false;
        }
        prepareOtherTargetTransforms(transitionInfo, transaction, transaction2);
        cleanUpPrevPipIfPresent(transitionInfo, transaction, transaction2);
        Bundle bundle = new Bundle();
        bundle.putParcelable(PIP_TASK_LEASH, pipChange.getLeash());
        bundle.putParcelable(PIP_TASK_INFO, pipChange.getTaskInfo());
        this.mPipTransitionState.lambda$postState$0(3, bundle);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1336075318508636017L, 1L, Long.valueOf(pipChange.getTaskInfo().taskId));
        }
        transaction.setTrustedOverlay(pipChange.getLeash(), true);
        if (isInSwipePipToHomeTransition()) {
            return handleSwipePipToHomeTransition(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (this.mContentPipHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback)) {
            return true;
        }
        if (isLegacyEnter(transitionInfo)) {
            return startAlphaTypeEnterAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, pipChange.getTaskInfo().getToken()) != null) {
            return startBoundsTypeEnterAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        Log.wtf(TAG, "PipTransition.startAnimation didn't handle a scheduled PiP entry\ntransitionInfo=" + transitionInfo + ",\ncallers=" + Debug.getCallers(4));
        return false;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public IBinder startExpandTransition(WindowContainerTransaction windowContainerTransaction, boolean z, boolean z2) {
        if (windowContainerTransaction == null) {
            return null;
        }
        this.mPipTransitionState.setState(8);
        IBinder iBinderStartTransition = this.mTransitions.startTransition(z ? 1002 : 1001, windowContainerTransaction, z2 ? this : null);
        this.mExitViaExpandTransition = iBinderStartTransition;
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startPipBoundsChangeTransition(WindowContainerTransaction windowContainerTransaction, int i) {
        if (windowContainerTransaction == null) {
            return;
        }
        OplusPipShellExt.getInstance().getClass();
        WCTExtInfoReflectionHelper.setPipBoundsChange(windowContainerTransaction, true);
        this.mBoundsChangeTransition = this.mTransitions.startTransition(Transitions.TRANSIT_PIP_BOUNDS_CHANGE, windowContainerTransaction, this);
        this.mBoundsChangeDuration = i;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startRemoveTransition(WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (windowContainerTransaction == null) {
            return;
        }
        this.mPipTransitionState.setState(8);
        this.mRemoveHandler.setPendingRemoveWithFadeout(z);
        this.mTransitions.startTransition(1003, windowContainerTransaction, this);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean syncPipSurfaceState(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null) {
            return false;
        }
        SurfaceControl leash = pipChange.getLeash();
        boolean zIsInPip = this.mPipTransitionState.isInPip();
        this.mPipSurfaceTransactionHelper.round(transaction, leash, zIsInPip).shadow(transaction, leash, zIsInPip);
        this.mPipSurfaceTransactionHelper.round(transaction2, leash, zIsInPip).shadow(transaction2, leash, zIsInPip);
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void cleanUpState() {
        cleanUpState(null);
    }
}
