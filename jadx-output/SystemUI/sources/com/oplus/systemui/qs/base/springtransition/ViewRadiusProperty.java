package com.oplus.systemui.qs.base.springtransition;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ViewRadiusProperty extends ViewTransitionProperty {
    public ViewRadiusProperty(View view) {
        super(view, Float.valueOf(0.0f));
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public Float getValue() {
        Object targetObject = getTargetObject();
        IRadiusModifier iRadiusModifier = targetObject instanceof IRadiusModifier ? (IRadiusModifier) targetObject : null;
        return Float.valueOf(iRadiusModifier != null ? iRadiusModifier.getTransitionRadius() : ((Number) getInvalidValue()).floatValue());
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setProgress(float f) {
        setValue(((((Number) getEndValue()).floatValue() - ((Number) getStartValue()).floatValue()) * f) + ((Number) getStartValue()).floatValue());
    }

    public void setValue(float f) {
        Object targetObject = getTargetObject();
        IRadiusModifier iRadiusModifier = targetObject instanceof IRadiusModifier ? (IRadiusModifier) targetObject : null;
        if (iRadiusModifier != null) {
            iRadiusModifier.setTransitionRadius(f);
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        setValue(((Number) obj).floatValue());
    }
}
