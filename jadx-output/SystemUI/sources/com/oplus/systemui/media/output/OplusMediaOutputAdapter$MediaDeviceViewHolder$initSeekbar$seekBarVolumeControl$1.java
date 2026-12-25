package com.oplus.systemui.media.output;

import com.android.settingslib.media.MediaDevice;
import com.oplus.systemui.media.output.OplusMediaOutputAdapter;
import com.oplus.systemui.media.output.data.OutputMediaVolumeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 implements OplusMediaOutputAdapter.SeekBarVolumeControl {
    public /* synthetic */ MediaDevice $device;
    public int currentVolume;
    public /* synthetic */ OplusMediaOutputAdapter.MediaDeviceViewHolder this$0;
    public /* synthetic */ OplusMediaOutputAdapter this$1;

    @Override // com.oplus.systemui.media.output.OplusMediaOutputAdapter.SeekBarVolumeControl
    public int getVolume() {
        return this.currentVolume;
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputAdapter.SeekBarVolumeControl
    public void setVolume(int i) {
        if (this.currentVolume != i) {
            this.currentVolume = i;
            OutputMediaVolumeController outputMediaVolumeController = this.this$0.volumeControl;
            if (outputMediaVolumeController != null) {
                outputMediaVolumeController.sendUpdateMediaVolumeMsg(i);
            }
        }
    }
}
