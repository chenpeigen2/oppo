package com.android.systemui.qs.brightness;

import android.view.View;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.coui.appcompat.seekbar.DeformedValueBean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IBrightnessSliderController extends ToggleSlider {
    static /* synthetic */ void updateSliderColor$default(IBrightnessSliderController iBrightnessSliderController, boolean z, QSSpecialModeUpdateMonitor.ColorType colorType, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            colorType = null;
        }
        iBrightnessSliderController.updateSliderColor(z, colorType);
    }

    void doInit();

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ int getMax();

    View getRootView();

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ int getValue();

    default View getView() {
        return null;
    }

    default void setAutoBrightness(boolean z) {
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* bridge */ /* synthetic */ default void setDeformedParams(DeformedValueBean deformedValueBean) {
        super.setDeformedParams(deformedValueBean);
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin);

    default void setIsMirror(boolean z) {
    }

    default void setListening(boolean z) {
    }

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ void setMax(int i);

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ void setMirrorControllerAndMirror(MirrorController mirrorController);

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ void setOnChangedListener(ToggleSlider.Listener listener);

    @Override // com.android.systemui.qs.brightness.ToggleSlider
    /* synthetic */ void setValue(int i);

    void showToast();

    default void stopPhysicsMove() {
    }

    default void syncTouchAnimationFromOriginSlider(float f, float f2, float f3) {
    }

    default void updateSliderColor(boolean z, QSSpecialModeUpdateMonitor.ColorType colorType) {
    }

    default void updateSliderCornerRadius() {
    }
}
