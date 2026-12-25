package com.coui.appcompat.spotlight;

import androidx.dynamicanimation.animation.FloatPropertyCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUISpotLightEffect$ensureFollowHandAnimation$followHandY$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public void setValue(COUISpotLightEffect cOUISpotLightEffect, float f) {
        cOUISpotLightEffect.setPositionY(f);
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public float getValue(COUISpotLightEffect cOUISpotLightEffect) {
        return cOUISpotLightEffect.getPositionY();
    }
}
