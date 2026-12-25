package androidx.media3.session;

import android.app.Service;
import android.os.Bundle;
import android.os.Handler;
import androidx.media3.common.util.Log;
import androidx.media3.session.IMediaSessionService;
import androidx.media3.session.legacy.MediaSessionManager$RemoteUserInfo;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MediaSessionService extends Service {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MediaSessionServiceStub extends IMediaSessionService.Stub {
        private final Handler handler;
        private final Set<IMediaController> pendingControllers;
        private final WeakReference<MediaSessionService> serviceReference;

        public MediaSessionServiceStub(MediaSessionService mediaSessionService) {
            this.serviceReference = new WeakReference<>(mediaSessionService);
            throw null;
        }

        private /* synthetic */ void lambda$connect$0(IMediaController iMediaController, MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo, ConnectionRequest connectionRequest, boolean z) {
            this.pendingControllers.remove(iMediaController);
            try {
                if (this.serviceReference.get() == null) {
                } else {
                    throw new ClassCastException();
                }
            } catch (Exception e) {
                Log.w("MSessionService", "Failed to add a session to session service", e);
            } finally {
                SessionUtil.disconnectIMediaController(iMediaController);
            }
        }

        @Override // androidx.media3.session.IMediaSessionService
        public void connect(IMediaController iMediaController, Bundle bundle) {
            if (iMediaController == null || bundle == null) {
                SessionUtil.disconnectIMediaController(iMediaController);
                return;
            }
            try {
                ConnectionRequest.fromBundle(bundle);
                if (this.serviceReference.get() == null) {
                    SessionUtil.disconnectIMediaController(iMediaController);
                } else {
                    Status$$ExternalSyntheticBUOutline0.m();
                }
            } catch (RuntimeException e) {
                Log.w("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e);
                SessionUtil.disconnectIMediaController(iMediaController);
            }
        }

        public void release() {
            this.serviceReference.clear();
            this.handler.removeCallbacksAndMessages(null);
            Iterator<IMediaController> it = this.pendingControllers.iterator();
            while (it.hasNext()) {
                SessionUtil.disconnectIMediaController(it.next());
            }
            this.pendingControllers.clear();
        }
    }
}
