package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HideTextIfDoesNotFitElementKt {
    /* renamed from: hideTextIfDoesNotFit-10urn00, reason: not valid java name */
    public static final Modifier m6720hideTextIfDoesNotFit10urn00(Modifier modifier, String str, TextStyle textStyle, TextMeasurer textMeasurer, float f, float f2, float f3) {
        return modifier.then(new HideTextIfDoesNotFitElement(str, textStyle, textMeasurer, f, f2, f3));
    }
}
