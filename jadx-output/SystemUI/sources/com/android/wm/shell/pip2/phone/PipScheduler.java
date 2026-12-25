package com.android.wm.shell.pip2.phone;

import android.annotation.Nullable;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.os.Trace;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.desktopmode.DesktopPipTransitionController;
import com.android.wm.shell.desktopmode.RunOnTransitStart;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipScheduler implements PipTransitionState.PipTransitionStateChangedListener {
    private static final int CONTENT_OVERLAY_FADE_OUT_DURATION_MS = 500;
    private static final int DISPLAY_TRANSFER_DURATION_MS = 250;
    public static final int EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS = SystemProperties.getInt("persist.wm.debug.extra_content_overlay_fade_out_delay_ms", 400);
    private static final String TAG = "PipScheduler";
    private final Context mContext;
    private final Optional<DesktopPipTransitionController> mDesktopPipTransitionController;
    private final DisplayController mDisplayController;
    private int mLastFocusedDisplayId;
    private final ShellExecutor mMainExecutor;
    private PipAlphaAnimator mOverlayFadeoutAnimator;
    private PipAlphaAnimatorSupplier mPipAlphaAnimatorSupplier;
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private Supplier<PictureInPictureParams> mPipParamsSupplier;
    private final PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private PipTransitionController mPipTransitionController;
    private final PipTransitionState mPipTransitionState;
    private final Optional<SplitScreenController> mSplitScreenControllerOptional;
    private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private Runnable mUpdateMovementBoundsRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    interface PipAlphaAnimatorSupplier {
        PipAlphaAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i);
    }

    public PipScheduler(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsState pipBoundsState, ShellExecutor shellExecutor, PipTransitionState pipTransitionState, Optional<SplitScreenController> optional, Optional<DesktopPipTransitionController> optional2, PipDesktopState pipDesktopState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState) {
        this.mContext = context;
        this.mPipBoundsState = pipBoundsState;
        this.mMainExecutor = shellExecutor;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipDesktopState = pipDesktopState;
        this.mDesktopPipTransitionController = optional2;
        this.mSplitScreenControllerOptional = optional;
        this.mDisplayController = displayController;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipAlphaAnimatorSupplier = new PipScheduler$$ExternalSyntheticLambda2();
        this.mLastFocusedDisplayId = pipDisplayLayoutState.getDisplayId();
        PipScheduler$$ExternalSyntheticLambda3 pipScheduler$$ExternalSyntheticLambda3 = new PipScheduler$$ExternalSyntheticLambda3();
        pipScheduler$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        optional2.ifPresent(pipScheduler$$ExternalSyntheticLambda3);
    }

    private PictureInPictureParams getPipParams() {
        Supplier<PictureInPictureParams> supplier = this.mPipParamsSupplier;
        return supplier == null ? new PictureInPictureParams.Builder().build() : supplier.get();
    }

    private WindowContainerTransaction getRemovePipTransaction() {
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        if (pipTaskToken == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(pipTaskToken, (Rect) null);
        windowContainerTransaction.setWindowingMode(pipTaskToken, 0);
        windowContainerTransaction.reorder(pipTaskToken, false);
        if (this.mDesktopPipTransitionController.isPresent()) {
            this.mDesktopPipTransitionController.get().handleRemovePipTransition(windowContainerTransaction, pipTaskToken);
        }
        TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
        if (PipUtils.isContentPip(pipTaskInfo)) {
            windowContainerTransaction.startTask(pipTaskInfo.launchIntoPipHostTaskId, (Bundle) null);
        }
        return windowContainerTransaction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(DesktopPipTransitionController desktopPipTransitionController) {
        desktopPipTransitionController.getDesktopTasksController().setPipScheduler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishingPipBoundsChange$5(SurfaceControl surfaceControl) {
        this.mSurfaceControlTransactionFactory.getTransaction().remove(surfaceControl).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleExitPipViaExpand$1(WindowContainerTransaction windowContainerTransaction, SplitScreenController splitScreenController) {
        if (splitScreenController.isTaskInSplitScreen(this.mPipTransitionState.getPipTaskInfo().lastParentTaskIdBeforePip)) {
            splitScreenController.prepareEnterSplitScreen(windowContainerTransaction, null, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleExitPipViaExpand$2(int i, boolean z) {
        WindowContainerTransaction exitPipViaExpandTransaction;
        if (this.mPipTransitionState.isInPip() && (exitPipViaExpandTransaction = getExitPipViaExpandTransaction()) != null) {
            RunOnTransitStart runOnTransitStartAugmentExitViaExpandWCT = augmentExitViaExpandWCT(exitPipViaExpandTransaction, i);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            Optional<SplitScreenController> optional = this.mSplitScreenControllerOptional;
            PipScheduler$$ExternalSyntheticLambda1 pipScheduler$$ExternalSyntheticLambda1 = new PipScheduler$$ExternalSyntheticLambda1();
            pipScheduler$$ExternalSyntheticLambda1.f$0 = this;
            pipScheduler$$ExternalSyntheticLambda1.f$1 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            optional.ifPresent(pipScheduler$$ExternalSyntheticLambda1);
            boolean z2 = !windowContainerTransaction.isEmpty();
            windowContainerTransaction.merge(exitPipViaExpandTransaction, true);
            IBinder iBinderStartExpandTransition = this.mPipTransitionController.startExpandTransition(windowContainerTransaction, z2, z);
            if (runOnTransitStartAugmentExitViaExpandWCT == null || iBinderStartExpandTransition == null) {
                return;
            }
            runOnTransitStartAugmentExitViaExpandWCT.invoke(iBinderStartExpandTransition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleRemovePip$3(boolean z) {
        if (this.mPipTransitionState.isInPip()) {
            this.mPipTransitionController.startRemoveTransition(getRemovePipTransaction(), z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOverlayFadeoutAnimation$4(Runnable runnable) {
        runnable.run();
        this.mOverlayFadeoutAnimator = null;
    }

    private void maybeUpdateMovementBounds() {
        Runnable runnable = this.mUpdateMovementBoundsRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    private void onFinishingPipBoundsChange(Rect rect) {
        if (this.mPipBoundsState.getBounds().equals(rect)) {
            return;
        }
        if (!getPipParams().isSeamlessResizeEnabled() && (this.mPipBoundsState.getBounds().width() != rect.width() || this.mPipBoundsState.getBounds().height() != rect.height())) {
            Rect rect2 = new Rect(rect);
            int i = 0;
            rect2.offsetTo(0, 0);
            SurfaceControl surfaceControlTakeScreenshot = ScreenshotUtils.takeScreenshot(this.mSurfaceControlTransactionFactory.getTransaction(), this.mPipTransitionState.getPinnedTaskLeash(), rect2, 2147483645);
            if (surfaceControlTakeScreenshot != null) {
                PipScheduler$$ExternalSyntheticLambda0 pipScheduler$$ExternalSyntheticLambda0 = new PipScheduler$$ExternalSyntheticLambda0(i);
                pipScheduler$$ExternalSyntheticLambda0.f$0 = this;
                pipScheduler$$ExternalSyntheticLambda0.f$1 = surfaceControlTakeScreenshot;
                VarHandle.storeStoreFence();
                startOverlayFadeoutAnimation(surfaceControlTakeScreenshot, false, pipScheduler$$ExternalSyntheticLambda0);
            }
        }
        this.mPipBoundsState.setBounds(rect);
        maybeUpdateMovementBounds();
    }

    public RunOnTransitStart augmentExitViaExpandWCT(WindowContainerTransaction windowContainerTransaction, int i) {
        if (this.mDesktopPipTransitionController.isPresent()) {
            return this.mDesktopPipTransitionController.get().updateExpandWctForDesktop(windowContainerTransaction, this.mPipTransitionState.getPipTaskInfo(), i);
        }
        return null;
    }

    public void forceFinishTransition() {
        PipTransitionController pipTransitionController = this.mPipTransitionController;
        if (pipTransitionController != null) {
            pipTransitionController.lambda$startRemoveAnimation$8();
        }
    }

    public WindowContainerTransaction getExitPipViaExpandTransaction() {
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        if (pipTaskToken == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(pipTaskToken, (Rect) null);
        windowContainerTransaction.setWindowingMode(pipTaskToken, this.mPipDesktopState.getOutPipWindowingMode(false));
        return windowContainerTransaction;
    }

    public ShellExecutor getMainExecutor() {
        return this.mMainExecutor;
    }

    @VisibleForTesting
    public PipAlphaAnimator getOverlayFadeoutAnimator() {
        return this.mOverlayFadeoutAnimator;
    }

    public SurfaceControl getPipLeash() {
        return this.mPipTransitionState.getPinnedTaskLeash();
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, @Nullable Bundle bundle) {
        PipAlphaAnimator pipAlphaAnimator;
        if ((i2 == 5 || i2 == 8) && (pipAlphaAnimator = this.mOverlayFadeoutAnimator) != null && pipAlphaAnimator.isStarted()) {
            this.mOverlayFadeoutAnimator.end();
            this.mOverlayFadeoutAnimator = null;
        }
    }

    public void scheduleAnimateResizePip(Rect rect, boolean z, int i) {
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        if (pipTaskToken == null || !this.mPipTransitionState.isInPip()) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (z) {
            windowContainerTransaction.deferConfigToTransitionEnd(pipTaskToken);
        }
        windowContainerTransaction.setBounds(pipTaskToken, rect);
        windowContainerTransaction.setCanDropDuringDisplayChange(true);
        this.mPipTransitionController.startPipBoundsChangeTransition(windowContainerTransaction, i);
    }

    public void scheduleExitPipViaExpand(boolean z, int i) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipScheduler$$ExternalSyntheticLambda5 pipScheduler$$ExternalSyntheticLambda5 = new PipScheduler$$ExternalSyntheticLambda5();
        pipScheduler$$ExternalSyntheticLambda5.f$0 = this;
        pipScheduler$$ExternalSyntheticLambda5.f$1 = i;
        pipScheduler$$ExternalSyntheticLambda5.f$2 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(pipScheduler$$ExternalSyntheticLambda5);
    }

    public void scheduleFinishPipBoundsChange(Rect rect) {
        onFinishingPipBoundsChange(rect);
        this.mPipTransitionController.lambda$startRemoveAnimation$8();
    }

    public void scheduleMoveToDisplay(int i, Rect rect) {
        Trace.instant(32L, "PipScheduler#scheduleMoveToDisplay: " + i);
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        DisplayAreaInfo displayAreaInfo = this.mPipDesktopState.getRootTaskDisplayAreaOrganizer().getDisplayAreaInfo(i);
        if (pipTaskToken == null || !this.mPipTransitionState.isInPip() || displayAreaInfo == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        WindowContainerToken windowContainerToken = displayAreaInfo.token;
        windowContainerTransaction.setBounds(pipTaskToken, rect);
        windowContainerTransaction.reparent(pipTaskToken, windowContainerToken, true);
        this.mPipTransitionController.startPipBoundsChangeTransition(windowContainerTransaction, 250);
    }

    public void scheduleRemovePip(boolean z) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipScheduler$$ExternalSyntheticLambda6 pipScheduler$$ExternalSyntheticLambda6 = new PipScheduler$$ExternalSyntheticLambda6();
        pipScheduler$$ExternalSyntheticLambda6.f$0 = this;
        pipScheduler$$ExternalSyntheticLambda6.f$1 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(pipScheduler$$ExternalSyntheticLambda6);
    }

    public void scheduleUserResizePip(Rect rect, float f, int i) {
        if (rect.isEmpty() || !this.mPipTransitionState.isInPip()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4739848556506594355L, 0L, String.valueOf(TAG), String.valueOf(rect), String.valueOf(this.mPipTransitionState));
                return;
            }
            return;
        }
        SurfaceControl pinnedTaskLeash = this.mPipTransitionState.getPinnedTaskLeash();
        if (pinnedTaskLeash == null || !pinnedTaskLeash.isValid()) {
            return;
        }
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mPipSurfaceTransactionHelper.setPipTransformations(pinnedTaskLeash, transaction, this.mPipBoundsState.getBounds(), rect, f);
        if (this.mPipDesktopState.isDraggingPipAcrossDisplaysEnabled() && i != this.mLastFocusedDisplayId) {
            this.mPipDesktopState.getRootTaskDisplayAreaOrganizer().reparentToDisplayArea(i, pinnedTaskLeash, transaction);
            this.mLastFocusedDisplayId = i;
        }
        transaction.apply();
    }

    @VisibleForTesting
    public void setOverlayFadeoutAnimator(PipAlphaAnimator pipAlphaAnimator) {
        this.mOverlayFadeoutAnimator = pipAlphaAnimator;
    }

    @VisibleForTesting
    public void setPipAlphaAnimatorSupplier(PipAlphaAnimatorSupplier pipAlphaAnimatorSupplier) {
        this.mPipAlphaAnimatorSupplier = pipAlphaAnimatorSupplier;
    }

    public void setPipParamsSupplier(Supplier<PictureInPictureParams> supplier) {
        this.mPipParamsSupplier = supplier;
    }

    public void setPipTransitionController(PipTransitionController pipTransitionController) {
        this.mPipTransitionController = pipTransitionController;
    }

    @VisibleForTesting
    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public void setUpdateMovementBoundsRunnable(Runnable runnable) {
        this.mUpdateMovementBoundsRunnable = runnable;
    }

    public void startOverlayFadeoutAnimation(SurfaceControl surfaceControl, boolean z, Runnable runnable) {
        PipAlphaAnimator pipAlphaAnimator = this.mPipAlphaAnimatorSupplier.get(this.mContext, this.mPipSurfaceTransactionHelper, surfaceControl, null, null, 1);
        this.mOverlayFadeoutAnimator = pipAlphaAnimator;
        pipAlphaAnimator.setDuration(500L);
        this.mOverlayFadeoutAnimator.setStartDelay(z ? EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS : 0L);
        PipAlphaAnimator pipAlphaAnimator2 = this.mOverlayFadeoutAnimator;
        PipScheduler$$ExternalSyntheticLambda0 pipScheduler$$ExternalSyntheticLambda0 = new PipScheduler$$ExternalSyntheticLambda0(1);
        pipScheduler$$ExternalSyntheticLambda0.f$0 = this;
        pipScheduler$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        pipAlphaAnimator2.setAnimationEndCallback(pipScheduler$$ExternalSyntheticLambda0);
        this.mOverlayFadeoutAnimator.start();
    }

    public void syncPipBoundsAfterResizeAborted(Rect rect) {
        if (rect.isEmpty() || !this.mPipTransitionState.isInPip()) {
            return;
        }
        if (!this.mPipBoundsState.getBounds().equals(rect)) {
            this.mPipBoundsState.setBounds(rect);
            maybeUpdateMovementBounds();
        }
        scheduleUserResizePip(rect);
    }

    public void scheduleAnimateResizePip(Rect rect, boolean z) {
        scheduleAnimateResizePip(rect, z, 0);
    }

    public void scheduleAnimateResizePip(Rect rect) {
        scheduleAnimateResizePip(rect, false);
    }

    public void scheduleUserResizePip(Rect rect, int i) {
        scheduleUserResizePip(rect, 0.0f, i);
    }

    public void scheduleUserResizePip(Rect rect, float f) {
        scheduleUserResizePip(rect, f, this.mPipDisplayLayoutState.getDisplayId());
    }

    public void scheduleUserResizePip(Rect rect) {
        scheduleUserResizePip(rect, 0.0f, this.mPipDisplayLayoutState.getDisplayId());
    }
}
