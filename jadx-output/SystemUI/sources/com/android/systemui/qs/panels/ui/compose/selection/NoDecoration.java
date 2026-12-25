package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoDecoration implements Decoration {
    public static final NoDecoration INSTANCE = new NoDecoration();
    public static final long size = Size.Companion.m2879getZeroNHjbRc();
    public static final float rippleRadius = Dp.m4514constructorimpl(0.0f);
    public static final long offset = Offset.Companion.m2843getZeroF1C5BW0();

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NoDecoration);
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public float getAlpha() {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public float getBorderAlpha() {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public float getIconAlpha() {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* renamed from: getOffset-F1C5BW0 */
    public long mo6468getOffsetF1C5BW0() {
        return offset;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* renamed from: getRippleRadius-D9Ej5fM */
    public float mo6469getRippleRadiusD9Ej5fM() {
        return rippleRadius;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* renamed from: getSize-NH-jbRc */
    public long mo6470getSizeNHjbRc() {
        return size;
    }

    public final int hashCode() {
        return 1763511063;
    }

    public String toString() {
        return "NoDecoration";
    }
}
