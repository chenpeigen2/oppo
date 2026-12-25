package androidx.media3.session;

import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Rating;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSessionStub;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda6 implements MediaSessionStub.SessionTask, Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(PlayerWrapper playerWrapper) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 3:
                MediaSessionStub.lambda$setPlaybackParameters$31((PlaybackParameters) obj, null);
                break;
            default:
                MediaSessionStub.lambda$setPlaylistMetadata$36((MediaMetadata) obj, null);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public ListenableFuture run(int i) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return MediaSessionStub.lambda$sendSessionResultSuccess$1((MediaSessionStub.ControllerPlayerTask) obj, null, null, i);
            case 1:
                return MediaSessionStub.lambda$setRating$29((Rating) obj, null, null, i);
            case 2:
                return MediaSessionStub.lambda$replaceMediaItems$51((ImmutableList) obj, null, null, i);
            case 3:
            default:
                return MediaSessionStub.lambda$getLibraryRoot$71((MediaLibraryService$LibraryParams) obj, null, null, i);
            case 4:
                return MediaSessionStub.lambda$dispatchCustomCommandAsPredefinedCommand$25((CommandButton) obj, null, null, i);
        }
    }
}
