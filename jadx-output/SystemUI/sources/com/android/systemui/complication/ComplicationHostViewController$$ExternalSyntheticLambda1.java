package com.android.systemui.complication;

import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda1 implements DisposableHandle {
    public /* synthetic */ Job f$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        Job job = this.f$0;
        boolean z = ComplicationHostViewController.DEBUG;
        job.cancel(null);
    }
}
