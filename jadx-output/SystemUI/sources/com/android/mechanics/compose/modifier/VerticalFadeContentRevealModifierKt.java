package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class VerticalFadeContentRevealModifierKt {
    public static final Modifier verticalFadeContentReveal(Modifier modifier, float f, String str) {
        return modifier.then(new FadeContentRevealElement(f, str));
    }
}
