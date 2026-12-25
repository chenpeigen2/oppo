package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda15 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ float f$1;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerImplBase mediaControllerImplBase = this.f$0;
                iMediaSession.setPlaybackSpeed(mediaControllerImplBase.controllerStub, i, this.f$1);
                break;
            case 1:
                MediaControllerImplBase mediaControllerImplBase2 = this.f$0;
                iMediaSession.setVolume(mediaControllerImplBase2.controllerStub, i, this.f$1);
                break;
            default:
                MediaControllerImplBase mediaControllerImplBase3 = this.f$0;
                float f = this.f$1;
                SessionToken sessionToken = mediaControllerImplBase3.connectedToken;
                sessionToken.getClass();
                int interfaceVersion = sessionToken.getInterfaceVersion();
                MediaControllerStub mediaControllerStub = mediaControllerImplBase3.controllerStub;
                if (interfaceVersion < 6) {
                    iMediaSession.setVolume(mediaControllerStub, i, f);
                    break;
                } else {
                    iMediaSession.unmute(mediaControllerStub, i);
                    break;
                }
        }
    }
}
