package com.android.wm.shell.back;

import android.window.BackEvent;
import android.window.BackProgressAnimator;
import com.android.wm.shell.back.CrossTaskBackAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda0 implements BackProgressAnimator.ProgressCallback {
    public /* synthetic */ CrossTaskBackAnimation f$0;

    public final void onProgressUpdate(BackEvent backEvent) {
        CrossTaskBackAnimation crossTaskBackAnimation = this.f$0;
        int i = CrossTaskBackAnimation.Callback.$r8$clinit;
        crossTaskBackAnimation.onGestureProgress(backEvent);
    }
}
