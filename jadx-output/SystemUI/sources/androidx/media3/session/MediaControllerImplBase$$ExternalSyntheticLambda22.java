package androidx.media3.session;

import android.os.Handler;
import androidx.collection.ArraySet;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda22 implements Runnable {
    public /* synthetic */ MediaControllerImplBase f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MediaControllerImplBase mediaControllerImplBase = this.f$0;
        int i = this.f$1;
        ArraySet arraySet = mediaControllerImplBase.pendingMaskingSequencedFutureNumbers;
        arraySet.remove(Integer.valueOf(i));
        mediaControllerImplBase.pendingCustomActionProgressListeners.delete(i);
        SessionToken sessionToken = mediaControllerImplBase.connectedToken;
        if (sessionToken == null || sessionToken.getInterfaceVersion() >= 5 || !arraySet.isEmpty()) {
            return;
        }
        Handler handler = mediaControllerImplBase.fallbackPlaybackInfoUpdateHandler;
        MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(2);
        mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase;
        VarHandle.storeStoreFence();
        handler.postDelayed(mediaControllerImplBase$$ExternalSyntheticLambda4, 500L);
    }
}
