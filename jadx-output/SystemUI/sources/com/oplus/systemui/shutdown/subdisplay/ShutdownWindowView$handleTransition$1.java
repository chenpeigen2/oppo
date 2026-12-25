package com.oplus.systemui.shutdown.subdisplay;

import androidx.dynamicanimation.animation.FloatPropertyCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownWindowView$handleTransition$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return ((ShutdownView) obj).getHandleTransition();
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        ((ShutdownView) obj).setHandleTransition(f);
    }
}
