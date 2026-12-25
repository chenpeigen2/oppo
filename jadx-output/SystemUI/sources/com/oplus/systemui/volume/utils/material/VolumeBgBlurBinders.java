package com.oplus.systemui.volume.utils.material;

import android.view.View;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.view.OplusVolumeRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeBgBlurBinders {
    private final VolumePlatformBlurHostHelper helper;

    public VolumeBgBlurBinders(VolumePlatformBlurHostHelper volumePlatformBlurHostHelper) {
        this.helper = volumePlatformBlurHostHelper;
    }

    public final void bindAccessoryBg(View view, View view2) {
        if (view2.getVisibility() != 0) {
            return;
        }
        this.helper.bindSideAccessory(view, view2);
    }

    public final void bindSeekBarIfNeeded(OplusVolumeSeekBar oplusVolumeSeekBar, View view, int i) {
        this.helper.assignVolumeBarBackground(view, oplusVolumeSeekBar, i);
    }

    public final void bindSettingsBtnBg(View view, View view2) {
        if (view2 != null && view2.getVisibility() == 0) {
            this.helper.assignSettingsButtonBackground(view, false);
        }
    }

    public final void bindVolumeBarBg(View view, OplusVolumeRow oplusVolumeRow) {
        OplusVolumeSeekBar slider = oplusVolumeRow.getSlider();
        if (slider == null) {
            return;
        }
        this.helper.assignVolumeBarBackground(view, slider, oplusVolumeRow.getStream());
    }

    public final void bindVolumePanelBg(View view) {
        this.helper.initPanelOnAttach(view);
    }
}
