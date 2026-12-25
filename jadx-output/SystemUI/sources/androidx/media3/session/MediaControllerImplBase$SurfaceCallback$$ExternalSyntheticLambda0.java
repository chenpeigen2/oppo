package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplBase.SurfaceCallback f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerImplBase.SurfaceCallback surfaceCallback = this.f$0;
                iMediaSession.onSurfaceSizeChanged(surfaceCallback.this$0.controllerStub, i, this.f$1, this.f$2);
                break;
            default:
                MediaControllerImplBase.SurfaceCallback surfaceCallback2 = this.f$0;
                iMediaSession.onSurfaceSizeChanged(surfaceCallback2.this$0.controllerStub, i, this.f$1, this.f$2);
                break;
        }
    }
}
