package com.android.systemui.volume;

import androidx.lifecycle.Observer;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.util.RingerModeLiveData;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Observer f$0;
    public /* synthetic */ Integer f$1;

    public /* synthetic */ VolumeDialogControllerImpl$RingerModeObservers$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1 anonymousClass1 = (VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1) this.f$0;
                Integer num = this.f$1;
                int iIntValue = num.intValue();
                VolumeDialogControllerImpl.RingerModeObservers ringerModeObservers = anonymousClass1.this$1;
                RingerModeLiveData ringerModeLiveData = ringerModeObservers.mRingerMode;
                VolumeDialogControllerImpl volumeDialogControllerImpl = ringerModeObservers.this$0;
                VolumeDialogController.State state = volumeDialogControllerImpl.mState;
                if (ringerModeLiveData.getInitialSticky()) {
                    state.ringerModeExternal = iIntValue;
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, "onChange ringer_mode rm=".concat(Util.ringerModeToString(iIntValue)));
                }
                String str = VolumeDialogControllerImpl.TAG;
                if (iIntValue != state.ringerModeExternal) {
                    state.ringerModeExternal = iIntValue;
                    Events.writeEvent(12, num);
                    volumeDialogControllerImpl.mCallbacks.onStateChanged(state);
                    break;
                }
                break;
            default:
                VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1 anonymousClass12 = (VolumeDialogControllerImpl.RingerModeObservers.AnonymousClass1) this.f$0;
                int iIntValue2 = this.f$1.intValue();
                VolumeDialogControllerImpl.RingerModeObservers ringerModeObservers2 = anonymousClass12.this$1;
                RingerModeLiveData ringerModeLiveData2 = ringerModeObservers2.mRingerModeInternal;
                VolumeDialogControllerImpl volumeDialogControllerImpl2 = ringerModeObservers2.this$0;
                VolumeDialogControllerImpl.C c = volumeDialogControllerImpl2.mCallbacks;
                VolumeDialogController.State state2 = volumeDialogControllerImpl2.mState;
                if (ringerModeLiveData2.getInitialSticky()) {
                    state2.ringerModeInternal = iIntValue2;
                    c.onInitStateChange(state2, volumeDialogControllerImpl2.mAudio);
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, "onChange internal_ringer_mode rm=".concat(Util.ringerModeToString(iIntValue2)));
                }
                String str2 = VolumeDialogControllerImpl.TAG;
                if (volumeDialogControllerImpl2.updateRingerModeInternalW(iIntValue2)) {
                    if (LogUtil.getNormalDebug()) {
                        ClipboardOverlayView$$ExternalSyntheticOutline0.m(state2.ringerModeInternal, LogUtil.TAG_VOLUME, VolumeDialogControllerImpl.TAG, new StringBuilder("updateRingerModeInternalW ringerModeInternal:"));
                    }
                    c.onStateChanged(state2);
                    break;
                }
                break;
        }
    }
}
