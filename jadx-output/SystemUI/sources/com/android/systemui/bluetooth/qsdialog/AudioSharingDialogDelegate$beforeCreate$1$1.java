package com.android.systemui.bluetooth.qsdialog;

import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingDialogDelegate$beforeCreate$1$1 implements Runnable {
    public /* synthetic */ Job $job;

    @Override // java.lang.Runnable
    public final void run() {
        Job job = this.$job;
        Job.Key key = Job.Key;
        job.cancel(null);
    }
}
