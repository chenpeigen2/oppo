package com.oplus.systemui.media.qsdetail;

import android.view.View;
import android.widget.FrameLayout;
import com.android.settingslib.media.MediaDevice;
import com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusExpMediaOutputAdapterLegacy.this.getMController().tryToLaunchInAppRoutingIntent(((MediaDevice) this.f$1).getId(), view);
                break;
            default:
                OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.f$0;
                OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl seekBarVolumeControl = (OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl) this.f$1;
                OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar = mediaDeviceViewHolderLegacy.mSeekBar;
                if (seekBarVolumeControl.getVolume() != 0) {
                    seekBarVolumeControl.onMute();
                    oplusExpMediaOutputSeekbar.setProgress(oplusExpMediaOutputSeekbar.getMin());
                    seekBarVolumeControl.setVolume(0);
                    mediaDeviceViewHolderLegacy.updateMutedVolumeIcon(null);
                    if (oplusExpMediaOutputSeekbar.getLayoutDirection() != 1) {
                        FrameLayout frameLayout = mediaDeviceViewHolderLegacy.mIconAreaLayout;
                        OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8(1);
                        oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8.f$0 = mediaDeviceViewHolderLegacy;
                        VarHandle.storeStoreFence();
                        frameLayout.setOnTouchListener(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8);
                        break;
                    }
                } else {
                    seekBarVolumeControl.onUnmute();
                    oplusExpMediaOutputSeekbar.setVolume(2);
                    seekBarVolumeControl.setVolume(2);
                    mediaDeviceViewHolderLegacy.updateUnmutedVolumeIcon(null);
                    if (oplusExpMediaOutputSeekbar.getLayoutDirection() != 1) {
                        mediaDeviceViewHolderLegacy.mIconAreaLayout.setOnTouchListener(new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda3(1));
                        break;
                    }
                }
                break;
        }
    }
}
