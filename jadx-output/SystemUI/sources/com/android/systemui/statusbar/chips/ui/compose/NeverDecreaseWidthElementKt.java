package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NeverDecreaseWidthElementKt {
    public static final Modifier neverDecreaseWidth(Modifier modifier, Density density, Locale locale, int i) {
        return modifier.then(new NeverDecreaseWidthElement(density, locale, i));
    }
}
