package com.coui.appcompat.stepper;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.preference.COUIStepperPreference;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.google.protobuf.DescriptorProtos;
import com.support.stepper.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Observable;
import java.util.Observer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIStepperView extends ConstraintLayout implements IStepper, Observer {
    public static final /* synthetic */ int $r8$clinit = 0;
    public OnStepChangeListener mListener;
    public final ImageView mMinusImage;
    public final LongPressProxy mMinusLongPressProxy;
    public final COUIStepperView$$ExternalSyntheticLambda0 mMinusRunnable;
    public final ImageView mPlusImage;
    public final LongPressProxy mPlusLongPressProxy;
    public final COUIStepperView$$ExternalSyntheticLambda0 mPlusRunnable;
    public final ObservableStep mStep;
    public int mUnit;
    public final TextView mValueText;

    public COUIStepperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        COUIStepperView$$ExternalSyntheticLambda0 cOUIStepperView$$ExternalSyntheticLambda0 = new COUIStepperView$$ExternalSyntheticLambda0(0);
        cOUIStepperView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPlusRunnable = cOUIStepperView$$ExternalSyntheticLambda0;
        COUIStepperView$$ExternalSyntheticLambda0 cOUIStepperView$$ExternalSyntheticLambda02 = new COUIStepperView$$ExternalSyntheticLambda0(1);
        cOUIStepperView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMinusRunnable = cOUIStepperView$$ExternalSyntheticLambda02;
        LayoutInflater.from(getContext()).inflate(R.layout.coui_stepper_view, this);
        this.mPlusImage = (ImageView) findViewById(R.id.plus);
        this.mMinusImage = (ImageView) findViewById(R.id.minus);
        this.mValueText = (TextView) findViewById(R.id.indicator);
        this.mPlusLongPressProxy = new LongPressProxy(this.mPlusImage, cOUIStepperView$$ExternalSyntheticLambda0);
        this.mMinusLongPressProxy = new LongPressProxy(this.mMinusImage, cOUIStepperView$$ExternalSyntheticLambda02);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIStepperView, i, R.style.COUIStepperViewDefStyle);
        int i2 = typedArrayObtainStyledAttributes.getInt(1, DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE);
        int i3 = typedArrayObtainStyledAttributes.getInt(2, -999);
        int i4 = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.mUnit = typedArrayObtainStyledAttributes.getInt(6, 1);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId != 0) {
                this.mValueText.setTextAppearance(resourceId);
            }
            if (resourceId2 != 0) {
                this.mPlusImage.setImageDrawable(getContext().getDrawable(resourceId2));
            }
            if (resourceId3 != 0) {
                this.mMinusImage.setImageDrawable(getContext().getDrawable(resourceId3));
            }
            configEffectDrawableForButton(this.mMinusImage, this.mMinusLongPressProxy);
            configEffectDrawableForButton(this.mPlusImage, this.mPlusLongPressProxy);
        } catch (Resources.NotFoundException e) {
            Log.e("COUIStepperView", e.getMessage());
        }
        typedArrayObtainStyledAttributes.recycle();
        ObservableStep observableStep = new ObservableStep();
        observableStep.mMax = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        observableStep.mMini = -999;
        this.mStep = observableStep;
        observableStep.addObserver(this);
        setMaximum(i2);
        setMinimum(i3);
        setCurStep(i4);
    }

    private int getNumForMaxWidth() {
        int i = 1;
        float f = 0.0f;
        for (int i2 = 0; i2 < 10; i2++) {
            float fMeasureText = this.mValueText.getPaint().measureText(String.valueOf(i2));
            if (fMeasureText > f) {
                i = i2;
                f = fMeasureText;
            }
        }
        return i;
    }

    public final void configEffectDrawableForButton(ImageView imageView, LongPressProxy longPressProxy) throws Resources.NotFoundException {
        float dimension = getContext().getResources().getDimension(R.dimen.stepper_button_size);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        RectF rectF = new RectF(0.0f, 0.0f, dimension, dimension);
        shapeDrawable.getPaint().setColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorPressBackground));
        int i = (int) dimension;
        shapeDrawable.setBounds(0, 0, i, i);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 0);
        float f = dimension / 2.0f;
        cOUIMaskEffectDrawable.setMaskRect(rectF, f, f);
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
        cOUIStrokeDrawable.mStrokeRect = rectF;
        cOUIStrokeDrawable.mRadiusX = f;
        cOUIStrokeDrawable.mRadiusY = f;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(new Drawable[]{shapeDrawable, cOUIMaskEffectDrawable, cOUIStrokeDrawable});
        cOUIStateEffectDrawable.mEnableScaleEffect = true;
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = cOUIStateEffectDrawable.mScaleHelper;
        if (cOUIPressFeedbackHelper == null) {
            cOUIStateEffectDrawable.mScaleHelper = new COUIPressFeedbackHelper(imageView, 0);
        } else {
            cOUIPressFeedbackHelper.setTargetView(imageView);
            cOUIStateEffectDrawable.mScaleHelper.setViewType(2);
        }
        imageView.setBackground(cOUIStateEffectDrawable);
        COUIStepperView$$ExternalSyntheticLambda2 cOUIStepperView$$ExternalSyntheticLambda2 = new COUIStepperView$$ExternalSyntheticLambda2();
        cOUIStepperView$$ExternalSyntheticLambda2.f$0 = cOUIStateEffectDrawable;
        VarHandle.storeStoreFence();
        longPressProxy.setOnTouchListener(cOUIStepperView$$ExternalSyntheticLambda2);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getCurStep() {
        return this.mStep.getStep();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMaximum() {
        return this.mStep.getMaximum();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMinimum() {
        return this.mStep.getMinimum();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getUnit() {
        return this.mUnit;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int numForMaxWidth = getNumForMaxWidth();
        String[] strArrSplit = String.valueOf(getMaximum()).split("");
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            sb.append(numForMaxWidth);
        }
        this.mValueText.setWidth(Math.round(this.mValueText.getPaint().measureText(sb.toString())));
        super.onMeasure(i, i2);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setCurStep(int i) {
        this.mStep.setStep(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMaximum(int i) {
        this.mStep.setMaximum(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMinimum(int i) {
        this.mStep.setMinimum(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setOnStepChangeListener(OnStepChangeListener onStepChangeListener) {
        this.mListener = onStepChangeListener;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setUnit(int i) {
        this.mUnit = i;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        int step = ((ObservableStep) observable).getStep();
        int iIntValue = ((Integer) obj).intValue();
        boolean z = false;
        this.mPlusImage.setEnabled(step < getMaximum() && isEnabled());
        ImageView imageView = this.mMinusImage;
        if (step > getMinimum() && isEnabled()) {
            z = true;
        }
        imageView.setEnabled(z);
        this.mValueText.setText(String.valueOf(step));
        OnStepChangeListener onStepChangeListener = this.mListener;
        if (onStepChangeListener == null || step == iIntValue) {
            return;
        }
        ((COUIStepperPreference) onStepChangeListener).onStepChanged(step, iIntValue);
    }

    public COUIStepperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiStepperViewStyle);
    }

    public COUIStepperView(Context context) {
        this(context, null);
    }
}
