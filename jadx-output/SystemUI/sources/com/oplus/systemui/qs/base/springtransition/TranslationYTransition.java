package com.oplus.systemui.qs.base.springtransition;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TranslationYTransition extends FloatViewTransitionProperty {
    public TranslationYTransition(View view) {
        super(view);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public Float getValue() {
        View view = (View) getTargetObject();
        return Float.valueOf(view != null ? view.getTranslationY() : Float.MIN_VALUE);
    }

    public void setValue(float f) {
        View view = (View) getTargetObject();
        if (view != null) {
            view.setTranslationY(f);
        }
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        setValue(((Number) obj).floatValue());
    }
}
