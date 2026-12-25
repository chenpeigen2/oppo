package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaSession$ControllerInfo f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.common.util.Consumer
    public final void accept(PlayerWrapper playerWrapper) {
        int i = this.$r8$classId;
        int i2 = this.f$1;
        switch (i) {
            case 0:
                MediaSessionStub.lambda$sendLibraryResultWhenReady$10(null, i2, null);
                break;
            default:
                MediaSessionStub.lambda$sendSessionResultWhenReady$2(null, null, i2, null);
                break;
        }
    }
}
