package androidx.media3.session;

import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda31 implements MediaSessionStub.SessionTask {
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ long f$2;

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final ListenableFuture run(int i) {
        return MediaSessionStub.lambda$setMediaItemsWithStartIndex$35(this.f$0, this.f$1, this.f$2, null, null, i);
    }
}
