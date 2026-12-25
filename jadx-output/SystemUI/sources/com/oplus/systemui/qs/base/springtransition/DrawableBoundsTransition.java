package com.oplus.systemui.qs.base.springtransition;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DrawableBoundsTransition extends RectTransitionProperty {
    public DrawableBoundsTransition(Drawable drawable) {
        super(drawable, new Rect());
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public Rect getValue() {
        Drawable drawable = (Drawable) getTargetObject();
        if (drawable != null) {
            getTmpRect().set(drawable.getBounds());
            Rect tmpRect = getTmpRect();
            if (tmpRect != null) {
                return tmpRect;
            }
        }
        return (Rect) getInvalidValue();
    }

    @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
    public void setValue(Rect rect) {
        Drawable drawable;
        if (!rect.isValid() || (drawable = (Drawable) getTargetObject()) == null) {
            return;
        }
        drawable.setBounds(rect.left, rect.top, rect.right, rect.bottom);
    }
}
