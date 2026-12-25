package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda6 implements MediaControllerImplBase.RemoteSessionTask {
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ long f$1;

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        MediaControllerImplBase mediaControllerImplBase = this.f$0;
        iMediaSession.seekTo(mediaControllerImplBase.controllerStub, i, this.f$1);
    }
}
