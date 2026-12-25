package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R$styleable;
import com.android.settingslib.widget.preference.slider.R;
import com.google.android.material.slider.LabelFormatter;
import com.google.android.material.slider.Slider;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SliderPreference extends Preference {
    public boolean mAdjustable;
    public final AnonymousClass3 mChangeListener;
    public Slider.OnChangeListener mExtraChangeListener;
    public Slider.OnSliderTouchListener mExtraTouchListener;
    public int mHapticFeedbackMode;
    public int mIconEndContentDescriptionId;
    public int mIconEndId;
    public int mIconStartContentDescriptionId;
    public int mIconStartId;
    public int mMax;
    public int mMin;
    public boolean mShowSliderValue;
    public Slider mSlider;
    public CharSequence mSliderContentDescription;
    public int mSliderIncrement;
    public final AnonymousClass1 mSliderKeyListener;
    public CharSequence mSliderStateDescription;
    public int mSliderValue;
    public int mTextEndId;
    public int mTextStartId;
    public final int mThumbElevation;
    public final int mThumbHeight;
    public final int mThumbStrokeWidth;
    public final int mThumbTrackGapSize;
    public final int mThumbWidth;
    public final int mTickRadius;
    public boolean mTickVisible;
    public final AnonymousClass2 mTouchListener;
    public final int mTrackHeight;
    public final int mTrackInsideCornerSize;
    public final int mTrackStopIndicatorSize;
    public boolean mTrackingTouch;
    public boolean mUpdatesContinuously;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.SliderPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnKeyListener {
        public /* synthetic */ SliderPreference this$0;

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                SliderPreference sliderPreference = this.this$0;
                if ((sliderPreference.mAdjustable || (i != 21 && i != 22)) && i != 23 && i != 66) {
                    Slider slider = sliderPreference.mSlider;
                    if (slider != null) {
                        return slider.onKeyDown(i, keyEvent);
                    }
                    Log.e("SliderPreference", "Slider view is null and hence cannot be adjusted.");
                    return false;
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.SliderPreference$2, reason: invalid class name */
    public final class AnonymousClass2 implements Slider.OnSliderTouchListener {
        public /* synthetic */ SliderPreference this$0;

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStartTrackingTouch(Slider slider) {
            SliderPreference sliderPreference = this.this$0;
            sliderPreference.mTrackingTouch = true;
            Slider.OnSliderTouchListener onSliderTouchListener = sliderPreference.mExtraTouchListener;
            if (onSliderTouchListener != null) {
                onSliderTouchListener.onStartTrackingTouch(slider);
            }
        }

        @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
        public final void onStopTrackingTouch(Slider slider) {
            SliderPreference sliderPreference = this.this$0;
            sliderPreference.mTrackingTouch = false;
            if (((int) slider.getValue()) != sliderPreference.mSliderValue) {
                sliderPreference.syncValueInternal(slider);
                sliderPreference.notifyChanged();
            }
            Slider.OnSliderTouchListener onSliderTouchListener = sliderPreference.mExtraTouchListener;
            if (onSliderTouchListener != null) {
                onSliderTouchListener.onStopTrackingTouch(slider);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.SliderPreference$3, reason: invalid class name */
    public final class AnonymousClass3 implements Slider.OnChangeListener {
        public /* synthetic */ SliderPreference this$0;

        @Override // com.google.android.material.slider.Slider.OnChangeListener
        public final void onValueChange(Slider slider, float f, boolean z) {
            SliderPreference sliderPreference = this.this$0;
            if (z && (sliderPreference.mUpdatesContinuously || !sliderPreference.mTrackingTouch)) {
                sliderPreference.syncValueInternal(slider);
            }
            Slider.OnChangeListener onChangeListener = sliderPreference.mExtraChangeListener;
            if (onChangeListener != null) {
                onChangeListener.onValueChange(slider, f, z);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.SliderPreference$4, reason: invalid class name */
    public final class AnonymousClass4 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(Button.class.getName());
        }
    }

    public SliderPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHapticFeedbackMode = 0;
        this.mTickVisible = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSliderKeyListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mChangeListener = anonymousClass3;
        setLayoutResource(R.layout.settingslib_expressive_preference_slider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekBarPreference, i, 0);
        this.mMin = typedArrayObtainStyledAttributes.getInt(3, 0);
        setMax(typedArrayObtainStyledAttributes.getInt(1, 100));
        setSliderIncrement(typedArrayObtainStyledAttributes.getInt(4, 0));
        this.mAdjustable = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.mShowSliderValue = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.mUpdatesContinuously = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.SliderPreference);
        this.mTextStartId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SliderPreference_textStart, 0);
        this.mTextEndId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SliderPreference_textEnd, 0);
        this.mIconStartId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SliderPreference_iconStart, 0);
        this.mIconEndId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SliderPreference_iconEnd, 0);
        this.mIconStartContentDescriptionId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SliderPreference_iconStartContentDescription, 0);
        this.mIconEndContentDescriptionId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SliderPreference_iconEndContentDescription, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Resources resources = context.getResources();
        this.mTrackHeight = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_track_height);
        this.mTrackInsideCornerSize = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_track_inside_corner_size);
        this.mTrackStopIndicatorSize = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_track_stop_indicator_size);
        this.mThumbWidth = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_width);
        this.mThumbHeight = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_height);
        this.mThumbElevation = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_elevation);
        this.mThumbStrokeWidth = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_stroke_width);
        this.mThumbTrackGapSize = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_thumb_track_gap_size);
        this.mTickRadius = resources.getDimensionPixelSize(R.dimen.settingslib_expressive_slider_tick_radius);
    }

    public int getMax() {
        return this.mMax;
    }

    public int getMin() {
        return this.mMin;
    }

    public boolean getShowSliderValue() {
        return this.mShowSliderValue;
    }

    public Slider getSlider() {
        return this.mSlider;
    }

    public final int getSliderIncrement() {
        return this.mSliderIncrement;
    }

    public boolean getUpdatesContinuously() {
        return this.mUpdatesContinuously;
    }

    public int getValue() {
        return this.mSliderValue;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.itemView.setOnKeyListener(this.mSliderKeyListener);
        boolean z = false;
        preferenceViewHolder.itemView.setClickable(false);
        Slider slider = (Slider) preferenceViewHolder.findViewById(R.id.slider);
        this.mSlider = slider;
        if (slider == null) {
            Log.e("SliderPreference", "Slider is null in onBindViewHolder.");
            return;
        }
        if (this.mShowSliderValue) {
            slider.setLabelBehavior(0);
        } else {
            slider.setLabelBehavior(2);
        }
        int i = this.mSliderIncrement;
        Slider slider2 = this.mSlider;
        if (i != 0) {
            slider2.setStepSize(i);
            this.mSlider.setTickVisible(this.mTickVisible);
        } else {
            this.mSliderIncrement = (int) slider2.getStepSize();
        }
        CharSequence title = getTitle();
        if (TextUtils.isEmpty(this.mSliderContentDescription)) {
            boolean zIsEmpty = TextUtils.isEmpty(title);
            Slider slider3 = this.mSlider;
            if (zIsEmpty) {
                slider3.setContentDescription(null);
            } else {
                slider3.setContentDescription(title);
            }
        } else {
            preferenceViewHolder.itemView.setContentDescription(this.mSliderContentDescription);
            this.mSlider.setContentDescription(this.mSliderContentDescription);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(this.mSliderStateDescription);
        Slider slider4 = this.mSlider;
        if (zIsEmpty2) {
            slider4.setStateDescription(null);
        } else {
            slider4.setStateDescription(this.mSliderStateDescription);
        }
        this.mSlider.setValueFrom(this.mMin);
        this.mSlider.setValueTo(this.mMax);
        this.mSlider.setValue(this.mSliderValue);
        this.mSlider.touchListeners.clear();
        this.mSlider.touchListeners.add(this.mTouchListener);
        this.mSlider.changeListeners.clear();
        this.mSlider.changeListeners.add(this.mChangeListener);
        this.mSlider.setEnabled(isEnabled());
        this.mSlider.setClickable(this.mSelectable);
        if (SettingsThemeHelper.isExpressiveTheme(getContext())) {
            this.mSlider.setTrackHeight(this.mTrackHeight);
            this.mSlider.setTrackInsideCornerSize(this.mTrackInsideCornerSize);
            this.mSlider.setTrackStopIndicatorSize(this.mTrackStopIndicatorSize);
            this.mSlider.setThumbWidth(this.mThumbWidth);
            this.mSlider.setThumbHeight(this.mThumbHeight);
            this.mSlider.setThumbElevation(this.mThumbElevation);
            this.mSlider.setThumbStrokeWidth(this.mThumbStrokeWidth);
            this.mSlider.setThumbTrackGapSize(this.mThumbTrackGapSize);
            this.mSlider.setTickActiveRadius(this.mTickRadius);
            this.mSlider.setTickInactiveRadius(this.mTickRadius);
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.text1);
        int i2 = this.mTextStartId;
        if (i2 > 0 && textView != null) {
            textView.setText(i2);
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(android.R.id.text2);
        int i3 = this.mTextEndId;
        if (i3 > 0 && textView2 != null) {
            textView2.setText(i3);
        }
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.label_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility((this.mTextStartId > 0 || this.mTextEndId > 0) ? 0 : 8);
        }
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.icon_start);
        if (imageView != null && (viewGroup2 = (ViewGroup) imageView.getParent()) != null) {
            if (this.mIconStartId == 0 || this.mSliderIncrement == 0) {
                viewGroup2.setVisibility(8);
            } else {
                if (imageView.getDrawable() == null) {
                    imageView.setImageResource(this.mIconStartId);
                }
                if (this.mIconStartContentDescriptionId != 0) {
                    viewGroup2.setContentDescription(viewGroup2.getContext().getString(this.mIconStartContentDescriptionId));
                }
                SliderPreference$$ExternalSyntheticLambda0 sliderPreference$$ExternalSyntheticLambda0 = new SliderPreference$$ExternalSyntheticLambda0(0);
                sliderPreference$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                viewGroup2.setOnClickListener(sliderPreference$$ExternalSyntheticLambda0);
                viewGroup2.setVisibility(0);
                boolean z2 = isEnabled() && this.mSliderValue > this.mMin;
                imageView.setEnabled(z2);
                viewGroup2.setEnabled(z2);
                viewGroup2.setAccessibilityDelegate(new AnonymousClass4());
            }
        }
        ImageView imageView2 = (ImageView) preferenceViewHolder.findViewById(R.id.icon_end);
        if (imageView2 == null || (viewGroup = (ViewGroup) imageView2.getParent()) == null) {
            return;
        }
        if (this.mIconEndId == 0 || this.mSliderIncrement == 0) {
            viewGroup.setVisibility(8);
            return;
        }
        if (imageView2.getDrawable() == null) {
            imageView2.setImageResource(this.mIconEndId);
        }
        if (this.mIconEndContentDescriptionId != 0) {
            viewGroup.setContentDescription(viewGroup.getContext().getString(this.mIconEndContentDescriptionId));
        }
        SliderPreference$$ExternalSyntheticLambda0 sliderPreference$$ExternalSyntheticLambda02 = new SliderPreference$$ExternalSyntheticLambda0(1);
        sliderPreference$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(sliderPreference$$ExternalSyntheticLambda02);
        viewGroup.setVisibility(0);
        if (isEnabled() && this.mSliderValue < this.mMax) {
            z = true;
        }
        imageView2.setEnabled(z);
        viewGroup.setEnabled(z);
        viewGroup.setAccessibilityDelegate(new AnonymousClass4());
    }

    @Override // androidx.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mSliderValue = savedState.mSliderValue;
        this.mMin = savedState.mMin;
        this.mMax = savedState.mMax;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public final Parcelable onSaveInstanceState() {
        super.onSaveInstanceState();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.mPersistent) {
            return absSavedState;
        }
        SavedState savedState = new SavedState();
        savedState.mSliderValue = this.mSliderValue;
        savedState.mMin = this.mMin;
        savedState.mMax = this.mMax;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        setValue(getPersistedInt(((Integer) obj).intValue()));
    }

    public void setAdjustable(boolean z) {
        this.mAdjustable = z;
    }

    public void setExtraChangeListener(Slider.OnChangeListener onChangeListener) {
        this.mExtraChangeListener = onChangeListener;
    }

    public void setExtraTouchListener(Slider.OnSliderTouchListener onSliderTouchListener) {
        this.mExtraTouchListener = onSliderTouchListener;
    }

    public void setHapticFeedbackMode(int i) {
        this.mHapticFeedbackMode = i;
    }

    public void setIconEnd(int i) {
        if (this.mIconEndId != i) {
            this.mIconEndId = i;
            notifyChanged();
        }
    }

    public void setIconEndContentDescription(int i) {
        if (this.mIconEndContentDescriptionId != i) {
            this.mIconEndContentDescriptionId = i;
            notifyChanged();
        }
    }

    public void setIconStart(int i) {
        if (this.mIconStartId != i) {
            this.mIconStartId = i;
            notifyChanged();
        }
    }

    public void setIconStartContentDescription(int i) {
        if (this.mIconStartContentDescriptionId != i) {
            this.mIconStartContentDescriptionId = i;
            notifyChanged();
        }
    }

    public void setLabelFormater(LabelFormatter labelFormatter) {
    }

    public final void setMax(int i) {
        int i2 = this.mMin;
        if (i < i2) {
            i = i2;
        }
        if (i != this.mMax) {
            this.mMax = i;
            notifyChanged();
        }
    }

    public void setMin(int i) {
        int i2 = this.mMax;
        if (i > i2) {
            i = i2;
        }
        if (i != this.mMin) {
            this.mMin = i;
            notifyChanged();
        }
    }

    public void setShowSliderValue(boolean z) {
        if (z != this.mShowSliderValue) {
            this.mShowSliderValue = z;
            notifyChanged();
        }
    }

    public void setSliderContentDescription(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.mSliderContentDescription)) {
            return;
        }
        this.mSliderContentDescription = charSequence;
        notifyChanged();
    }

    public final void setSliderIncrement(int i) {
        if (i != this.mSliderIncrement) {
            this.mSliderIncrement = Math.min(this.mMax - this.mMin, Math.abs(i));
            notifyChanged();
        }
    }

    public void setSliderStateDescription(CharSequence charSequence) {
        this.mSliderStateDescription = charSequence;
        Slider slider = this.mSlider;
        if (slider != null) {
            slider.setStateDescription(charSequence);
        }
    }

    public void setTextEnd(int i) {
        if (this.mTextEndId != i) {
            this.mTextEndId = i;
            notifyChanged();
        }
    }

    public void setTextStart(int i) {
        if (this.mTextStartId != i) {
            this.mTextStartId = i;
            notifyChanged();
        }
    }

    public void setTickVisible(boolean z) {
        if (z != this.mTickVisible) {
            this.mTickVisible = z;
            notifyChanged();
        }
    }

    public void setUpdatesContinuously(boolean z) {
        this.mUpdatesContinuously = z;
    }

    public void setValue(int i) {
        setValueInternal$1(i, true);
    }

    public final void setValueInternal$1(int i, boolean z) {
        int i2 = this.mMin;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.mMax;
        if (i > i3) {
            i = i3;
        }
        if (i != this.mSliderValue) {
            this.mSliderValue = i;
            persistInt(i);
            if (z) {
                notifyChanged();
            }
        }
    }

    public final void syncValueInternal(Slider slider) {
        int value = (int) slider.getValue();
        if (value != this.mSliderValue) {
            if (!callChangeListener(Integer.valueOf(value))) {
                slider.setValue(this.mSliderValue);
                return;
            }
            setValueInternal$1(value, false);
            int i = this.mHapticFeedbackMode;
            if (i == 1) {
                slider.performHapticFeedback(4);
                return;
            }
            if (i != 2) {
                return;
            }
            int i2 = this.mSliderValue;
            if (i2 == this.mMax || i2 == this.mMin) {
                slider.performHapticFeedback(4);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int mMax;
        public int mMin;
        public int mSliderValue;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.settingslib.widget.SliderPreference$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mSliderValue = parcel.readInt();
            this.mMin = parcel.readInt();
            this.mMax = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSliderValue);
            parcel.writeInt(this.mMin);
            parcel.writeInt(this.mMax);
        }

        public SavedState() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public SliderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SliderPreference(Context context) {
        this(context, null);
    }
}
