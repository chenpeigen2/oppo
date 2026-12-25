package androidx.media3.session;

import com.google.common.util.concurrent.AbstractFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerHolder$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MediaControllerHolder f$0;
    public /* synthetic */ MediaController f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MediaControllerHolder mediaControllerHolder = this.f$0;
        MediaController mediaController = this.f$1;
        if (mediaControllerHolder.value instanceof AbstractFuture.Cancellation) {
            mediaController.release();
        }
    }
}
