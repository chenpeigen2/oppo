package com.android.wm.shell.pip2.tv;

import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.Context;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.pip.PipFlags;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipTaskListener implements ShellTaskOrganizer.TaskListener {
    private static final float EPSILON = 0.01f;
    private static final String TAG = "TvPipTaskListener";
    private final ShellExecutor mMainExecutor;
    private PictureInPictureParams mPictureInPictureParams = new PictureInPictureParams.Builder().build();
    private final PipParamsChangedForwarder mPipParamsChangedForwarder;
    private final PipTransitionState mPipTransitionState;
    private final TvPipBoundsAlgorithm mTvPipBoundsAlgorithm;

    public TvPipTaskListener(Context context, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, TvPipBoundsState tvPipBoundsState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, PipParamsChangedForwarder pipParamsChangedForwarder, @ShellMainThread ShellExecutor shellExecutor) {
        this.mPipTransitionState = pipTransitionState;
        this.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        this.mMainExecutor = shellExecutor;
        this.mTvPipBoundsAlgorithm = tvPipBoundsAlgorithm;
        if (PipFlags.isPip2ExperimentEnabled()) {
            TvPipTaskListener$$ExternalSyntheticLambda0 tvPipTaskListener$$ExternalSyntheticLambda0 = new TvPipTaskListener$$ExternalSyntheticLambda0();
            tvPipTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            tvPipTaskListener$$ExternalSyntheticLambda0.f$1 = shellTaskOrganizer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(tvPipTaskListener$$ExternalSyntheticLambda0);
        }
        TvPipTaskListener$$ExternalSyntheticLambda1 tvPipTaskListener$$ExternalSyntheticLambda1 = new TvPipTaskListener$$ExternalSyntheticLambda1();
        tvPipTaskListener$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        tvPipBoundsState.addOnPipComponentChangedListener(tvPipTaskListener$$ExternalSyntheticLambda1);
    }

    private boolean aspectRatioChanged(float f, float f2) {
        return Math.abs(f - f2) > EPSILON;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ShellTaskOrganizer shellTaskOrganizer) {
        shellTaskOrganizer.addListenerForType(this, -4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(ComponentName componentName, ComponentName componentName2) {
        this.mPictureInPictureParams = new PictureInPictureParams.Builder().build();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        if (this.mPictureInPictureParams.equals(pictureInPictureParams)) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5004200911797170222L, 0L, TAG, String.valueOf(runningTaskInfo.topActivity), String.valueOf(this.mPipTransitionState), String.valueOf(this.mPictureInPictureParams), String.valueOf(pictureInPictureParams));
        }
        setPictureInPictureParams(pictureInPictureParams);
    }

    public void setPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        if (pictureInPictureParams == null) {
            this.mPictureInPictureParams = new PictureInPictureParams.Builder().build();
            return;
        }
        if (this.mPictureInPictureParams.equals(pictureInPictureParams)) {
            return;
        }
        float aspectRatioFloat = pictureInPictureParams.getAspectRatioFloat();
        if (aspectRatioChanged(aspectRatioFloat, this.mPictureInPictureParams.getAspectRatioFloat()) && this.mTvPipBoundsAlgorithm.isValidPictureInPictureAspectRatio(aspectRatioFloat)) {
            this.mPipParamsChangedForwarder.notifyAspectRatioChanged(aspectRatioFloat);
        }
        if (aspectRatioChanged(pictureInPictureParams.getExpandedAspectRatioFloat(), this.mPictureInPictureParams.getExpandedAspectRatioFloat())) {
            this.mPipParamsChangedForwarder.notifyExpandedAspectRatioChanged(pictureInPictureParams.getExpandedAspectRatioFloat());
        }
        if (PipUtils.remoteActionsChanged(pictureInPictureParams.getActions(), this.mPictureInPictureParams.getActions()) || !PipUtils.remoteActionsMatch(pictureInPictureParams.getCloseAction(), this.mPictureInPictureParams.getCloseAction())) {
            this.mPipParamsChangedForwarder.notifyActionsChanged(pictureInPictureParams.getActions(), pictureInPictureParams.getCloseAction());
        }
        if (!Objects.equals(pictureInPictureParams.getTitle(), this.mPictureInPictureParams.getTitle())) {
            this.mPipParamsChangedForwarder.notifyTitleChanged(pictureInPictureParams.getTitle());
        }
        if (!Objects.equals(pictureInPictureParams.getSubtitle(), this.mPictureInPictureParams.getSubtitle())) {
            this.mPipParamsChangedForwarder.notifySubtitleChanged(pictureInPictureParams.getSubtitle());
        }
        this.mPictureInPictureParams = pictureInPictureParams;
    }
}
