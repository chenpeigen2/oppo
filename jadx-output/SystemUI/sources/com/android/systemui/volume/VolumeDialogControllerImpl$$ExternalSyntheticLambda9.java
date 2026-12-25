package com.android.systemui.volume;

import android.util.Slog;
import com.android.systemui.R;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                AudioSharingInteractor audioSharingInteractor = volumeDialogControllerImpl.mAudioSharingInteractor;
                VolumeDialogControllerImpl.C c = volumeDialogControllerImpl.mCallbacks;
                String str = VolumeDialogControllerImpl.TAG;
                VolumeDialogController.State state = volumeDialogControllerImpl.mState;
                if (num != null) {
                    if (!state.states.contains(99)) {
                        VolumeDialogController.StreamState streamStateStreamStateW = volumeDialogControllerImpl.streamStateW(99);
                        streamStateStreamStateW.dynamic = true;
                        streamStateStreamStateW.levelMin = audioSharingInteractor.getVolumeMin();
                        streamStateStreamStateW.levelMax = audioSharingInteractor.getVolumeMax();
                        streamStateStreamStateW.routedToBluetooth = true;
                        if (streamStateStreamStateW.level != num.intValue()) {
                            streamStateStreamStateW.level = num.intValue();
                        }
                        String string = volumeDialogControllerImpl.mContext.getString(R.string.volume_dialog_guest_device_volume_description);
                        if (!Objects.equals(streamStateStreamStateW.remoteLabel, string)) {
                            streamStateStreamStateW.name = -1;
                            streamStateStreamStateW.remoteLabel = string;
                        }
                        Slog.d(str, "updateState, new audio sharing stream volume = " + num);
                        c.onStateChanged(state);
                        break;
                    } else {
                        VolumeDialogController.StreamState streamState = state.states.get(99);
                        if (streamState.level != num.intValue()) {
                            streamState.level = num.intValue();
                            Slog.d(str, "updateState, audio sharing stream volume = " + num);
                            c.onStateChanged(state);
                            break;
                        }
                    }
                } else if (state.states.contains(99)) {
                    state.states.remove(99);
                    Slog.d(str, "Remove audio sharing stream");
                    c.onStateChanged(state);
                    break;
                }
                break;
            default:
                String str2 = VolumeDialogControllerImpl.TAG;
                volumeDialogControllerImpl.getClass();
                volumeDialogControllerImpl.mInAudioSharing = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
