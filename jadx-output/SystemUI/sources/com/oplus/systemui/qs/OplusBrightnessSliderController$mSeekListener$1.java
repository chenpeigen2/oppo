package com.oplus.systemui.qs;

import android.view.View;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.systemui.qs.widget.OplusToggleSliderView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessSliderController$mSeekListener$1 implements COUISeekBar.OnSeekBarChangeListener {
    public /* synthetic */ OplusBrightnessSliderController this$0;

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        OplusBrightnessSliderController oplusBrightnessSliderController = this.this$0;
        ToggleSlider.Listener listener = oplusBrightnessSliderController.mListener;
        if (listener != null) {
            ((BrightnessController) listener).onChanged(i, oplusBrightnessSliderController.mTracking, false);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        OplusBrightnessSliderController oplusBrightnessSliderController = this.this$0;
        oplusBrightnessSliderController.mTracking = true;
        ToggleSlider.Listener listener = oplusBrightnessSliderController.mListener;
        if (listener != null) {
            ((BrightnessController) listener).onChanged(oplusBrightnessSliderController.getValue(), true, false);
        }
        MirrorController mirrorController = oplusBrightnessSliderController.mMirrorController;
        if (mirrorController != null) {
            mirrorController.showMirror();
        }
        MirrorController mirrorController2 = oplusBrightnessSliderController.mMirrorController;
        if (mirrorController2 != null) {
            mirrorController2.setLocationAndSize((View) ((OplusToggleSliderView) oplusBrightnessSliderController.mView).getParent());
        }
        oplusBrightnessSliderController.mStartBrightnessValue = String.valueOf(oplusBrightnessSliderController.getValue());
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        OplusBrightnessSliderController oplusBrightnessSliderController = this.this$0;
        if (oplusBrightnessSliderController.mTracking) {
            oplusBrightnessSliderController.mTracking = false;
            ToggleSlider.Listener listener = oplusBrightnessSliderController.mListener;
            if (listener != null) {
                ((BrightnessController) listener).onChanged(oplusBrightnessSliderController.getValue(), false, true);
            }
            MirrorController mirrorController = oplusBrightnessSliderController.mMirrorController;
            if (mirrorController != null) {
                mirrorController.hideMirror();
            }
        }
    }
}
