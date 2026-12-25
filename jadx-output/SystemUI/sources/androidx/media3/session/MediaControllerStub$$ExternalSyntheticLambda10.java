package androidx.media3.session;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.media3.common.Player;
import androidx.media3.session.MediaControllerStub;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerStub$$ExternalSyntheticLambda10 implements MediaControllerStub.ControllerTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControllerStub$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) throws RemoteException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                MediaControllerStub.lambda$onExtrasChanged$13((Bundle) obj, mediaControllerImplBase);
                break;
            case 1:
                MediaControllerStub.lambda$onConnected$0((ConnectionState) obj, mediaControllerImplBase);
                break;
            case 2:
                MediaControllerStub.lambda$onPeriodicSessionPositionInfoChanged$11((SessionPositionInfo) obj, mediaControllerImplBase);
                break;
            default:
                MediaControllerStub.lambda$onAvailableCommandsChangedFromPlayer$7((Player.Commands) obj, mediaControllerImplBase);
                break;
        }
    }
}
