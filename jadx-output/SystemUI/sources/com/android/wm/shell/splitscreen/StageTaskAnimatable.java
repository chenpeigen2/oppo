package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class StageTaskAnimatable implements com.android.wm.shell.splitscreen.animation.Animatable {
    private final boolean mIsMainStage;
    private final StageCoordinator mStageCoordinator;
    private final StageTaskListener mStageTask;

    public StageTaskAnimatable(StageTaskListener stageTaskListener, boolean z, StageCoordinator stageCoordinator) {
        this.mStageTask = stageTaskListener;
        this.mIsMainStage = z;
        this.mStageCoordinator = stageCoordinator;
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void attachAnimLeashToParentSurface(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        transaction.reparent(surfaceControl, this.mStageCoordinator.getSplitContainerLayer());
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void attachToOriginalParentSurface(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.reparent(surfaceControl, this.mStageCoordinator.getSplitContainerLayer());
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public SurfaceControl getSurfaceControl() {
        return this.mStageTask.mRootLeash;
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void onAnimationLeashCreated(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        resetSurfacePositionForAnimationLeash(transaction);
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void onAnimationLeashLost(SurfaceControl.Transaction transaction) {
        boolean z = this.mIsMainStage;
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        Rect mainStageBounds = z ? stageCoordinator.getExtImpl().getMainStageBounds() : stageCoordinator.getExtImpl().getSideStageBounds();
        Rect rootBounds = this.mStageCoordinator.getExtImpl().getRootBounds();
        mainStageBounds.offset(-rootBounds.left, -rootBounds.top);
        SurfaceControl surfaceControl = getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setPosition(surfaceControl, mainStageBounds.left, mainStageBounds.top);
    }

    public void resetSurfacePositionForAnimationLeash(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setPosition(surfaceControl, 0.0f, 0.0f);
    }
}
