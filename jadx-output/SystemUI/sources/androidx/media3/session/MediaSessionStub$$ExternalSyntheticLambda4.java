package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSessionStub;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda4 implements Consumer, MediaSessionStub.ControllerPlayerTask, MediaSessionStub.MediaItemPlayerTask, MediaSessionStub.MediaItemsWithStartPositionPlayerTask {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(PlayerWrapper playerWrapper) {
        switch (this.$r8$classId) {
            case 0:
                MediaSessionStub.lambda$decreaseDeviceVolume$63(null);
                return;
            case 1:
                MediaSessionStub.lambda$increaseDeviceVolume$61(null);
                return;
            case 2:
                MediaSessionStub.lambda$seekToDefaultPosition$20(null);
                return;
            default:
                playerWrapper.getClass();
                throw new ClassCastException();
        }
    }
}
