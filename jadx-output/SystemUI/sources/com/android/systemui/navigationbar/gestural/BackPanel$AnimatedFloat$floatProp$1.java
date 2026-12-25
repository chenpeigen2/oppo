package com.android.systemui.navigationbar.gestural;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.navigationbar.gestural.BackPanel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BackPanel$AnimatedFloat$floatProp$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return ((BackPanel.AnimatedFloat) obj).getPos();
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        ((BackPanel.AnimatedFloat) obj).setPos(f);
    }
}
