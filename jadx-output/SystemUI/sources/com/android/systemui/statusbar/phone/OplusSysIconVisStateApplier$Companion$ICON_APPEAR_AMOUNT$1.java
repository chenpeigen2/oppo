package com.android.systemui.statusbar.phone;

import android.util.FloatProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OplusSysIconVisStateApplier$Companion$ICON_APPEAR_AMOUNT$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(((VisStateIcon) obj).getAppearAmount());
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        ((VisStateIcon) obj).setAppearAmount(f);
    }
}
