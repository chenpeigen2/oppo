package com.coui.animatekit.core.engine;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.handler.AnimationHandler;
import com.coui.animatekit.core.log.AnimationLogFormatterKt;
import com.coui.animatekit.core.property.AnimatedComboProperty;
import com.coui.animatekit.core.property.FloatHolder;
import com.coui.animatekit.core.property.FloatHolderProperties;
import com.coui.animatekit.core.property.IAnimatedProperty;
import com.coui.animatekit.core.property.SinglePropertyKt;
import com.coui.animatekit.curve.IAnimCurve;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComboAnimator extends OplusAnimator implements AnimationHandler.AnimationFrameCallback {
    private final AnimatedComboProperty animatedProperty;
    public long animationStartTimeNanos;
    private final float[] currentValues;
    private final IAnimCurve curve;
    private AnimatedComboProperty effectiveAnimatedProperty;
    private final FloatHolder[] floatHolders;
    public boolean isRunning;
    private final AnimatorParams[] paramsArray;
    private PropertyAnimator[] propertyAnimators;

    public ComboAnimator(AnimatedComboProperty animatedComboProperty, AnimatorParams[] animatorParamsArr, IAnimCurve iAnimCurve) {
        this.animatedProperty = animatedComboProperty;
        this.paramsArray = animatorParamsArr;
        this.curve = iAnimCurve;
        int n = getN();
        FloatHolder[] floatHolderArr = new FloatHolder[n];
        for (int i = 0; i < n; i++) {
            FloatHolder floatHolder = new FloatHolder();
            floatHolder.value = 0.0f;
            floatHolderArr[i] = floatHolder;
        }
        this.floatHolders = floatHolderArr;
        this.currentValues = new float[getN()];
        this.animationStartTimeNanos = -1L;
        if (this.paramsArray.length != this.animatedProperty.getComponentCount()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(this.paramsArray.length, this.animatedProperty.getComponentCount(), "paramsArray.size ", " != animatedProperty.componentCount "));
            throw null;
        }
        this.curve.setMinVisibleChange(this.animatedProperty.getMinChange$1());
        int n2 = getN();
        PropertyAnimator[] propertyAnimatorArr = new PropertyAnimator[n2];
        for (int i2 = 0; i2 < n2; i2++) {
            propertyAnimatorArr[i2] = new PropertyAnimator(SinglePropertyKt.on(FloatHolderProperties.INSTANCE.getVALUE(), this.floatHolders[i2]), this.paramsArray[i2], this.curve);
        }
        this.propertyAnimators = propertyAnimatorArr;
    }

    private final int getN() {
        return this.animatedProperty.getComponentCount();
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public void attachContext(IAnimationContext iAnimationContext) {
        super.attachContext(iAnimationContext);
        IAnimatedProperty iAnimatedPropertyReplaceProperty = iAnimationContext.replaceProperty(this.animatedProperty);
        this.effectiveAnimatedProperty = iAnimatedPropertyReplaceProperty instanceof AnimatedComboProperty ? (AnimatedComboProperty) iAnimatedPropertyReplaceProperty : null;
        for (PropertyAnimator propertyAnimator : this.propertyAnimators) {
            propertyAnimator.attachContext(iAnimationContext);
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void cancel(int i) {
        if (this.isRunning) {
            this.isRunning = false;
            AnimationHandler.Companion.getInstance(null).removeAnimationFrameCallback(this);
            for (PropertyAnimator propertyAnimator : this.propertyAnimators) {
                propertyAnimator.cancel(3);
            }
            notifyEnd(i);
        }
    }

    @Override // com.coui.animatekit.core.handler.AnimationHandler.AnimationFrameCallback
    public final boolean doAnimationFrame(long j) {
        float[] fArr;
        if (this.animationStartTimeNanos < 0) {
            this.animationStartTimeNanos = j;
        }
        int n = getN();
        int i = 0;
        while (true) {
            fArr = this.currentValues;
            if (i >= n) {
                break;
            }
            fArr[i] = this.floatHolders[i].getValue();
            i++;
        }
        AnimatedComboProperty animatedComboProperty = this.effectiveAnimatedProperty;
        if (animatedComboProperty == null) {
            animatedComboProperty = this.animatedProperty;
        }
        animatedComboProperty.setValues(fArr);
        for (PropertyAnimator propertyAnimator : this.propertyAnimators) {
            if (propertyAnimator.isRunning) {
                return false;
            }
        }
        this.isRunning = false;
        AnimationHandler.Companion.getInstance(null).removeAnimationFrameCallback(this);
        notifyEnd(0);
        return true;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public IAnimatedProperty getAnimatedProperty() {
        AnimatedComboProperty animatedComboProperty = this.effectiveAnimatedProperty;
        return animatedComboProperty != null ? animatedComboProperty : this.animatedProperty;
    }

    public final IAnimCurve getCurve() {
        return this.curve;
    }

    public final AnimatorParams[] getParamsArray() {
        return this.paramsArray;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final boolean isRunning() {
        return this.isRunning;
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void skipToEnd() {
        float[] fArr;
        for (PropertyAnimator propertyAnimator : this.propertyAnimators) {
            propertyAnimator.skipToEnd();
        }
        int n = getN();
        int i = 0;
        while (true) {
            fArr = this.currentValues;
            if (i >= n) {
                break;
            }
            fArr[i] = this.floatHolders[i].getValue();
            i++;
        }
        AnimatedComboProperty animatedComboProperty = this.effectiveAnimatedProperty;
        if (animatedComboProperty == null) {
            animatedComboProperty = this.animatedProperty;
        }
        animatedComboProperty.setValues(fArr);
        if (this.isRunning) {
            this.isRunning = false;
            AnimationHandler.Companion.getInstance(null).removeAnimationFrameCallback(this);
            notifyEnd(0);
        }
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final void start() {
        float[] fArr;
        if (this.isRunning) {
            return;
        }
        OplusAnimator prevAnimator = getPrevAnimator();
        ComboAnimator comboAnimator = prevAnimator instanceof ComboAnimator ? (ComboAnimator) prevAnimator : null;
        if (comboAnimator == null || comboAnimator.paramsArray.length != this.paramsArray.length) {
            comboAnimator = null;
        } else {
            int n = getN();
            for (int i = 0; i < n; i++) {
                this.propertyAnimators[i].setPreviousAnimator(comboAnimator.propertyAnimators[i]);
            }
            setContinuePrevious(true);
        }
        AnimatedComboProperty animatedComboProperty = this.effectiveAnimatedProperty;
        if (animatedComboProperty == null) {
            animatedComboProperty = this.animatedProperty;
        }
        float[] values = animatedComboProperty.getValues();
        int iHashCode = animatedComboProperty.getOwner().hashCode();
        String strTargetLabelOf = AnimationLogFormatterKt.targetLabelOf(animatedComboProperty.getOwner());
        int n2 = getN();
        for (int i2 = 0; i2 < n2; i2++) {
            FloatHolder floatHolder = this.floatHolders[i2];
            Float startValue = this.paramsArray[i2].getStartValue();
            floatHolder.setValue(startValue != null ? startValue.floatValue() : values[i2]);
            PropertyAnimator propertyAnimator = this.propertyAnimators[i2];
            String debugBuildId = getDebugBuildId();
            String str = "unknown";
            if (debugBuildId == null) {
                debugBuildId = "unknown";
            }
            String debugBuilderId = getDebugBuilderId();
            if (debugBuilderId == null) {
                debugBuilderId = "unknown";
            }
            String debugBuilderClass = getDebugBuilderClass();
            if (debugBuilderClass != null) {
                str = debugBuilderClass;
            }
            propertyAnimator.attachDebugTrace(debugBuildId, debugBuilderId, str, getDebugScene());
            this.propertyAnimators[i2].bindComboContext(hashCode(), animatedComboProperty.getName(), i2, iHashCode, strTargetLabelOf);
        }
        for (PropertyAnimator propertyAnimator2 : this.propertyAnimators) {
            propertyAnimator2.start();
        }
        if (comboAnimator != null) {
            comboAnimator.cancel(2);
        }
        setPreviousAnimator(null);
        for (PropertyAnimator propertyAnimator3 : this.propertyAnimators) {
            if (propertyAnimator3.isRunning) {
                this.isRunning = true;
                AnimationHandler.Companion.getInstance(null).addAnimationFrameCallback(this);
                return;
            }
        }
        int n3 = getN();
        int i3 = 0;
        while (true) {
            fArr = this.currentValues;
            if (i3 >= n3) {
                break;
            }
            fArr[i3] = this.floatHolders[i3].getValue();
            i3++;
        }
        AnimatedComboProperty animatedComboProperty2 = this.effectiveAnimatedProperty;
        if (animatedComboProperty2 == null) {
            animatedComboProperty2 = this.animatedProperty;
        }
        animatedComboProperty2.setValues(fArr);
        notifyEnd(0);
    }

    @Override // com.coui.animatekit.core.engine.OplusAnimator
    public final AnimatedComboProperty getAnimatedProperty() {
        return this.animatedProperty;
    }
}
