package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.os.Bundle;
import android.view.SurfaceControl;
import com.android.wm.shell.shared.IOplusTaskListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class OplusTaskListener extends IOplusTaskListener.Stub {
    @Override // com.android.wm.shell.shared.IOplusTaskListener
    public abstract void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo);

    @Override // com.android.wm.shell.shared.IOplusTaskListener
    public abstract void onLandScapeSceneExit(boolean z);

    @Override // com.android.wm.shell.shared.IOplusTaskListener
    public abstract void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl);

    @Override // com.android.wm.shell.shared.IOplusTaskListener
    public abstract void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo);

    @Override // com.android.wm.shell.shared.IOplusTaskListener
    public abstract void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo);

    @Override // com.android.wm.shell.shared.IOplusTaskListener
    public abstract void onTransitionFinished(Bundle bundle);
}
