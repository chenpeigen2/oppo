package com.oplus.systemui.keyguard.wallpaper.pictorial.tips;

import android.view.View;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout$$ExternalSyntheticLambda3;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialEntryView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PictorialEntryView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PictorialEntryView pictorialEntryView = this.f$0;
        int i = PictorialEntryView.$r8$clinit;
        KgdLogUtil.i("TipsView-PictorialEntryView", "clickEnterPreloadView");
        if (pictorialEntryView.getTranslationX() > 0.0f) {
            KgdLogUtil.i("TipsView-PictorialEntryView", "clickEnterPreloadView is Translation, return");
            return;
        }
        OnTipsListener onTipsListener = pictorialEntryView.mOnTipsListener;
        if (onTipsListener != null) {
            KeyguardSliderLayout keyguardSliderLayout = ((KeyguardSliderLayout$$ExternalSyntheticLambda3) onTipsListener).f$0;
            int i2 = KeyguardSliderLayout.$r8$clinit;
            keyguardSliderLayout.entryIcon(false);
        }
        pictorialEntryView.invalidate();
    }
}
