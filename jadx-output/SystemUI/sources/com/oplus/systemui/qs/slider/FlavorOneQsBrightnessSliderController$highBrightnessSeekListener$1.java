package com.oplus.systemui.qs.slider;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.systemui.qs.base.seek.ClipBrightnessView;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.widget.BrightnessHighPowerConsumptionTextView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlavorOneQsBrightnessSliderController$highBrightnessSeekListener$1 implements COUIVerticalSeekBar.OnSeekBarChangeListener {
    public int lastProgress;
    public /* synthetic */ FlavorOneQsBrightnessSliderController this$0;

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z) {
        BrightnessHighPowerConsumptionTextView brightnessHighPowerConsumptionTextView;
        FlavorOneQsBrightnessSliderController flavorOneQsBrightnessSliderController = this.this$0;
        boolean zIsHighBrightness = flavorOneQsBrightnessSliderController.brightnessControllerEx.isHighBrightness(i);
        if ((z || flavorOneQsBrightnessSliderController.getMIsMirror()) && (brightnessHighPowerConsumptionTextView = flavorOneQsBrightnessSliderController.brightnessHighPowerConsumptionTextView) != null) {
            brightnessHighPowerConsumptionTextView.updateText(zIsHighBrightness && i >= this.lastProgress);
        }
        ClipBrightnessView brightnessIcon = flavorOneQsBrightnessSliderController.getBrightnessIcon();
        if (brightnessIcon != null) {
            brightnessIcon.updateHighBrightnessState(zIsHighBrightness);
        }
        this.lastProgress = i;
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        FlavorOneQsBrightnessSliderController flavorOneQsBrightnessSliderController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(((OplusQsBaseToggleSliderLayout) flavorOneQsBrightnessSliderController.mView).getProgress(), "onStartTrackingTouch,last progress=", "FlavorOneQsBrightnessSliderController-->", "SystemUi--QuickSettings");
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        FlavorOneQsBrightnessSliderController flavorOneQsBrightnessSliderController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(((OplusQsBaseToggleSliderLayout) flavorOneQsBrightnessSliderController.mView).getProgress(), "onStopTrackingTouch, final progress=", "FlavorOneQsBrightnessSliderController-->", "SystemUi--QuickSettings");
        }
        BrightnessHighPowerConsumptionTextView brightnessHighPowerConsumptionTextView = flavorOneQsBrightnessSliderController.brightnessHighPowerConsumptionTextView;
        if (brightnessHighPowerConsumptionTextView != null) {
            brightnessHighPowerConsumptionTextView.updateText(false);
        }
    }
}
