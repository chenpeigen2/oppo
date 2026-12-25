package com.android.launcher3.icons;

import android.util.FloatProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FastBitmapDrawable$Companion$SCALE$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(((FastBitmapDrawable) obj).scale);
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) obj;
        fastBitmapDrawable.scale = f;
        fastBitmapDrawable.invalidateSelf();
    }
}
