package com.android.wm.shell.pip;

import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class PipTransitionController implements Transitions.TransitionHandler {
    public static final int ANIM_TYPE_ALPHA = 1;
    public static final int ANIM_TYPE_BOUNDS = 0;
    private static final String TAG = "PipTransitionController";
    protected DefaultMixedHandler mMixedHandler;
    protected final PipBoundsAlgorithm mPipBoundsAlgorithm;
    protected final PipBoundsState mPipBoundsState;
    protected final PipMenuController mPipMenuController;
    protected PipTaskOrganizer mPipOrganizer;
    protected final ShellTaskOrganizer mShellTaskOrganizer;
    protected final Transitions mTransitions;
    protected final AtomicBoolean mInUnhandledTransition = new AtomicBoolean(false);
    private final Map<PipTransitionCallback, Executor> mPipTransitionCallbacks = new HashMap();
    protected boolean mMergeFinishTransition = true;
    public boolean mLeashEmpty = false;
    protected final PipAnimationController.PipAnimationCallback mPipAnimationCallback = new PipAnimationController.PipAnimationCallback() { // from class: com.android.wm.shell.pip.PipTransitionController.1
        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public void onPipAnimationCancel(TaskInfo taskInfo, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer;
            SurfaceControl surfaceControl;
            if (PipAnimationController.isInPipDirection(pipTransitionAnimator.getTransitionDirection()) && (surfaceControl = (pipTaskOrganizer = PipTransitionController.this.mPipOrganizer).mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, null, true);
            }
            PipTransitionController.this.sendOnPipTransitionCancelled(pipTransitionAnimator.getTransitionDirection());
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public void onPipAnimationEnd(TaskInfo taskInfo, SurfaceControl.Transaction transaction, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer;
            SurfaceControl surfaceControl;
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            LogUtil.d(PipTransitionController.TAG, "onPipAnimationEnd, getDestinationBounds = " + pipTransitionAnimator.getDestinationBounds() + " direction = " + transitionDirection);
            PipTransitionController.this.mPipBoundsState.setBounds(pipTransitionAnimator.getDestinationBounds());
            if (transitionDirection == 5) {
                return;
            }
            if (PipAnimationController.isInPipDirection(transitionDirection) && (surfaceControl = (pipTaskOrganizer = PipTransitionController.this.mPipOrganizer).mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, null, true);
            }
            PipTransitionController.this.onFinishResize(taskInfo, pipTransitionAnimator.getDestinationBounds(), pipTransitionAnimator.getLeashOffset(), transitionDirection, transaction);
            PipTransitionController.this.sendOnPipTransitionFinished(transitionDirection);
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public void onPipAnimationStart(TaskInfo taskInfo, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTransitionController.this.sendOnPipTransitionStarted(pipTransitionAnimator.getTransitionDirection());
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface AnimationType {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface PipTransitionCallback {
        void onPipTransitionCanceled(int i);

        void onPipTransitionFinished(int i);

        void onPipTransitionStarted(int i, Rect rect);
    }

    public PipTransitionController(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, PipBoundsState pipBoundsState, PipMenuController pipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm) {
        this.mPipBoundsState = pipBoundsState;
        this.mPipMenuController = pipMenuController;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mTransitions = transitions;
        PipTransitionController$$ExternalSyntheticLambda1 pipTransitionController$$ExternalSyntheticLambda1 = new PipTransitionController$$ExternalSyntheticLambda1();
        pipTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipTransitionController$$ExternalSyntheticLambda1, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendOnPipTransitionCancelled$2(Map.Entry entry, int i) {
        ((PipTransitionCallback) entry.getKey()).onPipTransitionCanceled(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendOnPipTransitionFinished$1(Map.Entry entry, int i) {
        ((PipTransitionCallback) entry.getKey()).onPipTransitionFinished(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendOnPipTransitionStarted$0(Map.Entry entry, int i, Rect rect) {
        ((PipTransitionCallback) entry.getKey()).onPipTransitionStarted(i, rect);
    }

    public void applyTransaction(WindowContainerTransaction windowContainerTransaction) {
        this.mShellTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    public void augmentRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, WindowContainerTransaction windowContainerTransaction) {
        throw new IllegalStateException("Request isn't entering PiP");
    }

    public void cleanUpState() {
    }

    public void closeHighPerfSession() {
    }

    public void dump(PrintWriter printWriter, String str) {
    }

    public void end() {
    }

    public void end(@Nullable Runnable runnable) {
    }

    @Nullable
    public TransitionInfo.Change findFixedRotationChange(TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getEndFixedRotation() != -1) {
                return change;
            }
        }
        return null;
    }

    /* renamed from: finishTransition */
    public void lambda$startRemoveAnimation$8() {
    }

    public void forceFinishTransition() {
    }

    public int getOutPipWindowingMode() {
        return 0;
    }

    public boolean handleRotateDisplay(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        return false;
    }

    public boolean isEnteringPip(TransitionInfo.Change change, int i) {
        return false;
    }

    public boolean isInPip() {
        return false;
    }

    public boolean isInSwipePipToHomeTransition() {
        return false;
    }

    public boolean isInUnhandledTransition() {
        return this.mInUnhandledTransition.get();
    }

    public boolean isPackageActiveInPip(@Nullable String str) {
        return false;
    }

    public boolean isTaskActiveInPip(int i) {
        return false;
    }

    public void onFinishResize(TaskInfo taskInfo, Rect rect, Point point, int i, SurfaceControl.Transaction transaction) {
    }

    public void onFixedRotationFinished() {
    }

    public void onFixedRotationStarted() {
    }

    public void onInit() {
        this.mTransitions.addHandler(this);
    }

    public void onStartSwipePipToHome() {
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState.Builder().setTransitioningToPip(true).build(), 0);
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8189372673897383003L, 0L, null);
            }
        }
    }

    public void onTransitionAborted() {
    }

    public void registerPipTransitionCallback(PipTransitionCallback pipTransitionCallback, Executor executor) {
        this.mPipTransitionCallbacks.put(pipTransitionCallback, executor);
    }

    public boolean requestHasPipEnter(TransitionRequestInfo transitionRequestInfo) {
        return transitionRequestInfo.getType() == 10;
    }

    public void sendOnPipTransitionCancelled(int i) {
        int i2 = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -356640916490602654L, 1L, Long.valueOf(i));
        }
        for (Map.Entry<PipTransitionCallback, Executor> entry : this.mPipTransitionCallbacks.entrySet()) {
            Executor value = entry.getValue();
            PipTransitionController$$ExternalSyntheticLambda2 pipTransitionController$$ExternalSyntheticLambda2 = new PipTransitionController$$ExternalSyntheticLambda2(i2);
            pipTransitionController$$ExternalSyntheticLambda2.f$0 = entry;
            pipTransitionController$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            value.execute(pipTransitionController$$ExternalSyntheticLambda2);
        }
    }

    public void sendOnPipTransitionFinished(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1875374233534254061L, 1L, Long.valueOf(i));
        }
        Iterator<Map.Entry<PipTransitionCallback, Executor>> it = this.mPipTransitionCallbacks.entrySet().iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<PipTransitionCallback, Executor> next = it.next();
            Executor value = next.getValue();
            PipTransitionController$$ExternalSyntheticLambda2 pipTransitionController$$ExternalSyntheticLambda2 = new PipTransitionController$$ExternalSyntheticLambda2(i2);
            pipTransitionController$$ExternalSyntheticLambda2.f$0 = next;
            pipTransitionController$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            value.execute(pipTransitionController$$ExternalSyntheticLambda2);
        }
        if (PipAnimationController.isInPipDirection(i)) {
            try {
                ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState.Builder().setTransitioningToPip(false).build(), 0);
            } catch (RemoteException | IllegalStateException unused) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8189372673897383003L, 0L, null);
                }
            }
        }
    }

    public void sendOnPipTransitionStarted(int i) {
        Rect bounds = this.mPipBoundsState.getBounds();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2546532866731920044L, 1L, Long.valueOf(i), String.valueOf(bounds));
        }
        for (Map.Entry<PipTransitionCallback, Executor> entry : this.mPipTransitionCallbacks.entrySet()) {
            Executor value = entry.getValue();
            PipTransitionController$$ExternalSyntheticLambda0 pipTransitionController$$ExternalSyntheticLambda0 = new PipTransitionController$$ExternalSyntheticLambda0();
            pipTransitionController$$ExternalSyntheticLambda0.f$0 = entry;
            pipTransitionController$$ExternalSyntheticLambda0.f$1 = i;
            pipTransitionController$$ExternalSyntheticLambda0.f$2 = bounds;
            VarHandle.storeStoreFence();
            value.execute(pipTransitionController$$ExternalSyntheticLambda0);
        }
        if (!PipAnimationController.isInPipDirection(i) || isInSwipePipToHomeTransition()) {
            return;
        }
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState.Builder().setTransitioningToPip(true).build(), 0);
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8189372673897383003L, 0L, null);
            }
        }
    }

    public void setBoundsStateForEntry(ComponentName componentName, PictureInPictureParams pictureInPictureParams, ActivityInfo activityInfo) {
        this.mPipBoundsState.setBoundsStateForEntry(componentName, activityInfo, pictureInPictureParams, this.mPipBoundsAlgorithm);
    }

    public void setEnterAnimationType(int i) {
    }

    public void setMergeFinishTransition(boolean z) {
        this.mMergeFinishTransition = z;
    }

    public void setMixedHandler(DefaultMixedHandler defaultMixedHandler) {
        this.mMixedHandler = defaultMixedHandler;
    }

    public void setPipOrganizer(PipTaskOrganizer pipTaskOrganizer) {
        this.mPipOrganizer = pipTaskOrganizer;
    }

    public void startEnterAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
    }

    public void startExitTransition(int i, WindowContainerTransaction windowContainerTransaction, @Nullable Rect rect) {
    }

    public IBinder startExpandTransition(WindowContainerTransaction windowContainerTransaction, boolean z, boolean z2) {
        return null;
    }

    public void startHighPerfSession() {
    }

    public void startPipBoundsChangeTransition(WindowContainerTransaction windowContainerTransaction, int i) {
    }

    public void startRemoveTransition(WindowContainerTransaction windowContainerTransaction, boolean z) {
    }

    public boolean syncPipSurfaceState(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        return false;
    }
}
