package com.android.systemui.volume;

import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumeUI$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeUI f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VolumeUI volumeUI = this.f$0;
        switch (i) {
            case 0:
                volumeUI.mVolumeLogger.onAudioSharingAvailabilityRequestedError("start()", ((Throwable) obj).getMessage());
                break;
            default:
                boolean z = VolumeUI.LOGD;
                if (((Boolean) obj).booleanValue()) {
                    ((AudioSharingInteractorImpl) volumeUI.mAudioSharingInteractor).handlePrimaryGroupChange();
                    break;
                }
                break;
        }
        return null;
    }
}
