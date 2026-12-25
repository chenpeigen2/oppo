package androidx.media3.session;

import android.app.PendingIntent;
import androidx.media3.session.MediaControllerStub;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerStub$$ExternalSyntheticLambda1 implements MediaControllerStub.ControllerTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControllerStub$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerStub.lambda$onSetMediaButtonPreferences$5(this.f$0, (ImmutableList) this.f$1, mediaControllerImplBase);
                break;
            case 1:
                MediaControllerStub.lambda$onSetCustomLayout$3(this.f$0, (List) this.f$1, mediaControllerImplBase);
                break;
            case 2:
                MediaControllerStub.lambda$onError$14(this.f$0, (SessionError) this.f$1, mediaControllerImplBase);
                break;
            default:
                MediaControllerStub.lambda$onSessionActivityChanged$10(this.f$0, (PendingIntent) this.f$1, mediaControllerImplBase);
                break;
        }
    }
}
