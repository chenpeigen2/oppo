package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda13 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ SessionCommand f$1;
    public /* synthetic */ Bundle f$2;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerImplBase mediaControllerImplBase = this.f$0;
                SessionCommand sessionCommand = this.f$1;
                iMediaSession.onCustomCommand(mediaControllerImplBase.controllerStub, i, sessionCommand.toBundle(), this.f$2);
                break;
            default:
                MediaControllerImplBase mediaControllerImplBase2 = this.f$0;
                SessionCommand sessionCommand2 = this.f$1;
                iMediaSession.onCustomCommandWithProgressUpdate(mediaControllerImplBase2.controllerStub, i, sessionCommand2.toBundle(), this.f$2, false);
                break;
        }
    }
}
