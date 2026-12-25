package com.oplus.systemui.qs.slider;

import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSBrightnessDialogController$seekBarChangeListener$1 implements COUIVerticalSeekBar.OnSeekBarChangeListener {
    public /* synthetic */ OplusQSBrightnessDialogController this$0;

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z) {
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        IBrightnessSliderController fromSliderController = this.this$0.getFromSliderController();
        if (fromSliderController != null) {
            fromSliderController.stopPhysicsMove();
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
    }
}
