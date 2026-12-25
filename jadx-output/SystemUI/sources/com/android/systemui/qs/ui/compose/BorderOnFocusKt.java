package com.android.systemui.qs.ui.compose;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BorderOnFocusKt {
    /* renamed from: borderOnFocus-TIErZ5U, reason: not valid java name */
    public static final Modifier m6557borderOnFocusTIErZ5U(Modifier modifier, long j, CornerSize cornerSize, float f, float f2, float f3) {
        return modifier.then(new BorderOnFocusElement(j, cornerSize, f, f2, f3));
    }

    /* renamed from: borderOnFocus-TIErZ5U$default, reason: not valid java name */
    public static /* synthetic */ Modifier m6558borderOnFocusTIErZ5U$default(Modifier modifier, long j, CornerSize cornerSize, float f, float f2, int i) {
        float fM4514constructorimpl = Dp.m4514constructorimpl(3.0f);
        if ((i & 8) != 0) {
            f = Dp.m4514constructorimpl(2.0f);
        }
        if ((i & 16) != 0) {
            f2 = Dp.m4514constructorimpl(2.0f);
        }
        return m6557borderOnFocusTIErZ5U(modifier, j, cornerSize, fM4514constructorimpl, f, f2);
    }
}
