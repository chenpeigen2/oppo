package com.android.systemui.volume;

import android.util.Slog;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogControllerImpl f$0;

    public /* synthetic */ VolumeDialogControllerImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
        switch (i) {
            case 0:
                volumeDialogControllerImpl.mVolumeLogger.onAudioSharingAvailabilityRequestedError("onSetStreamVolumeW", ((Throwable) obj).getMessage());
                break;
            case 1:
                volumeDialogControllerImpl.mVolumeLogger.onAudioSharingAvailabilityRequestedError("register()", ((Throwable) obj).getMessage());
                break;
            default:
                AudioSharingInteractor audioSharingInteractor = volumeDialogControllerImpl.mAudioSharingInteractor;
                JavaAdapter javaAdapter = volumeDialogControllerImpl.mJavaAdapter;
                if (((Boolean) obj).booleanValue()) {
                    Slog.d(VolumeDialogControllerImpl.TAG, "Start collect volume changes in audio sharing");
                    Flow volume = audioSharingInteractor.getVolume();
                    VolumeDialogControllerImpl$$ExternalSyntheticLambda9 volumeDialogControllerImpl$$ExternalSyntheticLambda9 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda9(0);
                    volumeDialogControllerImpl$$ExternalSyntheticLambda9.f$0 = volumeDialogControllerImpl;
                    VarHandle.storeStoreFence();
                    javaAdapter.alwaysCollectFlow(volume, volumeDialogControllerImpl$$ExternalSyntheticLambda9);
                    Flow flowIsInAudioSharing = audioSharingInteractor.isInAudioSharing();
                    VolumeDialogControllerImpl$$ExternalSyntheticLambda9 volumeDialogControllerImpl$$ExternalSyntheticLambda92 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda9(1);
                    volumeDialogControllerImpl$$ExternalSyntheticLambda92.f$0 = volumeDialogControllerImpl;
                    VarHandle.storeStoreFence();
                    javaAdapter.alwaysCollectFlow(flowIsInAudioSharing, volumeDialogControllerImpl$$ExternalSyntheticLambda92);
                    break;
                }
                break;
        }
        return null;
    }
}
