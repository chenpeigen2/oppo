package com.android.wifitrackerlib;

import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BaseWifiTracker$$ExternalSyntheticLambda4 implements Executor {
    public /* synthetic */ WifiPickerTracker f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f$0.mWorkerHandler.post(runnable);
    }
}
