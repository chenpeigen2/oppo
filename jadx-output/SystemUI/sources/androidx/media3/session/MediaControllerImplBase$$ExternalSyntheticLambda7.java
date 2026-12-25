package androidx.media3.session;

import android.view.Surface;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda7 implements MediaControllerImplBase.RemoteSessionTask {
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ Surface f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        MediaControllerImplBase mediaControllerImplBase = this.f$0;
        iMediaSession.setVideoSurfaceWithSize(mediaControllerImplBase.controllerStub, i, this.f$1, this.f$2, this.f$3);
    }
}
