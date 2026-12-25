package com.oplus.systemui.notification.lockscreen.seedling;

import android.util.IntProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImmersiveViewEntry$Companion$IMMERSIVE_PROPERTY$1 extends IntProperty {
    @Override // android.util.Property
    public final Integer get(Object obj) {
        return Integer.valueOf(((ImmersiveViewEntry) obj).getImmersiveState());
    }

    @Override // android.util.IntProperty
    public final void setValue(Object obj, int i) {
        ((ImmersiveViewEntry) obj).setImmersiveState(i);
    }
}
