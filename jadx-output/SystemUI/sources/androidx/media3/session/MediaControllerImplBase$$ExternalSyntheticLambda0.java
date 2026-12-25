package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda0 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerImplBase mediaControllerImplBase = this.f$0;
                iMediaSession.seekToDefaultPositionWithMediaItemIndex(mediaControllerImplBase.controllerStub, i, this.f$1);
                break;
            case 1:
                MediaControllerImplBase mediaControllerImplBase2 = this.f$0;
                iMediaSession.setRepeatMode(mediaControllerImplBase2.controllerStub, i, this.f$1);
                break;
            default:
                MediaControllerImplBase mediaControllerImplBase3 = this.f$0;
                iMediaSession.setDeviceVolume(mediaControllerImplBase3.controllerStub, i, this.f$1);
                break;
        }
    }
}
