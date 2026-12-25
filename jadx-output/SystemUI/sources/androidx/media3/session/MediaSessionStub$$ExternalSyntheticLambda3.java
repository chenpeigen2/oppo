package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(PlayerWrapper playerWrapper) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        switch (i) {
            case 0:
                MediaSessionStub.lambda$decreaseDeviceVolumeWithFlags$64(i2, null);
                break;
            case 1:
                MediaSessionStub.lambda$increaseDeviceVolumeWithFlags$62(i2, null);
                break;
            case 2:
                MediaSessionStub.lambda$setRepeatMode$53(i2, null);
                break;
            default:
                MediaSessionStub.lambda$setDeviceVolume$59(i2, null);
                break;
        }
    }
}
