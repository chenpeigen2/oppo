package androidx.media3.session;

import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda50 implements MediaSessionStub.SessionTask {
    public /* synthetic */ MediaItem f$0;
    public /* synthetic */ long f$1;

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final ListenableFuture run(int i) {
        return MediaSessionStub.lambda$setMediaItemWithStartPosition$32(this.f$0, this.f$1, null, null, i);
    }
}
