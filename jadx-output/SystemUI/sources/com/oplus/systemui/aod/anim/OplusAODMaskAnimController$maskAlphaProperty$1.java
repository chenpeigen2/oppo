package com.oplus.systemui.aod.anim;

import android.util.Property;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAODMaskAnimController$maskAlphaProperty$1 extends Property {
    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((View) obj).getAlpha());
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (fFloatValue > 0.95f) {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }
}
