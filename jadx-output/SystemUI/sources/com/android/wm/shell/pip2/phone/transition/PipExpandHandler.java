package com.android.wm.shell.pip2.phone.transition;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.desktopmode.RunOnTransitStart;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.animation.PipAnimator;
import com.android.wm.shell.pip2.animation.PipExpandAnimator;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import com.oplus.transition.FlexibleTransitionUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipExpandHandler implements Transitions.TransitionHandler, PipDisplayLayoutState.DisplayIdListener {
    private Context mContext;
    private final DisplayController mDisplayController;

    @VisibleForTesting
    @Nullable
    IBinder mExitViaExpandTransition;

    @Nullable
    private Transitions.TransitionFinishCallback mFinishCallback;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipInteractionHandler mPipInteractionHandler;
    private final PipScheduler mPipScheduler;
    private final PipTransitionState mPipTransitionState;
    private final Optional<SplitScreenController> mSplitScreenControllerOptional;

    @NonNull
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    @Nullable
    private ValueAnimator mTransitionAnimator;
    private PipExpandAnimatorSupplier mPipExpandAnimatorSupplier = new PipExpandHandler$$ExternalSyntheticLambda0();
    private PipExpandAlphaAnimatorSupplier mPipExpandAlphaAnimatorSupplier = new PipExpandHandler$$ExternalSyntheticLambda0();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    interface PipExpandAlphaAnimatorSupplier {
        PipAlphaAnimator get(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes4.dex */
    interface PipExpandAnimatorSupplier {
        PipExpandAnimator get(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, @NonNull SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3, @Nullable Rect rect4, int i, Boolean bool);
    }

    public PipExpandHandler(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, PipInteractionHandler pipInteractionHandler, PipScheduler pipScheduler, Optional<SplitScreenController> optional, DisplayController displayController) {
        this.mContext = context;
        this.mPipBoundsState = pipBoundsState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipTransitionState = pipTransitionState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipDesktopState = pipDesktopState;
        this.mPipInteractionHandler = pipInteractionHandler;
        this.mPipScheduler = pipScheduler;
        this.mSplitScreenControllerOptional = optional;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mDisplayController = displayController;
    }

    private void adjustBoundsForAppCompat(@NonNull Rect rect, @NonNull TransitionInfo.Change change, int i) {
        if (change.getTaskInfo() == null) {
            return;
        }
        Rect rect2 = change.getTaskInfo().appCompatTaskInfo != null ? change.getTaskInfo().appCompatTaskInfo.topActivityLetterboxBounds : null;
        if (rect2 == null || rect2.isEmpty()) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2529549012998079883L, 0L, String.valueOf(rect), String.valueOf(rect2));
        }
        if (i == 0) {
            rect.set(rect2);
            return;
        }
        int iWidth = rect2.width();
        int iHeight = rect2.height();
        int i2 = rect2.left;
        int i3 = rect2.top;
        if (i == 1) {
            int iWidth2 = (this.mPipDisplayLayoutState.getDisplayBounds().width() - i3) - iHeight;
            i3 = i2;
            i2 = iWidth2;
        } else if (i == 3) {
            int iHeight2 = (this.mPipDisplayLayoutState.getDisplayBounds().height() - i2) - iWidth;
            i2 = i3;
            i3 = iHeight2;
        }
        rect.set(i2, i3, iHeight + i2, iWidth + i3);
    }

    private void cacheAndStartTransitionAnimator(@NonNull ValueAnimator valueAnimator) {
        this.mTransitionAnimator = valueAnimator;
        valueAnimator.start();
    }

    private void finishTransition() {
        if (this.mPipTransitionState.getState() != 8 && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3464151303435924430L, 0L, String.valueOf(this.mPipTransitionState));
        }
        this.mPipTransitionState.setState(9);
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback != null) {
            this.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    private void handleExpandFixedRotation(TransitionInfo.Change change, int i) {
        Rect endAbsBounds = change.getEndAbsBounds();
        int iWidth = endAbsBounds.width();
        int iHeight = endAbsBounds.height();
        int i2 = endAbsBounds.left;
        int i3 = endAbsBounds.top;
        if (i == 1) {
            i2 = -(i2 + iWidth);
        } else {
            i3 = -(i3 + iHeight);
        }
        endAbsBounds.set(i3, i2, iHeight + i3, iWidth + i2);
    }

    private boolean isFloatParentExpand(@NonNull TransitionInfo.Change change) {
        if (change.getTaskInfo() == null) {
            return false;
        }
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (startAbsBounds == null || endAbsBounds == null || startAbsBounds.isEmpty() || endAbsBounds.isEmpty() || startAbsBounds.equals(endAbsBounds)) {
            return false;
        }
        if (startAbsBounds.left == endAbsBounds.left && startAbsBounds.top == endAbsBounds.top) {
            return false;
        }
        return FlexibleTaskTransitionUtils.isPipExpandParentInFloat(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
    }

    private boolean isLaunchingPipActivityFromDifferentDisplay(@NonNull TransitionRequestInfo transitionRequestInfo, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.mPipTransitionState.getPipTaskInfo() != null && TransitionUtil.isOpeningType(transitionRequestInfo.getType()) && this.mPipTransitionState.getPipTaskInfo().taskId == runningTaskInfo.taskId && this.mPipTransitionState.getPipTaskInfo().topActivity != null && this.mPipTransitionState.getPipTaskInfo().topActivity.equals(runningTaskInfo.topActivity) && runningTaskInfo.displayId != this.mPipDisplayLayoutState.getDisplayId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExpandAnimation$0(SurfaceControl surfaceControl, TransitionInfo.Change change, SurfaceControl.Transaction transaction, TransitionInfo transitionInfo) {
        this.mPipInteractionHandler.begin(surfaceControl, 0);
        if (change != null) {
            setupMultiActivityExpandAnimationForFloatParent(transaction, change);
            setupMultiActivityExpandAnimation(transitionInfo, transaction, surfaceControl, change);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExpandAnimation$1(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, boolean z, TransitionInfo.Change change2) {
        if (change.getTaskInfo() == null) {
            transaction.setCrop(surfaceControl, null);
            if (z) {
                transaction.setPosition(surfaceControl, 0.0f, 0.0f).setScale(surfaceControl, 1.0f, 1.0f);
            }
        }
        if (change2 != null) {
            setupMultiActivityAnimationFinalState(transaction, change, surfaceControl, change2);
        }
        finishTransition();
        this.mPipInteractionHandler.end();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExpandToSplitAnimation$3(SurfaceControl surfaceControl) {
        this.mPipInteractionHandler.begin(surfaceControl, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExpandToSplitAnimation$4(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        if (change == null) {
            transaction.setPosition(surfaceControl, 0.0f, 0.0f);
        }
        finishTransition();
        this.mPipInteractionHandler.end();
    }

    private void saveReentryState() {
        this.mPipBoundsState.saveReentryState(this.mPipBoundsAlgorithm.getSnapFraction(this.mPipBoundsState.getBounds()));
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        Rect bounds = this.mPipBoundsState.getBounds();
        int rotation = this.mPipDisplayLayoutState.getRotation();
        ComponentName lastPipComponentName = this.mPipBoundsState.getLastPipComponentName();
        if (bounds != null) {
            oplusPipShellExt.getClass();
            if (!bounds.isEmpty() && lastPipComponentName != null) {
                oplusPipShellExt.mCachedUserPipBounds.set(bounds);
                oplusPipShellExt.mCachedUserPipRotation = rotation;
                oplusPipShellExt.mCachedUserPipComponent = lastPipComponentName;
                LogUtil.logD("OplusPipShellExt", "cacheUserPipBounds bounds=" + bounds + " rot=" + rotation + " component=" + lastPipComponentName);
                return;
            }
        }
        oplusPipShellExt.mCachedUserPipBounds.setEmpty();
        oplusPipShellExt.mCachedUserPipRotation = -1;
        oplusPipShellExt.mCachedUserPipComponent = null;
    }

    private void setupMultiActivityAnimationFinalState(@NonNull SurfaceControl.Transaction transaction, @NonNull TransitionInfo.Change change, @NonNull SurfaceControl surfaceControl, @NonNull TransitionInfo.Change change2) {
        if (this.mPipDesktopState.isDesktopWindowingPipEnabled() && change2.getTaskInfo().getWindowingMode() == 5) {
            transaction.reparent(surfaceControl, change2.getLeash());
            transaction.setPosition(surfaceControl, change.getEndRelOffset().x, change.getEndRelOffset().y);
            transaction.setAlpha(change2.getLeash(), 1.0f);
        }
    }

    private void setupMultiActivityExpandAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl surfaceControl, @NonNull TransitionInfo.Change change) {
        if (this.mPipDesktopState.isDesktopWindowingPipEnabled()) {
            int iFindRootIndex = transitionInfo.findRootIndex(this.mPipDisplayLayoutState.getDisplayId());
            int windowingMode = change.getTaskInfo().getWindowingMode();
            if (iFindRootIndex != -1 && windowingMode == 5) {
                transaction.reparent(surfaceControl, transitionInfo.getRoot(iFindRootIndex).getLeash());
                transaction.setAlpha(change.getLeash(), 0.0f);
            } else if (windowingMode == 1) {
                change.setStartAbsBounds(change.getEndAbsBounds());
                transaction.setPosition(change.getLeash(), change.getStartAbsBounds().left, change.getStartAbsBounds().top);
                transaction.setCrop(change.getLeash(), change.getEndAbsBounds());
            }
        }
    }

    private void setupMultiActivityExpandAnimationForFloatParent(@NonNull SurfaceControl.Transaction transaction, @NonNull TransitionInfo.Change change) {
        if (isFloatParentExpand(change)) {
            Rect endAbsBounds = change.getEndAbsBounds();
            LogUtil.logD("PipExpandHandler", "setupMultiActivityExpandAnimationForFloatParent startAbs " + change.getStartAbsBounds() + " -> " + endAbsBounds);
            change.setStartAbsBounds(endAbsBounds);
            transaction.setPosition(change.getLeash(), (float) endAbsBounds.left, (float) endAbsBounds.top);
            transaction.setCrop(change.getLeash(), endAbsBounds);
        }
    }

    private boolean startExpandAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean z;
        SurfaceControl.Transaction transaction3;
        boolean z2;
        TransitionInfo.Change change;
        SurfaceControl.Transaction transaction4;
        PipAnimator pipAnimator;
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, pipTaskToken);
        OplusPipShellExt.getInstance().getClass();
        if (transitionInfo == null || changeByToken == null || changeByToken.getTaskInfo() == null || PipTransitionUtils.findFixedRotationChange(transitionInfo) == null) {
            z = false;
        } else {
            LogUtil.logD("OplusPipShellExt", "prefer reparented AR for expand transit=" + transitionInfo.getType() + " taskId=" + changeByToken.getTaskInfo().taskId + " mode=" + changeByToken.getMode());
            z = true;
        }
        if (changeByToken == null || z) {
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TransitionInfo.Change change2 = (TransitionInfo.Change) it.next();
                if (change2.getTaskInfo() == null && change2.getLastParent() != null && change2.getLastParent().equals(pipTaskToken)) {
                    changeByToken = change2;
                    break;
                }
            }
            if (changeByToken == null) {
                return false;
            }
        }
        TransitionInfo.Change change3 = changeByToken;
        for (TransitionInfo.Change change4 : transitionInfo.getChanges()) {
            if (change4.getTaskInfo() == null && change4.getMode() == 1) {
                Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change4);
                if (FlexibleTransitionUtils.isFlexibleActivityTransition(flexibleTaskBundleFromChange)) {
                    float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange);
                    SurfaceControl leash = change4.getLeash();
                    if (leash != null && leash.isValid()) {
                        transaction.setMatrix(leash, flexibleTaskScale, 0.0f, 0.0f, flexibleTaskScale);
                    }
                }
            }
        }
        this.mPipTransitionState.setState(8);
        this.mFinishCallback = transitionFinishCallback;
        PictureInPictureParams pipParams = null;
        TransitionInfo.Change changeByToken2 = change3.getTaskInfo() == null ? PipTransitionUtils.getChangeByToken(transitionInfo, change3.getParent()) : null;
        if (changeByToken2 != null) {
            transaction.setLayer(changeByToken2.getLeash(), SplitLayout.RESTING_DIM_LAYER);
        }
        Rect startAbsBounds = change3.getStartAbsBounds();
        Rect endAbsBounds = change3.getEndAbsBounds();
        int i = -PipTransitionUtils.getFixedRotationDelta(transitionInfo, change3, this.mPipDisplayLayoutState);
        if (changeByToken2 != null) {
            adjustBoundsForAppCompat(endAbsBounds, changeByToken2, i);
        }
        if (change3.hasFlags(512)) {
            startAbsBounds.offset(-endAbsBounds.left, -endAbsBounds.top);
            endAbsBounds.offsetTo(0, 0);
        }
        SurfaceControl leash2 = PipTransitionUtils.getLeash(change3);
        if (change3.getTaskInfo() != null) {
            pipParams = PipTransitionUtils.getPipParams(change3);
        } else if (changeByToken2 != null && changeByToken2.getTaskInfo() != null) {
            pipParams = PipTransitionUtils.getPipParams(changeByToken2);
        }
        Rect validSourceHintRect = PipBoundsAlgorithm.getValidSourceHintRect(pipParams, endAbsBounds, startAbsBounds);
        if (i != 0) {
            handleExpandFixedRotation(change3, i);
        }
        boolean z3 = (change3.getEndDisplayId() == -1 || change3.getStartDisplayId() == change3.getEndDisplayId()) ? false : true;
        if (z3) {
            transaction3 = transaction2;
            pipAnimator = this.mPipExpandAlphaAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, leash2, transaction, transaction3, 0);
            transaction4 = transaction;
            z2 = true;
            change = changeByToken2;
        } else {
            transaction3 = transaction2;
            z2 = true;
            change = changeByToken2;
            transaction4 = transaction;
            pipAnimator = this.mPipExpandAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, leash2, transaction4, transaction3, endAbsBounds, startAbsBounds, endAbsBounds, validSourceHintRect, i, Boolean.valueOf(this.mPipDesktopState.isPipInDesktopMode()));
        }
        if (z3) {
            Rect endAbsBounds2 = change3.getEndAbsBounds();
            transaction4.setWindowCrop(leash2, endAbsBounds2.width(), endAbsBounds2.height());
            transaction4.setPosition(leash2, endAbsBounds2.left, endAbsBounds2.top);
            transaction3.setPosition(leash2, endAbsBounds2.left, endAbsBounds2.top);
        }
        PipExpandHandler$$ExternalSyntheticLambda5 pipExpandHandler$$ExternalSyntheticLambda5 = new PipExpandHandler$$ExternalSyntheticLambda5();
        pipExpandHandler$$ExternalSyntheticLambda5.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda5.f$1 = leash2;
        pipExpandHandler$$ExternalSyntheticLambda5.f$2 = change;
        pipExpandHandler$$ExternalSyntheticLambda5.f$3 = transaction4;
        pipExpandHandler$$ExternalSyntheticLambda5.f$4 = transitionInfo;
        VarHandle.storeStoreFence();
        pipAnimator.setAnimationStartCallback(pipExpandHandler$$ExternalSyntheticLambda5);
        Bundle flexibleTaskBundleFromChange2 = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change3);
        boolean zIsPipEnterFlexible = FlexibleTaskTransitionUtils.isPipEnterFlexible(flexibleTaskBundleFromChange2);
        if (zIsPipEnterFlexible) {
            float flexibleTaskScale2 = FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange2);
            if (pipAnimator instanceof PipExpandAnimator) {
                ((PipExpandAnimator) pipAnimator).setFlexibleTaskScale(flexibleTaskScale2);
            }
        }
        PipExpandHandler$$ExternalSyntheticLambda6 pipExpandHandler$$ExternalSyntheticLambda6 = new PipExpandHandler$$ExternalSyntheticLambda6();
        pipExpandHandler$$ExternalSyntheticLambda6.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda6.f$1 = change3;
        pipExpandHandler$$ExternalSyntheticLambda6.f$2 = transaction3;
        pipExpandHandler$$ExternalSyntheticLambda6.f$3 = leash2;
        pipExpandHandler$$ExternalSyntheticLambda6.f$4 = zIsPipEnterFlexible;
        pipExpandHandler$$ExternalSyntheticLambda6.f$5 = change;
        VarHandle.storeStoreFence();
        pipAnimator.setAnimationEndCallback(pipExpandHandler$$ExternalSyntheticLambda6);
        cacheAndStartTransitionAnimator(pipAnimator);
        saveReentryState();
        return z2;
    }

    private boolean startExpandToSplitAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change change;
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                change = null;
                break;
            }
            change = (TransitionInfo.Change) it.next();
            if (change.getTaskInfo() == null && change.getLastParent() != null && change.getLastParent().equals(pipTaskToken)) {
                break;
            }
        }
        if (change == null || change.getLeash() == null) {
            return false;
        }
        this.mPipTransitionState.setState(8);
        this.mFinishCallback = transitionFinishCallback;
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, change.getParent());
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (changeByToken != null) {
            startAbsBounds.offset(-changeByToken.getStartAbsBounds().left, -changeByToken.getStartAbsBounds().top);
            endAbsBounds.offset(-changeByToken.getEndAbsBounds().left, -changeByToken.getEndAbsBounds().top);
        }
        SurfaceControl leash = change.getLeash();
        PipExpandAnimator pipExpandAnimator = this.mPipExpandAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, leash, transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, null, 0, Boolean.valueOf(this.mPipDesktopState.isPipInDesktopMode()));
        Optional<SplitScreenController> optional = this.mSplitScreenControllerOptional;
        PipExpandHandler$$ExternalSyntheticLambda2 pipExpandHandler$$ExternalSyntheticLambda2 = new PipExpandHandler$$ExternalSyntheticLambda2();
        pipExpandHandler$$ExternalSyntheticLambda2.f$0 = transaction2;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipExpandHandler$$ExternalSyntheticLambda2);
        PipExpandHandler$$ExternalSyntheticLambda3 pipExpandHandler$$ExternalSyntheticLambda3 = new PipExpandHandler$$ExternalSyntheticLambda3();
        pipExpandHandler$$ExternalSyntheticLambda3.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda3.f$1 = leash;
        VarHandle.storeStoreFence();
        pipExpandAnimator.setAnimationStartCallback(pipExpandHandler$$ExternalSyntheticLambda3);
        PipExpandHandler$$ExternalSyntheticLambda4 pipExpandHandler$$ExternalSyntheticLambda4 = new PipExpandHandler$$ExternalSyntheticLambda4();
        pipExpandHandler$$ExternalSyntheticLambda4.f$0 = this;
        pipExpandHandler$$ExternalSyntheticLambda4.f$1 = changeByToken;
        pipExpandHandler$$ExternalSyntheticLambda4.f$2 = transaction2;
        pipExpandHandler$$ExternalSyntheticLambda4.f$3 = leash;
        VarHandle.storeStoreFence();
        pipExpandAnimator.setAnimationEndCallback(pipExpandHandler$$ExternalSyntheticLambda4);
        cacheAndStartTransitionAnimator(pipExpandAnimator);
        saveReentryState();
        return true;
    }

    public void end() {
        ValueAnimator valueAnimator = this.mTransitionAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.mTransitionAnimator.end();
        this.mTransitionAnimator = null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null || !isLaunchingPipActivityFromDifferentDisplay(transitionRequestInfo, triggerTask)) {
            return null;
        }
        this.mExitViaExpandTransition = iBinder;
        WindowContainerTransaction exitPipViaExpandTransaction = this.mPipScheduler.getExitPipViaExpandTransaction();
        RunOnTransitStart runOnTransitStartAugmentExitViaExpandWCT = this.mPipScheduler.augmentExitViaExpandWCT(exitPipViaExpandTransaction, triggerTask.displayId);
        if (runOnTransitStartAugmentExitViaExpandWCT != null) {
            runOnTransitStartAugmentExitViaExpandWCT.invoke(iBinder);
        }
        return exitPipViaExpandTransaction;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        end();
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(Context context) {
        this.mContext = context;
    }

    @VisibleForTesting
    public void setPipExpandAlphaAnimatorSupplier(@NonNull PipExpandAlphaAnimatorSupplier pipExpandAlphaAnimatorSupplier) {
        this.mPipExpandAlphaAnimatorSupplier = pipExpandAlphaAnimatorSupplier;
    }

    @VisibleForTesting
    public void setPipExpandAnimatorSupplier(@NonNull PipExpandAnimatorSupplier pipExpandAnimatorSupplier) {
        this.mPipExpandAnimatorSupplier = pipExpandAnimatorSupplier;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        int type = transitionInfo.getType();
        if (type == 1001) {
            return startExpandAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (type == 1002) {
            return startExpandToSplitAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (iBinder != this.mExitViaExpandTransition) {
            return false;
        }
        this.mExitViaExpandTransition = null;
        return startExpandAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
    }
}
