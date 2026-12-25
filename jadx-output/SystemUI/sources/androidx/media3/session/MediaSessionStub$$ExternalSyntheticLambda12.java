package androidx.media3.session;

import android.view.Surface;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda12 implements MediaSessionStub.SessionTask, Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(PlayerWrapper playerWrapper) {
        ((MediaSessionStub) this.f$0).lambda$setVideoSurfaceWithSize$56((Surface) this.f$3, this.f$1, this.f$2, null);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public ListenableFuture run(int i) {
        switch (this.$r8$classId) {
            case 0:
                return MediaSessionStub.lambda$getChildren$73((String) this.f$0, this.f$1, this.f$2, (MediaLibraryService$LibraryParams) this.f$3, null, null, i);
            default:
                return MediaSessionStub.lambda$getSearchResult$75((String) this.f$0, this.f$1, this.f$2, (MediaLibraryService$LibraryParams) this.f$3, null, null, i);
        }
    }
}
