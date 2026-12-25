package com.android.wm.shell.pip.tv;

import android.app.PictureInPictureParams;
import android.content.Context;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import java.util.Objects;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipTaskOrganizer extends PipTaskOrganizer {
    public TvPipTaskOrganizer(Context context, ShellInit shellInit, SyncTransactionQueue syncTransactionQueue, PipTransitionState pipTransitionState, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PipMenuController pipMenuController, PipAnimationController pipAnimationController, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipTransitionController pipTransitionController, PipParamsChangedForwarder pipParamsChangedForwarder, Optional<SplitScreenController> optional, Optional<PipPerfHintController> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, PipUiEventLogger pipUiEventLogger, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor) {
        super(context, shellInit, syncTransactionQueue, pipTransitionState, pipBoundsState, pipDisplayLayoutState, pipBoundsAlgorithm, pipMenuController, pipAnimationController, pipSurfaceTransactionHelper, pipTransitionController, pipParamsChangedForwarder, optional, optional2, Optional.empty(), rootTaskDisplayAreaOrganizer, displayController, pipUiEventLogger, shellTaskOrganizer, shellExecutor);
    }

    @Override // com.android.wm.shell.pip.PipTaskOrganizer
    public void applyNewPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        super.applyNewPictureInPictureParams(pictureInPictureParams);
        if (PipUtils.aspectRatioChanged(pictureInPictureParams.getExpandedAspectRatioFloat(), this.mPictureInPictureParams.getExpandedAspectRatioFloat())) {
            this.mPipParamsChangedForwarder.notifyExpandedAspectRatioChanged(pictureInPictureParams.getExpandedAspectRatioFloat());
        }
        if (!Objects.equals(pictureInPictureParams.getTitle(), this.mPictureInPictureParams.getTitle())) {
            this.mPipParamsChangedForwarder.notifyTitleChanged(pictureInPictureParams.getTitle());
        }
        if (Objects.equals(pictureInPictureParams.getSubtitle(), this.mPictureInPictureParams.getSubtitle())) {
            return;
        }
        this.mPipParamsChangedForwarder.notifySubtitleChanged(pictureInPictureParams.getSubtitle());
    }

    @Override // com.android.wm.shell.pip.PipTaskOrganizer
    public void cancelAnimationOnTaskVanished() {
        PipTransitionController pipTransitionController = this.mPipTransitionController;
        if (pipTransitionController instanceof TvPipTransition) {
            ((TvPipTransition) pipTransitionController).cancelAnimations();
        }
        if (this.mLeash != null) {
            this.mSurfaceControlTransactionFactory.getTransaction().setAlpha(this.mLeash, 0.0f).apply();
        }
    }

    @Override // com.android.wm.shell.pip.PipTaskOrganizer
    public boolean shouldAlwaysFadeIn() {
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTaskOrganizer
    public boolean shouldAttachMenuEarly() {
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTaskOrganizer
    public boolean shouldSyncPipTransactionWithMenu() {
        return true;
    }
}
