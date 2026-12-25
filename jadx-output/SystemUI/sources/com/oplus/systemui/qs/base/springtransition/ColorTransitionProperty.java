package com.oplus.systemui.qs.base.springtransition;

import androidx.core.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ColorTransitionProperty extends IntTransitionProperty {
    public ColorTransitionProperty(IIntTarget iIntTarget) {
        super(iIntTarget, 0);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public final boolean isValid() {
        return (getTargetObject() == null || ((Number) getStartValue()).intValue() == ((Number) getEndValue()).intValue()) ? false : true;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setProgress(float f) {
        setValue(ColorUtils.blendARGB(((Number) getStartValue()).intValue(), ((Number) getEndValue()).intValue(), f));
    }
}
