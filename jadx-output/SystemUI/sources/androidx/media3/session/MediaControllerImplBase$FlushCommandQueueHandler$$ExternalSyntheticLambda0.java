package androidx.media3.session;

import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import androidx.media3.common.util.Log;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$FlushCommandQueueHandler$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ MediaControllerImplBase.FlushCommandQueueHandler f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        MediaControllerImplBase.FlushCommandQueueHandler flushCommandQueueHandler = this.f$0;
        if (message.what == 1) {
            try {
                MediaControllerImplBase mediaControllerImplBase = flushCommandQueueHandler.this$0;
                mediaControllerImplBase.iSession.flushCommandQueue(mediaControllerImplBase.controllerStub);
            } catch (RemoteException unused) {
                Log.w("MCImplBase", "Error in sending flushCommandQueue");
            }
        }
        return true;
    }
}
