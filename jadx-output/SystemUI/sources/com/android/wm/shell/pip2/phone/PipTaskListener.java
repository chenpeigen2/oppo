package com.android.wm.shell.pip2.phone;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.ArraySet;
import android.view.SurfaceControl;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.Preconditions;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.pip.PipFlags;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipTaskListener implements ShellTaskOrganizer.TaskListener, PipTransitionState.PipTransitionStateChangedListener {

    @VisibleForTesting
    static final String ANIMATING_ASPECT_RATIO_CHANGE = "animating_aspect_ratio_change";
    private static final int ASPECT_RATIO_CHANGE_DURATION = 250;
    private final Context mContext;
    private final ShellExecutor mMainExecutor;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private PipResizeAnimatorSupplier mPipResizeAnimatorSupplier;
    private final PipScheduler mPipScheduler;
    private final PipTransitionState mPipTransitionState;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private PictureInPictureParams mPictureInPictureParams = new PictureInPictureParams.Builder().build();
    private boolean mWaitingForAspectRatioChange = false;
    private final List<PipParamsChangedCallback> mPipParamsChangedListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PipParamsChangedCallback {
        default void onActionsChanged(List<RemoteAction> list, RemoteAction remoteAction) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    interface PipResizeAnimatorSupplier {
        PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i, float f);
    }

    public PipTaskListener(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipScheduler pipScheduler, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, @ShellMainThread ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
        this.mPipScheduler = pipScheduler;
        this.mPipBoundsState = pipBoundsState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mMainExecutor = shellExecutor;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        if (PipFlags.isPip2ExperimentEnabled()) {
            PipTaskListener$$ExternalSyntheticLambda0 pipTaskListener$$ExternalSyntheticLambda0 = new PipTaskListener$$ExternalSyntheticLambda0(1);
            pipTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            pipTaskListener$$ExternalSyntheticLambda0.f$1 = shellTaskOrganizer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipTaskListener$$ExternalSyntheticLambda0);
        }
        this.mPipResizeAnimatorSupplier = new PipTaskListener$$ExternalSyntheticLambda3();
        PipTaskListener$$ExternalSyntheticLambda4 pipTaskListener$$ExternalSyntheticLambda4 = new PipTaskListener$$ExternalSyntheticLambda4();
        pipTaskListener$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        pipScheduler.setPipParamsSupplier(pipTaskListener$$ExternalSyntheticLambda4);
        PipTaskListener$$ExternalSyntheticLambda5 pipTaskListener$$ExternalSyntheticLambda5 = new PipTaskListener$$ExternalSyntheticLambda5();
        pipTaskListener$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.addOnPipComponentChangedListener(pipTaskListener$$ExternalSyntheticLambda5);
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$logRemoteActions$2(StringJoiner stringJoiner, RemoteAction remoteAction) {
        stringJoiner.add(remoteAction.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ShellTaskOrganizer shellTaskOrganizer) {
        shellTaskOrganizer.addListenerForType(this, -4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(ComponentName componentName, ComponentName componentName2) {
        this.mPictureInPictureParams = new PictureInPictureParams.Builder().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPipTransitionStateChanged$4(Rect rect) {
        this.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }

    private void logRemoteActions(@NonNull PictureInPictureParams pictureInPictureParams) {
        StringJoiner stringJoiner = new StringJoiner("|", "[", "]");
        if (pictureInPictureParams.hasSetActions()) {
            List<RemoteAction> actions = pictureInPictureParams.getActions();
            PipTaskListener$$ExternalSyntheticLambda6 pipTaskListener$$ExternalSyntheticLambda6 = new PipTaskListener$$ExternalSyntheticLambda6();
            pipTaskListener$$ExternalSyntheticLambda6.f$0 = stringJoiner;
            VarHandle.storeStoreFence();
            actions.forEach(pipTaskListener$$ExternalSyntheticLambda6);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2247363879092567951L, 0L, String.valueOf(stringJoiner.toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onAspectRatioChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$onTaskInfoChanged$3(float f) {
        this.mPipBoundsState.setAspectRatio(f);
        this.mPipBoundsState.updateMinMaxSize(f);
        if (this.mPipBoundsAlgorithm.getAdjustedDestinationBounds(this.mPipBoundsState.getBounds(), this.mPipBoundsState.getAspectRatio()).equals(this.mPipBoundsState.getBounds())) {
            return;
        }
        this.mPipTransitionState.lambda$postState$0(5, MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m(ANIMATING_ASPECT_RATIO_CHANGE, true));
    }

    public void addParamsChangedListener(PipParamsChangedCallback pipParamsChangedCallback) {
        if (this.mPipParamsChangedListeners.contains(pipParamsChangedCallback)) {
            return;
        }
        this.mPipParamsChangedListeners.add(pipParamsChangedCallback);
    }

    public PictureInPictureParams getPictureInPictureParams() {
        return this.mPictureInPictureParams;
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        int i3 = 0;
        if (i2 == 5) {
            boolean z = bundle.getBoolean(ANIMATING_ASPECT_RATIO_CHANGE);
            this.mWaitingForAspectRatioChange = z;
            if (z) {
                this.mPipScheduler.scheduleAnimateResizePip(this.mPipBoundsAlgorithm.getAdjustedDestinationBounds(this.mPipBoundsState.getBounds(), this.mPipBoundsState.getAspectRatio()), false, 250);
                return;
            }
            return;
        }
        if (i2 != 6) {
            return;
        }
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
        SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
        Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
        int i4 = bundle.getInt("animating_bounds_change_duration", 0);
        Preconditions.checkNotNull(this.mPipTransitionState.getPinnedTaskLeash(), "Leash is null for bounds transition.");
        if (this.mWaitingForAspectRatioChange) {
            this.mWaitingForAspectRatioChange = false;
            PipResizeAnimator pipResizeAnimator = this.mPipResizeAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, this.mPipTransitionState.getPinnedTaskLeash(), transaction, transaction2, rect, this.mPipBoundsState.getBounds(), rect, i4, 0.0f);
            PipTaskListener$$ExternalSyntheticLambda0 pipTaskListener$$ExternalSyntheticLambda0 = new PipTaskListener$$ExternalSyntheticLambda0(i3);
            pipTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            pipTaskListener$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            pipResizeAnimator.setAnimationEndCallback(pipTaskListener$$ExternalSyntheticLambda0);
            pipResizeAnimator.start();
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName;
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        if (oplusPipShellExt.mPipTransitionState.isPipStateIdle()) {
            TaskInfo pipTaskInfo = oplusPipShellExt.mPipTransitionState.getPipTaskInfo();
            if (runningTaskInfo != null && pipTaskInfo != null && runningTaskInfo.taskId == pipTaskInfo.taskId && runningTaskInfo.topActivity != null && (componentName = pipTaskInfo.topActivity) != null) {
                if (((ArraySet) OplusPipShellExt.EXPAND_PIP_ACTIVE_PKG).contains(componentName.getPackageName()) && !runningTaskInfo.topActivity.equals(pipTaskInfo.topActivity)) {
                    LogUtil.logD("OplusPipShellExt", "scheduleExitPipViaExpand on topActivity changed: " + pipTaskInfo.topActivity + " -> " + runningTaskInfo.topActivity);
                    oplusPipShellExt.mPipScheduler.scheduleExitPipViaExpand(true, pipTaskInfo.getDisplayId());
                }
            }
        }
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        if (this.mPictureInPictureParams.equals(pictureInPictureParams)) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8967888972749681434L, 0L, String.valueOf(runningTaskInfo.topActivity), String.valueOf(this.mPipTransitionState), String.valueOf(this.mPictureInPictureParams), String.valueOf(pictureInPictureParams));
        }
        setPictureInPictureParams(pictureInPictureParams);
        float aspectRatioFloat = this.mPictureInPictureParams.getAspectRatioFloat();
        if (this.mPictureInPictureParams.hasSetAspectRatio() && this.mPipBoundsAlgorithm.isValidPictureInPictureAspectRatio(aspectRatioFloat) && PipUtils.aspectRatioChanged(aspectRatioFloat, this.mPipBoundsState.getAspectRatio())) {
            PipTransitionState pipTransitionState = this.mPipTransitionState;
            PipTaskListener$$ExternalSyntheticLambda1 pipTaskListener$$ExternalSyntheticLambda1 = new PipTaskListener$$ExternalSyntheticLambda1();
            pipTaskListener$$ExternalSyntheticLambda1.f$0 = this;
            pipTaskListener$$ExternalSyntheticLambda1.f$1 = aspectRatioFloat;
            VarHandle.storeStoreFence();
            pipTransitionState.setOnIdlePipTransitionStateRunnable(pipTaskListener$$ExternalSyntheticLambda1);
        }
    }

    public void setPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        if (this.mPictureInPictureParams.equals(pictureInPictureParams)) {
            return;
        }
        if (pictureInPictureParams != null && (PipUtils.remoteActionsChanged(pictureInPictureParams.getActions(), this.mPictureInPictureParams.getActions()) || !PipUtils.remoteActionsMatch(pictureInPictureParams.getCloseAction(), this.mPictureInPictureParams.getCloseAction()))) {
            Iterator<PipParamsChangedCallback> it = this.mPipParamsChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().onActionsChanged(pictureInPictureParams.getActions(), pictureInPictureParams.getCloseAction());
            }
        }
        if (pictureInPictureParams == null) {
            pictureInPictureParams = new PictureInPictureParams.Builder().build();
        }
        this.mPictureInPictureParams = pictureInPictureParams;
        logRemoteActions(pictureInPictureParams);
    }

    @VisibleForTesting
    public void setPipResizeAnimatorSupplier(PipResizeAnimatorSupplier pipResizeAnimatorSupplier) {
        this.mPipResizeAnimatorSupplier = pipResizeAnimatorSupplier;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public boolean supportCompatUI() {
        return false;
    }
}
