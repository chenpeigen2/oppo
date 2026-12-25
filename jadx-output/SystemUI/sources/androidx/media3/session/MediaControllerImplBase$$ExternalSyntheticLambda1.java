package androidx.media3.session;

import android.os.Bundle;
import android.view.Surface;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.session.MediaControllerImplBase;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda1 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerImplBase mediaControllerImplBase = this.f$0;
                List list = (List) this.f$1;
                MediaControllerStub mediaControllerStub = mediaControllerImplBase.controllerStub;
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                CollectPreconditions.checkNonnegative(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < list.size()) {
                    Bundle bundle = ((MediaItem) list.get(i2)).toBundle(true);
                    int i4 = i3 + 1;
                    int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i4);
                    if (iExpandedCapacity > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                    }
                    objArrCopyOf[i3] = bundle;
                    i2++;
                    i3 = i4;
                }
                iMediaSession.setMediaItems(mediaControllerStub, i, new BundleListRetriever(ImmutableList.asImmutableList(i3, objArrCopyOf)));
                break;
            case 1:
                iMediaSession.setPlaylistMetadata(this.f$0.controllerStub, i, ((MediaMetadata) this.f$1).toBundle());
                break;
            case 2:
                iMediaSession.setMediaItem(this.f$0.controllerStub, i, ((MediaItem) this.f$1).toBundle(true));
                break;
            case 3:
                iMediaSession.setTrackSelectionParameters(this.f$0.controllerStub, i, ((TrackSelectionParameters) this.f$1).toBundle());
                break;
            case 4:
                iMediaSession.setRating(this.f$0.controllerStub, i, ((Rating) this.f$1).toBundle());
                break;
            case 5:
                MediaControllerImplBase mediaControllerImplBase2 = this.f$0;
                PlaybackParameters playbackParameters = (PlaybackParameters) this.f$1;
                MediaControllerStub mediaControllerStub2 = mediaControllerImplBase2.controllerStub;
                playbackParameters.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putFloat(PlaybackParameters.FIELD_SPEED, playbackParameters.speed);
                bundle2.putFloat(PlaybackParameters.FIELD_PITCH, playbackParameters.pitch);
                iMediaSession.setPlaybackParameters(mediaControllerStub2, i, bundle2);
                break;
            default:
                iMediaSession.setVideoSurface(this.f$0.controllerStub, i, (Surface) this.f$1);
                break;
        }
    }
}
