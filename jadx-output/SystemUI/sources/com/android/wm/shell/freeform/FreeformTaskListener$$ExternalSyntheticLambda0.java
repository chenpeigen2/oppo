package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskListener$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((TaskChangeListener) obj).onNonTransitionTaskChanging(this.f$0);
    }
}
