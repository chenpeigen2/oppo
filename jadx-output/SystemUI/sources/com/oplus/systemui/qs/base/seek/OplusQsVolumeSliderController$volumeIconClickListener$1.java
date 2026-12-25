package com.oplus.systemui.qs.base.seek;

import android.view.View;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.util.PrefUtil;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsVolumeSliderController$volumeIconClickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQsVolumeSliderController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusQsVerticalSeekBar slider;
        int iIntValue = ((Number) this.this$0.musicVolumeLevel.get()).intValue();
        int iIntValue2 = ((Number) this.this$0.musicMinVolumeLevel.get()).intValue();
        LogUtil.i$default(LogUtil.TAG_QS, this.this$0.getTag(), TextFieldBuffer$$ExternalSyntheticOutline0.m(iIntValue, iIntValue2, "onVolumeIconClick: volumeLevel=", ", minVolumeLevel="), null, 8);
        SeparateQSStatisicUtil.collectQsPanelActionClick(this.this$0.getContext(), "volume", "click");
        if (iIntValue == iIntValue2) {
            this.this$0.getVolumeController().setMusicVolumeLevel(PrefUtil.getInt(this.this$0.userContextProvider.getCurrentUserContext(), OplusQsVolumeSliderController.PREF_KEY_LAST_MUSIC_VOLUME_LEVEL, 1));
        } else if (iIntValue > iIntValue2) {
            PrefUtil.putInt(this.this$0.userContextProvider.getCurrentUserContext(), OplusQsVolumeSliderController.PREF_KEY_LAST_MUSIC_VOLUME_LEVEL, iIntValue);
            this.this$0.getVolumeController().setMusicVolumeLevel(iIntValue2);
        }
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.this$0;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsVolumeSliderController.mView;
        if (oplusQsBaseToggleSliderLayout != null && (slider = oplusQsBaseToggleSliderLayout.getSlider()) != null) {
            slider.stopPhysicsMove();
        }
        oplusQsVolumeSliderController.setAllowProgressUpdate(0L);
    }
}
