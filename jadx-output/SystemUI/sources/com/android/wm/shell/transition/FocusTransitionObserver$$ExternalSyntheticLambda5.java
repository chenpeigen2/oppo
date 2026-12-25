package com.android.wm.shell.transition;

import android.app.ActivityManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ FocusTransitionObserver f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.notifyTaskFocusChanged((ActivityManager.RunningTaskInfo) obj);
    }
}
