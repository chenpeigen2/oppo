package com.oplus.systemui.qs.base.shareanimation;

import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FadeXShareTransitionProperty extends FadeShareTransitionProperty {
    public FadeXShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.FadeShareTransitionProperty
    public final void setProgress(float f, float f2, float f3, float f4) {
        if (((Number) getInvalidValue()).floatValue() == f4) {
            f4 = ((Number) (((Number) getValue()).floatValue() == ((Number) getInvalidValue()).floatValue() ? getDefValue() : getValue())).floatValue();
        }
        if (-1.0f == f2) {
            return;
        }
        setValue(Float.valueOf(((f - f4) * f2) + f4));
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.FadeShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setProgress(float f, float f2, Object obj, Object obj2) {
        setProgress(((Number) obj).floatValue(), f, f2, ((Number) obj2).floatValue());
    }
}
