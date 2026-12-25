package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.graphics.ColorMatrix;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Colors {
    public static final Colors INSTANCE = new Colors();
    private static final Lazy DisabledColorFilter$delegate = LazyKt__LazyJVMKt.lazy(Colors$DisabledColorFilter$2.INSTANCE);

    /* renamed from: getDisabledColorFilter-p10-uLo, reason: not valid java name */
    public final float[] m5600getDisabledColorFilterp10uLo() {
        return ((ColorMatrix) DisabledColorFilter$delegate.getValue()).m3046unboximpl();
    }
}
