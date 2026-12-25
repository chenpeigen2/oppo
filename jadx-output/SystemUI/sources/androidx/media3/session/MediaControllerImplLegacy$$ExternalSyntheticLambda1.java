package androidx.media3.session;

import android.os.Looper;
import androidx.media3.session.MediaController;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import com.google.common.base.Preconditions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplLegacy$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplLegacy f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControllerImplLegacy$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerImplLegacy mediaControllerImplLegacy = this.f$0;
                MediaControllerCompat mediaControllerCompat = new MediaControllerCompat(mediaControllerImplLegacy.context, (MediaSessionCompat.Token) this.f$1);
                mediaControllerImplLegacy.controllerCompat = mediaControllerCompat;
                mediaControllerCompat.registerCallback(mediaControllerImplLegacy.controllerCompatCallback, mediaControllerImplLegacy.getInstance().applicationHandler);
                break;
            default:
                MediaControllerImplLegacy mediaControllerImplLegacy2 = this.f$0;
                MediaController mediaControllerImplLegacy3 = mediaControllerImplLegacy2.getInstance();
                mediaControllerImplLegacy3.getClass();
                Preconditions.checkState(Looper.myLooper() == mediaControllerImplLegacy3.getApplicationLooper());
                MediaController.Listener listener = mediaControllerImplLegacy3.listener;
                mediaControllerImplLegacy2.getInstance();
                listener.getClass();
                MediaController.Listener.onSetCustomLayout();
                mediaControllerImplLegacy2.getInstance();
                mediaControllerImplLegacy2.getInstance();
                break;
        }
    }
}
