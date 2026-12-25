package com.oplus.systemui.qs.slider;

import android.util.Log;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.qs.brightness.MirrorController;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQsBrightnessSliderController$layoutChangedListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ OplusQsBrightnessSliderController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        MirrorController mirrorController = this.this$0.mMirrorController;
        OplusQsBrightnessSliderMirrorController oplusQsBrightnessSliderMirrorController = mirrorController instanceof OplusQsBrightnessSliderMirrorController ? (OplusQsBrightnessSliderMirrorController) mirrorController : null;
        if (oplusQsBrightnessSliderMirrorController != null) {
            int measuredWidth = ((OplusQsBaseToggleSliderLayout) this.this$0.mView).getMeasuredWidth();
            int measuredHeight = ((OplusQsBaseToggleSliderLayout) this.this$0.mView).getMeasuredHeight();
            oplusQsBrightnessSliderMirrorController.originalWidth = measuredWidth;
            oplusQsBrightnessSliderMirrorController.originalHeight = measuredHeight;
            oplusQsBrightnessSliderMirrorController.updateResources();
        }
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.this$0;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsBrightnessSliderController.mView;
        int value = oplusQsBrightnessSliderController.getValue();
        OplusQsBaseToggleSliderLayout.Companion companion = OplusQsBaseToggleSliderLayout.Companion;
        oplusQsBrightnessSliderController.distanceFromBottom = oplusQsBaseToggleSliderLayout.getDistanceFromBottom(value, -1);
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController2 = this.this$0;
        String str = oplusQsBrightnessSliderController2.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            OplusQsVerticalSeekBar slider = ((OplusQsBaseToggleSliderLayout) oplusQsBrightnessSliderController2.mView).getSlider();
            Integer numValueOf = slider != null ? Integer.valueOf(slider.getHeight()) : null;
            sbM16m.append("layoutChangedListener, height: " + numValueOf + ", distanceFromBottom:" + oplusQsBrightnessSliderController2.distanceFromBottom);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController3 = this.this$0;
        oplusQsBrightnessSliderController3.setBrightnessIconAnimator(oplusQsBrightnessSliderController3.getValue(), this.this$0.distanceFromBottom);
    }
}
