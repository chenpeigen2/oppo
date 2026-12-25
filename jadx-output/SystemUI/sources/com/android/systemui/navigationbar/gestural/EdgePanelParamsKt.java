package com.android.systemui.navigationbar.gestural;

import androidx.dynamicanimation.animation.SpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class EdgePanelParamsKt {
    public static final SpringForce createSpring(float f, float f2) {
        return new SpringForce().setStiffness(f).setDampingRatio(f2);
    }
}
