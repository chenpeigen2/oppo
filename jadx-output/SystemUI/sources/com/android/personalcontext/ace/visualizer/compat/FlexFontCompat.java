package com.android.personalcontext.ace.visualizer.compat;

import androidx.compose.material3.Typography;
import androidx.compose.ui.text.TextStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FlexFontCompat {
    default Typography flexFont(Typography typography, float f, float f2, int i, float f3) {
        return typography;
    }

    default TextStyle flexFont(TextStyle textStyle, int i, float f, float f2, int i2, float f3) {
        return textStyle;
    }
}
