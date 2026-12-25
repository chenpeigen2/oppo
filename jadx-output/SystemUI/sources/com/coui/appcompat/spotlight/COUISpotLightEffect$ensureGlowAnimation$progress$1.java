package com.coui.appcompat.spotlight;

import androidx.dynamicanimation.animation.FloatPropertyCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUISpotLightEffect$ensureGlowAnimation$progress$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public void setValue(COUISpotLightEffect cOUISpotLightEffect, float f) {
        cOUISpotLightEffect.setProgress(f);
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public float getValue(COUISpotLightEffect cOUISpotLightEffect) {
        return cOUISpotLightEffect.getProgress();
    }
}
