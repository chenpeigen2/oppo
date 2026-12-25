package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.material.slider.Slider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AmbientVolumeSlider extends LinearLayout {
    public final List mChangeListeners;
    public final ImageView mMuteIcon;
    public final ViewGroup mMuteIconFrame;
    public int mMuteState;
    public final Slider mSlider;
    public final TextView mTitle;
    public boolean mTrackingTouch;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider$2, reason: invalid class name */
    public final class AnonymousClass2 implements Slider.OnChangeListener {
        public /* synthetic */ AmbientVolumeSlider this$0;

        @Override // com.google.android.material.slider.Slider.OnChangeListener
        public final void onValueChange(Slider slider, float f, boolean z) {
            AmbientVolumeSlider ambientVolumeSlider = this.this$0;
            if (!z || ambientVolumeSlider.mTrackingTouch) {
                return;
            }
            int iRound = Math.round(f);
            Iterator it = ambientVolumeSlider.mChangeListeners.iterator();
            while (it.hasNext()) {
                ((AmbientVolumeLayout$$ExternalSyntheticLambda0) it.next()).onValueChange(ambientVolumeSlider, iRound);
            }
        }
    }

    public AmbientVolumeSlider(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mChangeListeners = new ArrayList();
        this.mTrackingTouch = false;
        this.mMuteState = 0;
        LinearLayout.inflate(context, R.layout.hearing_device_ambient_volume_slider, this);
        this.mTitle = (TextView) requireViewById(R.id.ambient_volume_slider_title);
        Slider slider = (Slider) requireViewById(R.id.ambient_volume_slider);
        this.mSlider = slider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        slider.touchListeners.add(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        slider.changeListeners.add(anonymousClass2);
        setFocusable(false);
        setClickable(false);
        slider.setFocusable(false);
        slider.setClickable(false);
        this.mMuteIconFrame = (ViewGroup) requireViewById(R.id.mute_icon_frame);
        this.mMuteIcon = (ImageView) requireViewById(R.id.mute_icon);
    }

    public float getMax() {
        return this.mSlider.getValueTo();
    }

    public float getMin() {
        return this.mSlider.getValueFrom();
    }

    public int getMuteState() {
        return this.mMuteState;
    }

    public CharSequence getTitle() {
        return this.mTitle.getText();
    }

    public float getValue() {
        return this.mSlider.getValue();
    }

    public int getVolumeLevel() {
        if (!this.mSlider.isEnabled() || this.mMuteState != 0) {
            return 0;
        }
        double valueFrom = this.mSlider.getValueFrom();
        return (int) Math.ceil((this.mSlider.getValue() - valueFrom) / ((this.mSlider.getValueTo() - valueFrom) / 4.0d));
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.mSlider.isEnabled();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.mSlider.setEnabled(z);
        if (z) {
            return;
        }
        Slider slider = this.mSlider;
        slider.setValue(slider.getValueFrom());
    }

    public void setMax(float f) {
        this.mSlider.setValueTo(f);
    }

    public void setMin(float f) {
        this.mSlider.setValueFrom(f);
    }

    public void setMuteState(int i) {
        this.mMuteState = i;
        this.mMuteIconFrame.setVisibility(i == 2 ? 8 : 0);
        if (i == 1) {
            Slider slider = this.mSlider;
            slider.setValue(slider.getValueFrom());
            this.mMuteIcon.setImageResource(R.drawable.ic_ambient_mute);
            this.mMuteIconFrame.setContentDescription(((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_unmute));
            return;
        }
        if (i == 0) {
            this.mMuteIcon.setImageResource(R.drawable.ic_ambient_unmute);
            this.mMuteIconFrame.setContentDescription(((LinearLayout) this).mContext.getString(R.string.hearing_devices_ambient_mute));
        }
    }

    public void setOnMuteIconClickListener(View.OnClickListener onClickListener) {
        ViewGroup viewGroup = this.mMuteIconFrame;
        AmbientVolumeSlider$$ExternalSyntheticLambda0 ambientVolumeSlider$$ExternalSyntheticLambda0 = new AmbientVolumeSlider$$ExternalSyntheticLambda0();
        ambientVolumeSlider$$ExternalSyntheticLambda0.f$0 = this;
        ambientVolumeSlider$$ExternalSyntheticLambda0.f$1 = onClickListener;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(ambientVolumeSlider$$ExternalSyntheticLambda0);
    }

    public void setSliderContentDescription(CharSequence charSequence) {
        Slider slider = this.mSlider;
        if (slider != null) {
            slider.setContentDescription(charSequence);
        }
    }

    public void setTitle(String str) {
        this.mTitle.setText(str);
        this.mTitle.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setValue(float f) {
        this.mSlider.setValue(f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider$1, reason: invalid class name */
    public final class AnonymousClass1 implements Slider.OnSliderTouchListener {
        public /* synthetic */ AmbientVolumeSlider this$0;

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStopTrackingTouch(Slider slider) {
            AmbientVolumeSlider ambientVolumeSlider = this.this$0;
            ambientVolumeSlider.mTrackingTouch = false;
            int iRound = Math.round(slider.getValue());
            Iterator it = ambientVolumeSlider.mChangeListeners.iterator();
            while (it.hasNext()) {
                ((AmbientVolumeLayout$$ExternalSyntheticLambda0) it.next()).onValueChange(ambientVolumeSlider, iRound);
            }
        }

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStartTrackingTouch(Slider slider) {
            this.this$0.mTrackingTouch = true;
        }
    }

    public AmbientVolumeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AmbientVolumeSlider(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public AmbientVolumeSlider(Context context) {
        this(context, null);
    }
}
