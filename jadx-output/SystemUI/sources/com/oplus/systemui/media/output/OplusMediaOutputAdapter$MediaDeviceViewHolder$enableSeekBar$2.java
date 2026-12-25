package com.oplus.systemui.media.output;

import android.util.Log;
import android.view.View;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.media.output.OplusMediaOutputAdapter;
import com.oplus.systemui.media.output.data.OutputMediaVolumeController;
import com.oplus.systemui.qs.base.util.PrefUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$MediaDeviceViewHolder$enableSeekBar$2 implements View.OnClickListener {
    public /* synthetic */ MediaDevice $device;
    public /* synthetic */ OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 $volumeControl;
    public /* synthetic */ OplusMediaOutputAdapter.MediaDeviceViewHolder this$0;
    public /* synthetic */ OplusMediaOutputAdapter this$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        this.this$0.seekBar.stopPhysicsMove();
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$1;
        MediaDevice mediaDevice = this.$device;
        OplusMediaOutputAdapter.Companion companion = OplusMediaOutputAdapter.Companion;
        oplusMediaOutputAdapter.getClass();
        boolean z = OplusMediaOutputAdapter.getRole(mediaDevice) == 2;
        String str = z ? "outputLastQsMusicVolumeLevelSecondary" : "outputLastQsMusicVolumeLevelPrimary";
        OplusMediaOutputAdapter oplusMediaOutputAdapter2 = this.this$1;
        if ((z ? oplusMediaOutputAdapter2.lastVolumeLevelSecondary : oplusMediaOutputAdapter2.lastVolumeLevelPrimary) == 0 && this.$volumeControl.getVolume() == 0) {
            i = PrefUtil.getInt(this.this$0.context, str, 0);
        } else {
            OplusMediaOutputAdapter oplusMediaOutputAdapter3 = this.this$1;
            i = z ? oplusMediaOutputAdapter3.lastVolumeLevelSecondary : oplusMediaOutputAdapter3.lastVolumeLevelPrimary;
        }
        OplusMediaOutputAdapter oplusMediaOutputAdapter4 = this.this$1;
        OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 = this.$volumeControl;
        if (z) {
            oplusMediaOutputAdapter4.lastVolumeLevelSecondary = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.getVolume();
        } else {
            oplusMediaOutputAdapter4.lastVolumeLevelPrimary = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1.getVolume();
        }
        if (this.$volumeControl.getVolume() != 0) {
            PrefUtil.putInt(this.this$0.context, str, this.$volumeControl.getVolume());
        }
        OplusMediaOutputAdapter oplusMediaOutputAdapter5 = this.this$1;
        MediaDevice mediaDevice2 = this.$device;
        OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$12 = this.$volumeControl;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Media")) {
            String name = mediaDevice2.getName();
            oplusMediaOutputAdapter5.getClass();
            Log.d("SystemUi--Media", "OplusMediaOutputAdapter-->".concat(TimerSpan$$ExternalSyntheticOutline0.m(oplusMediaOutputAdapter5.lastVolumeLevelSecondary, oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$12.getVolume(), " volumeControl.volume：", "}", ConstraintSet$$ExternalSyntheticOutline0.m4621m(oplusMediaOutputAdapter5.lastVolumeLevelPrimary, "device:", OplusMediaOutputAdapter.replaceFullNameWithSecureChar(name), " lastVolumeLevelPrimary:", "  lastVolumeLevelSecondary:"))));
        }
        int volume = this.this$0.seekBar.getVolume();
        OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$13 = this.$volumeControl;
        MediaDevice mediaDevice3 = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$13.$device;
        OplusMediaOutputAdapter oplusMediaOutputAdapter6 = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$13.this$1;
        if (volume == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                String name2 = mediaDevice3.getName();
                oplusMediaOutputAdapter6.getClass();
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onUnmute device:", OplusMediaOutputAdapter.replaceFullNameWithSecureChar(name2), "OplusMediaOutputAdapter-->", "SystemUi--QuickSettings");
            }
            this.this$0.seekBar.setVolume(i);
            this.this$0.latestUpdateVolume = i;
            OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$14 = this.$volumeControl;
            oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$14.currentVolume = i;
            OutputMediaVolumeController outputMediaVolumeController = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$14.this$0.volumeControl;
            if (outputMediaVolumeController != null) {
                outputMediaVolumeController.flushPendingVolume(i);
            }
            OplusMediaOutputAdapter.MediaDeviceViewHolder.updateUnMutedVolumeIcon$default(this.this$0, this.$device);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            String name3 = mediaDevice3.getName();
            oplusMediaOutputAdapter6.getClass();
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onMute device:", OplusMediaOutputAdapter.replaceFullNameWithSecureChar(name3), "OplusMediaOutputAdapter-->", "SystemUi--QuickSettings");
        }
        this.this$0.seekBar.setVolume(0);
        this.this$0.latestUpdateVolume = 0;
        OplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$15 = this.$volumeControl;
        oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$15.currentVolume = 0;
        OutputMediaVolumeController outputMediaVolumeController2 = oplusMediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$seekBarVolumeControl$15.this$0.volumeControl;
        if (outputMediaVolumeController2 != null) {
            outputMediaVolumeController2.flushPendingVolume(0);
        }
        this.this$0.updateMutedVolumeIcon(this.$device);
    }
}
