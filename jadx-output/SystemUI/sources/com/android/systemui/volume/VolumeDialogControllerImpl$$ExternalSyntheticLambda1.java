package com.android.systemui.volume;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogControllerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
                int i = this.f$1;
                volumeDialogControllerImpl.mVolumeLogger.onAudioSharingAvailabilityRequestedError("updateActiveStreamW", ((Throwable) obj).getMessage());
                volumeDialogControllerImpl.forceVolumeControlStreamW(i, false);
                break;
            case 1:
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = this.f$0;
                int i2 = this.f$1;
                String str = VolumeDialogControllerImpl.TAG;
                volumeDialogControllerImpl2.forceVolumeControlStreamW(i2, ((Boolean) obj).booleanValue());
                break;
            default:
                VolumeDialogControllerImpl volumeDialogControllerImpl3 = this.f$0;
                int i3 = this.f$1;
                String str2 = VolumeDialogControllerImpl.TAG;
                if (((Boolean) obj).booleanValue()) {
                    volumeDialogControllerImpl3.mAudioSharingInteractor.setStreamVolume(i3);
                    break;
                }
                break;
        }
        return null;
    }
}
