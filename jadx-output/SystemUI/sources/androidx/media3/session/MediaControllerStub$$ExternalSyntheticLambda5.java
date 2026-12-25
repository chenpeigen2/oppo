package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.PlayerInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerStub$$ExternalSyntheticLambda5 implements MediaControllerStub.ControllerTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControllerStub$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerStub.lambda$onAvailableCommandsChangedFromSession$6((SessionCommands) this.f$0, (Player.Commands) this.f$1, mediaControllerImplBase);
                return;
            case 1:
                mediaControllerImplBase.onPlayerInfoChanged((PlayerInfo) this.f$0, (PlayerInfo.BundlingExclusions) this.f$1);
                return;
            default:
                throw new ClassCastException();
        }
    }
}
