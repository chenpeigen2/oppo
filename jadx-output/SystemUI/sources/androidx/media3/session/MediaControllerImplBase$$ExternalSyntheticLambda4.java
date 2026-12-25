package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.PlayerInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((MediaController) obj).release();
                break;
            case 1:
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) obj;
                MediaControllerImplBase.SessionServiceConnection sessionServiceConnection = mediaControllerImplBase.serviceConnection;
                if (sessionServiceConnection != null) {
                    mediaControllerImplBase.context.unbindService(sessionServiceConnection);
                    mediaControllerImplBase.serviceConnection = null;
                }
                mediaControllerImplBase.controllerStub.destroy();
                break;
            default:
                MediaControllerImplBase mediaControllerImplBase2 = (MediaControllerImplBase) obj;
                PlayerInfo playerInfo = mediaControllerImplBase2.pendingPlayerInfo;
                if (playerInfo != null) {
                    mediaControllerImplBase2.onPlayerInfoChanged(playerInfo, PlayerInfo.BundlingExclusions.NONE);
                    break;
                }
                break;
        }
    }
}
