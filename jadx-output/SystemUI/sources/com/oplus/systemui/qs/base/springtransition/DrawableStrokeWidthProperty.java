package com.oplus.systemui.qs.base.springtransition;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DrawableStrokeWidthProperty extends DrawableTransitionProperty {
    public DrawableStrokeWidthProperty(Drawable drawable) {
        super(drawable, Float.valueOf(Float.MIN_VALUE));
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public Float getValue() {
        Object targetObject = getTargetObject();
        IStrokeWidthModifier iStrokeWidthModifier = targetObject instanceof IStrokeWidthModifier ? (IStrokeWidthModifier) targetObject : null;
        return Float.valueOf(iStrokeWidthModifier != null ? iStrokeWidthModifier.getStrokeWidth() : ((Number) getInvalidValue()).floatValue());
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setProgress(float f) {
        setValue(((((Number) getEndValue()).floatValue() - ((Number) getStartValue()).floatValue()) * f) + ((Number) getStartValue()).floatValue());
    }

    public void setValue(float f) {
        Object targetObject = getTargetObject();
        IStrokeWidthModifier iStrokeWidthModifier = targetObject instanceof IStrokeWidthModifier ? (IStrokeWidthModifier) targetObject : null;
        if (iStrokeWidthModifier != null) {
            iStrokeWidthModifier.setStrokeWidth(f);
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        setValue(((Number) obj).floatValue());
    }
}
