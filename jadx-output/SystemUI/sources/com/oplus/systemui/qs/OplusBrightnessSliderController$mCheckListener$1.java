package com.oplus.systemui.qs;

import android.content.res.Resources;
import android.widget.CompoundButton;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.oplus.systemui.qs.widget.OplusToggleSliderView;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessSliderController$mCheckListener$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ OplusBrightnessSliderController this$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws Resources.NotFoundException {
        OplusBrightnessSliderController oplusBrightnessSliderController = this.this$0;
        if (oplusBrightnessSliderController.mCheckChangeFromInner || oplusBrightnessSliderController.mListener == null) {
            return;
        }
        ((OplusToggleSliderView) this.this$0.mView).updateToggleBackground(z, true);
        ToggleSlider toggleSlider = this.this$0.mMirror;
        IBrightnessSliderController iBrightnessSliderController = toggleSlider instanceof IBrightnessSliderController ? (IBrightnessSliderController) toggleSlider : null;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.setAutoBrightness(z);
        }
        ToggleSlider.Listener listener = this.this$0.mListener;
        if (listener != null) {
            ((BrightnessController) listener).onAutoChanged(z);
        }
        QsStatisticUtil.collectBrightnessAutoTypeEvent(this.this$0.getContext(), "brightness_auto_click", z ? "open" : KeyBaseController.VALUE_START_RESULT_CLOSE, ((Boolean) this.this$0.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue());
    }
}
