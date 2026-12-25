package com.android.settingslib.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderPreference f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        SliderPreference sliderPreference = this.f$0;
        switch (i) {
            case 0:
                int i2 = sliderPreference.mSliderValue;
                if (i2 > sliderPreference.mMin) {
                    int i3 = i2 - sliderPreference.mSliderIncrement;
                    if (sliderPreference.callChangeListener(Integer.valueOf(i3))) {
                        sliderPreference.setValue(i3);
                        break;
                    }
                }
                break;
            default:
                int i4 = sliderPreference.mSliderValue;
                if (i4 < sliderPreference.mMax) {
                    int i5 = i4 + sliderPreference.mSliderIncrement;
                    if (sliderPreference.callChangeListener(Integer.valueOf(i5))) {
                        sliderPreference.setValue(i5);
                        break;
                    }
                }
                break;
        }
    }
}
