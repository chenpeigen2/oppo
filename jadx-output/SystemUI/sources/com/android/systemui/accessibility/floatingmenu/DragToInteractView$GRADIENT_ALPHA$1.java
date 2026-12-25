package com.android.systemui.accessibility.floatingmenu;

import android.graphics.drawable.GradientDrawable;
import android.util.IntProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragToInteractView$GRADIENT_ALPHA$1 extends IntProperty {
    @Override // android.util.Property
    public final Integer get(Object obj) {
        return Integer.valueOf(((GradientDrawable) obj).getAlpha());
    }

    @Override // android.util.IntProperty
    public final void setValue(Object obj, int i) {
        ((GradientDrawable) obj).setAlpha(i);
    }
}
