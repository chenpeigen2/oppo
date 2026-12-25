package androidx.media3.session;

import android.os.Handler;
import com.google.common.util.concurrent.AbstractFuture;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaControllerHolder extends AbstractFuture {
    public boolean accepted;
    public MediaController controller;
    public Handler handler;

    public void setController(MediaController mediaController) {
        this.controller = mediaController;
        if (mediaController != null && this.accepted) {
            set(mediaController);
        }
        MediaControllerHolder$$ExternalSyntheticLambda0 mediaControllerHolder$$ExternalSyntheticLambda0 = new MediaControllerHolder$$ExternalSyntheticLambda0();
        mediaControllerHolder$$ExternalSyntheticLambda0.f$0 = this;
        mediaControllerHolder$$ExternalSyntheticLambda0.f$1 = mediaController;
        VarHandle.storeStoreFence();
        MediaControllerHolder$$ExternalSyntheticLambda1 mediaControllerHolder$$ExternalSyntheticLambda1 = new MediaControllerHolder$$ExternalSyntheticLambda1();
        mediaControllerHolder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        addListener(mediaControllerHolder$$ExternalSyntheticLambda1, mediaControllerHolder$$ExternalSyntheticLambda0);
    }
}
