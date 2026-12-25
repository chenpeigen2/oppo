package androidx.media3.session;

import android.os.IBinder;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda19 implements IBinder.DeathRecipient {
    public /* synthetic */ MediaControllerImplBase f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        MediaControllerImplBase mediaControllerImplBase = this.f$0;
        MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
        MediaController mediaControllerImplBase3 = mediaControllerImplBase.getInstance();
        Objects.requireNonNull(mediaControllerImplBase3);
        MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(0);
        mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase3;
        VarHandle.storeStoreFence();
        mediaControllerImplBase2.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda4);
    }
}
