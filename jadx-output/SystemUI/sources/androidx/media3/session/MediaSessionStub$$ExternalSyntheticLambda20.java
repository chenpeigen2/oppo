package androidx.media3.session;

import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda20 implements MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaItem f$0;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda20(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final ListenableFuture run(int i) {
        int i2 = this.$r8$classId;
        MediaItem mediaItem = this.f$0;
        switch (i2) {
            case 0:
                return MediaSessionStub.lambda$addMediaItemWithIndex$39(mediaItem, null, null, i);
            case 1:
                return MediaSessionStub.lambda$replaceMediaItem$49(mediaItem, null, null, i);
            default:
                return MediaSessionStub.lambda$addMediaItem$37(mediaItem, null, null, i);
        }
    }
}
