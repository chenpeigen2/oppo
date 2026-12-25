package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SliderPercentageKt {
    public static final Modifier sliderPercentage(Modifier modifier, Function0 function0) {
        return modifier.then(new SliderPercentageElement(function0));
    }
}
