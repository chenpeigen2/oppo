package com.oplus.systemui.qs.base.springtransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FloatTransitionProperty extends TransitionProperty {
    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setProgress(float f) {
        if (((Number) getStartValue()).floatValue() != ((Number) getInvalidValue()).floatValue() && ((Number) getEndValue()).floatValue() != ((Number) getInvalidValue()).floatValue()) {
            f = ((((Number) getEndValue()).floatValue() - ((Number) getStartValue()).floatValue()) * f) + ((Number) getStartValue()).floatValue();
        }
        setValue(Float.valueOf(f));
    }
}
