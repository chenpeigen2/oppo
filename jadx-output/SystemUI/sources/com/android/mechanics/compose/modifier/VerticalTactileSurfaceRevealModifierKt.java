package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class VerticalTactileSurfaceRevealModifierKt {
    public static final Modifier verticalTactileSurfaceReveal(Modifier modifier, float f, VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect, String str) {
        return modifier.then(new VerticalTactileSurfaceRevealElement(f, verticalTactileSurfaceRevealEffect, str, null));
    }

    public static final Modifier verticalTactileSurfaceReveal(Modifier modifier, float f, VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect, String str, AnimatedValuesForTests animatedValuesForTests) {
        return modifier.then(new VerticalTactileSurfaceRevealElement(f, verticalTactileSurfaceRevealEffect, str, animatedValuesForTests));
    }
}
