package com.android.wm.shell.pip2.phone.transition;

import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ContentPipHandler implements Transitions.TransitionHandler {
    private final Context mContext;
    private final int mEnterAnimationDuration;
    private Transitions.TransitionFinishCallback mFinishCallback;
    private PipResizeAnimatorSupplier mPipResizeAnimatorSupplier = new ContentPipHandler$$ExternalSyntheticLambda1();
    private final PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private final PipTransitionState mPipTransitionState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface PipResizeAnimatorSupplier {
        PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i, float f);
    }

    public ContentPipHandler(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipTransitionState pipTransitionState) {
        this.mContext = context;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipTransitionState = pipTransitionState;
        this.mEnterAnimationDuration = context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishTransition() {
        if (this.mPipTransitionState.getState() != 3 && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7434099645659007585L, 0L, String.valueOf(this.mPipTransitionState));
        }
        this.mPipTransitionState.setState(4);
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback != null) {
            this.mFinishCallback = null;
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    private boolean isContentPipEnter(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        return pipChange != null && pipChange.getTaskInfo() != null && PipUtils.isContentPip(pipChange.getTaskInfo()) && TransitionUtil.isOpeningMode(pipChange.getMode());
    }

    private boolean startEnterContentPipAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null || pipChange.getTaskInfo() == null) {
            return false;
        }
        this.mFinishCallback = transitionFinishCallback;
        Rect startAbsBounds = pipChange.getStartAbsBounds();
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        Rect validSourceHintRect = PipBoundsAlgorithm.getValidSourceHintRect(pipChange.getTaskInfo().getPictureInPictureParams(), pipChange.getStartAbsBounds(), pipChange.getEndAbsBounds());
        if (validSourceHintRect != null) {
            startAbsBounds.set(validSourceHintRect);
            transaction.setWindowCrop(pipChange.getLeash(), endAbsBounds.width(), endAbsBounds.height());
            transaction2.setWindowCrop(pipChange.getLeash(), endAbsBounds.width(), endAbsBounds.height());
        }
        PipResizeAnimator pipResizeAnimator = this.mPipResizeAnimatorSupplier.get(this.mContext, this.mPipSurfaceTransactionHelper, pipChange.getLeash(), transaction, transaction2, endAbsBounds, startAbsBounds, endAbsBounds, this.mEnterAnimationDuration, 0.0f);
        ContentPipHandler$$ExternalSyntheticLambda0 contentPipHandler$$ExternalSyntheticLambda0 = new ContentPipHandler$$ExternalSyntheticLambda0();
        contentPipHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pipResizeAnimator.setAnimationEndCallback(contentPipHandler$$ExternalSyntheticLambda0);
        pipResizeAnimator.start();
        return true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public void setPipResizeAnimatorSupplier(PipResizeAnimatorSupplier pipResizeAnimatorSupplier) {
        this.mPipResizeAnimatorSupplier = pipResizeAnimatorSupplier;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (isContentPipEnter(transitionInfo)) {
            return startEnterContentPipAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        return false;
    }
}
