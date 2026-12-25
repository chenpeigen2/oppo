package androidx.compose.ui.scrollcapture;

import android.os.CancellationSignal;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComposeScrollCaptureCallback_androidKt$$ExternalSyntheticLambda0 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ Job f$0;

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        Job job = this.f$0;
        Job.Key key = Job.Key;
        job.cancel(null);
    }
}
