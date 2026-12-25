package com.oplus.systemui.qs.base.springtransition;

import android.graphics.drawable.Drawable;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DrawableAlphaPropertyKt$DRAWABLE_ALPHA$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return DrawableAlphaProperty.Companion.getAlphaFromDrawable((Drawable) obj, Integer.MIN_VALUE) / 255.0f;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            drawable.setAlpha(RangesKt___RangesKt.coerceIn((int) (255.0f * f), 0, 255));
        }
    }
}
