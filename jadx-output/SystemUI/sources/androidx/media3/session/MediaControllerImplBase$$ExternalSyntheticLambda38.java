package androidx.media3.session;

import android.os.RemoteException;
import androidx.media3.common.util.Log;
import com.google.common.util.concurrent.ImmediateFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda38 implements Runnable {
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ ImmediateFuture f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SessionResult sessionResult;
        MediaControllerImplBase mediaControllerImplBase = this.f$0;
        ImmediateFuture immediateFuture = this.f$1;
        int i = this.f$2;
        try {
            sessionResult = (SessionResult) immediateFuture.get();
            sessionResult.getClass();
        } catch (InterruptedException | ExecutionException e) {
            Log.w("MCImplBase", "Session operation failed", e);
            sessionResult = new SessionResult(-1);
        } catch (CancellationException e2) {
            Log.w("MCImplBase", "Session operation cancelled", e2);
            sessionResult = new SessionResult(1);
        }
        IMediaSession iMediaSession = mediaControllerImplBase.iSession;
        if (iMediaSession == null) {
            return;
        }
        try {
            iMediaSession.onControllerResult(mediaControllerImplBase.controllerStub, i, sessionResult.toBundle());
        } catch (RemoteException unused) {
            Log.w("MCImplBase", "Error in sending");
        }
    }
}
