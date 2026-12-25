package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda2 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplBase f$0;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        int i2 = this.$r8$classId;
        MediaControllerImplBase mediaControllerImplBase = this.f$0;
        switch (i2) {
            case 0:
                iMediaSession.seekToPreviousMediaItem(mediaControllerImplBase.controllerStub, i);
                break;
            case 1:
                iMediaSession.seekToDefaultPosition(mediaControllerImplBase.controllerStub, i);
                break;
            case 2:
                iMediaSession.seekToPrevious(mediaControllerImplBase.controllerStub, i);
                break;
            case 3:
                iMediaSession.seekBack(mediaControllerImplBase.controllerStub, i);
                break;
            case 4:
                iMediaSession.pause(mediaControllerImplBase.controllerStub, i);
                break;
            case 5:
                iMediaSession.play(mediaControllerImplBase.controllerStub, i);
                break;
            case 6:
                iMediaSession.stop(mediaControllerImplBase.controllerStub, i);
                break;
            case 7:
                iMediaSession.prepare(mediaControllerImplBase.controllerStub, i);
                break;
            case 8:
                SessionToken sessionToken = mediaControllerImplBase.connectedToken;
                sessionToken.getClass();
                int interfaceVersion = sessionToken.getInterfaceVersion();
                MediaControllerStub mediaControllerStub = mediaControllerImplBase.controllerStub;
                if (interfaceVersion < 6) {
                    iMediaSession.setVolume(mediaControllerStub, i, 0.0f);
                    break;
                } else {
                    iMediaSession.mute(mediaControllerStub, i);
                    break;
                }
            case 9:
                iMediaSession.seekToNextMediaItem(mediaControllerImplBase.controllerStub, i);
                break;
            case 10:
                iMediaSession.seekToNext(mediaControllerImplBase.controllerStub, i);
                break;
            default:
                iMediaSession.seekForward(mediaControllerImplBase.controllerStub, i);
                break;
        }
    }
}
