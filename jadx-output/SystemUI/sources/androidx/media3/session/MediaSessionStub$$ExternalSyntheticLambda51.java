package androidx.media3.session;

import androidx.media3.session.MediaSessionStub;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda51 implements MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ MediaLibraryService$LibraryParams f$1;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda51(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final ListenableFuture run(int i) {
        switch (this.$r8$classId) {
            case 0:
                return MediaSessionStub.lambda$subscribe$76(this.f$0, this.f$1, null, null, i);
            default:
                return MediaSessionStub.lambda$search$74(this.f$0, this.f$1, null, null, i);
        }
    }
}
