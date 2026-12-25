package androidx.media3.session;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda8 implements MediaSessionStub.SessionTask, Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(PlayerWrapper playerWrapper) {
        MediaSessionStub.lambda$setAudioAttributes$67((AudioAttributes) this.f$0, this.f$1, null);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public ListenableFuture run(int i) {
        switch (this.$r8$classId) {
            case 0:
                return MediaSessionStub.lambda$setMediaItemsWithResetPosition$34((List) this.f$0, this.f$1, null, null, i);
            default:
                return MediaSessionStub.lambda$setMediaItemItemWithResetPositionForControllerInfo$33((MediaItem) this.f$0, this.f$1, null, null, i);
        }
    }
}
