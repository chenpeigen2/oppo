package com.oplus.systemui.statusbar.seeding.anim;

import android.util.FloatProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CoordAnimIcon$Companion$TRANS_X_FOR_COORD$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(((CoordAnimIcon) obj).getTransXForCoord());
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        ((CoordAnimIcon) obj).setTransXForCoord(f);
    }
}
