package com.android.systemui.display.data.repository;

import android.app.ActivityManager;
import com.android.wm.shell.shared.FocusTransitionListener;
import kotlin.Pair;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1 implements FocusTransitionListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public int displayId;
    public ActivityManager.RunningTaskInfo taskInfo;

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedDisplayChanged(int i) {
        this.displayId = i;
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(new Pair(Integer.valueOf(i), this.taskInfo));
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        if (z2) {
            this.taskInfo = runningTaskInfo;
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(new Pair(Integer.valueOf(this.displayId), runningTaskInfo));
        }
    }
}
