package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda22 implements MediaSessionStub.SessionTask {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SessionCommand f$1;
    public /* synthetic */ Bundle f$2;

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final ListenableFuture run(int i) {
        return MediaSessionStub.lambda$onCustomCommandWithProgressUpdate$24(this.f$0, this.f$1, this.f$2, null, null, i);
    }
}
