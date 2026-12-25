package com.android.wm.shell.transition;

import android.app.ActivityManager;
import com.android.wm.shell.shared.FocusTransitionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ FocusTransitionListener f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onFocusedTaskChanged(this.f$1, this.f$2, this.f$3);
    }
}
