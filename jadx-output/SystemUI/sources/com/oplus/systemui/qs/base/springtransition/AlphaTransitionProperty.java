package com.oplus.systemui.qs.base.springtransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AlphaTransitionProperty extends IntTransitionProperty {
    public AlphaTransitionProperty(IIntTarget iIntTarget) {
        super(iIntTarget, -1);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public final boolean isValid() {
        return (getTargetObject() == null || ((Number) getStartValue()).intValue() == ((Number) getEndValue()).intValue()) ? false : true;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setProgress(float f) {
        int iIntValue;
        if (f <= 0.0f) {
            iIntValue = ((Number) getStartValue()).intValue();
        } else if (f >= 1.0f) {
            iIntValue = ((Number) getEndValue()).intValue();
        } else {
            iIntValue = (int) (((((Number) getEndValue()).intValue() - ((Number) getStartValue()).intValue()) * f) + ((Number) getStartValue()).floatValue());
        }
        setValue(iIntValue);
    }
}
