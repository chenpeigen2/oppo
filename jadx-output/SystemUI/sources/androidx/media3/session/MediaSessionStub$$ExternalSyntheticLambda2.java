package androidx.media3.session;

import android.view.Surface;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda2 implements Consumer, MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(PlayerWrapper playerWrapper) {
        switch (this.$r8$classId) {
            case 0:
                ((MediaSessionStub) this.f$0).lambda$setTrackSelectionParameters$70((TrackSelectionParameters) this.f$1, null);
                break;
            case 1:
                ((MediaSessionStub) this.f$0).lambda$playForControllerInfo$19(null, null);
                break;
            default:
                ((MediaSessionStub) this.f$0).lambda$setVideoSurface$55((Surface) this.f$1, null);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public ListenableFuture run(int i) {
        switch (this.$r8$classId) {
            case 2:
                return MediaSessionStub.lambda$setRatingWithMediaId$28((String) this.f$0, (Rating) this.f$1, null, null, i);
            case 3:
                return MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$9((MediaSessionStub.SessionTask) this.f$0, (MediaSessionStub.MediaItemsWithStartPositionPlayerTask) this.f$1, null, null, i);
            default:
                return MediaSessionStub.lambda$handleMediaItemsWhenReady$6((MediaSessionStub.SessionTask) this.f$0, (MediaSessionStub.MediaItemPlayerTask) this.f$1, null, null, i);
        }
    }
}
