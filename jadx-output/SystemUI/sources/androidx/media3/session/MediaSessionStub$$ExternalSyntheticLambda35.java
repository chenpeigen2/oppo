package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda35 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda35(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(PlayerWrapper playerWrapper) {
        switch (this.$r8$classId) {
            case 0:
                MediaSessionStub.lambda$setDeviceVolumeWithFlags$60(this.f$0, this.f$1, null);
                break;
            default:
                MediaSessionStub.lambda$moveMediaItem$47(this.f$0, this.f$1, null);
                break;
        }
    }
}
