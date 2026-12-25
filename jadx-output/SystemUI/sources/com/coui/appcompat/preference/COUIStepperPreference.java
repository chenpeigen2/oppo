package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.stepper.COUIStepperView;
import com.coui.appcompat.stepper.IStepper;
import com.coui.appcompat.stepper.OnStepChangeListener;
import com.google.protobuf.DescriptorProtos;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIStepperPreference extends COUIPreference implements IStepper, OnStepChangeListener {
    public COUIStepperView mCOUIStepperView;
    public int mInitialMaximum;
    public int mInitialMinimum;
    public int mInitialValue;
    public OnStepChangeListener mOnStepChangeListener;
    public int mUnit;

    public COUIStepperPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIStepperPreference, i, i2);
        this.mInitialMaximum = typedArrayObtainStyledAttributes.getInt(1, DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE);
        this.mInitialMinimum = typedArrayObtainStyledAttributes.getInt(2, -999);
        this.mInitialValue = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.mUnit = typedArrayObtainStyledAttributes.getInt(3, 1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIStepperView getCOUIStepperView() {
        return this.mCOUIStepperView;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getCurStep() {
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        return cOUIStepperView != null ? cOUIStepperView.getCurStep() : this.mInitialValue;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMaximum() {
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        return cOUIStepperView != null ? cOUIStepperView.getMaximum() : this.mInitialMaximum;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMinimum() {
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        return cOUIStepperView != null ? cOUIStepperView.getMinimum() : this.mInitialMinimum;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getUnit() {
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        return cOUIStepperView != null ? cOUIStepperView.getUnit() : this.mUnit;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        COUIStepperView cOUIStepperView = (COUIStepperView) preferenceViewHolder.findViewById(R.id.stepper);
        this.mCOUIStepperView = cOUIStepperView;
        if (cOUIStepperView != null) {
            setMaximum(this.mInitialMaximum);
            setMinimum(this.mInitialMinimum);
            setCurStep(this.mInitialValue);
            setUnit(this.mUnit);
            this.mCOUIStepperView.setOnStepChangeListener(this);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onDetached() {
        super.onDetached();
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        if (cOUIStepperView != null) {
            cOUIStepperView.mPlusLongPressProxy.release();
            cOUIStepperView.mMinusLongPressProxy.release();
            cOUIStepperView.mStep.deleteObservers();
            cOUIStepperView.mListener = null;
            this.mCOUIStepperView = null;
        }
    }

    @Override // androidx.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        this.mInitialValue = getPersistedInt(((Integer) obj).intValue());
    }

    public final void onStepChanged(int i, int i2) {
        this.mInitialValue = i;
        persistInt(i);
        if (i != i2) {
            callChangeListener(Integer.valueOf(i));
        }
        OnStepChangeListener onStepChangeListener = this.mOnStepChangeListener;
        if (onStepChangeListener == null || i == i2) {
            return;
        }
        ((COUIStepperPreference) onStepChangeListener).onStepChanged(i, i2);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setCurStep(int i) {
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        if (cOUIStepperView != null) {
            cOUIStepperView.setCurStep(i);
        }
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMaximum(int i) {
        this.mInitialMaximum = i;
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        if (cOUIStepperView != null) {
            cOUIStepperView.setMaximum(i);
        }
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMinimum(int i) {
        this.mInitialMinimum = i;
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        if (cOUIStepperView != null) {
            cOUIStepperView.setMinimum(i);
        }
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setOnStepChangeListener(OnStepChangeListener onStepChangeListener) {
        this.mOnStepChangeListener = onStepChangeListener;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setUnit(int i) {
        this.mUnit = i;
        COUIStepperView cOUIStepperView = this.mCOUIStepperView;
        if (cOUIStepperView != null) {
            cOUIStepperView.setUnit(i);
        }
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiStepperPreferenceStyle);
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Preference_COUI_COUIStepperPreference);
    }

    public COUIStepperPreference(Context context) {
        this(context, null);
    }
}
