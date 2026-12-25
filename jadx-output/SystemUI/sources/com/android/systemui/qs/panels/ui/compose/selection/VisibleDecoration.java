package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VisibleDecoration implements Decoration {
    public final float alpha;
    public final float angle;
    public final float borderAlpha;
    public final long color;
    public final float iconAlpha;
    public final long offset;
    public final float rippleRadius;
    public final long size;

    public VisibleDecoration(float f, float f2, float f3, long j, float f4, long j2, long j3, float f5) {
        this.alpha = f;
        this.iconAlpha = f2;
        this.borderAlpha = f3;
        this.size = j;
        this.rippleRadius = f4;
        this.offset = j2;
        this.color = j3;
        this.angle = f5;
    }

    /* renamed from: copy-swWTifw, reason: not valid java name */
    public final VisibleDecoration m6481copyswWTifw(float f, float f2, float f3, long j, float f4, long j2, long j3, float f5) {
        return new VisibleDecoration(f, f2, f3, j, f4, j2, j3, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleDecoration)) {
            return false;
        }
        VisibleDecoration visibleDecoration = (VisibleDecoration) obj;
        if (Float.compare(this.alpha, visibleDecoration.alpha) != 0 || Float.compare(this.iconAlpha, visibleDecoration.iconAlpha) != 0 || Float.compare(this.borderAlpha, visibleDecoration.borderAlpha) != 0 || !Size.m2872equalsimpl0(this.size, visibleDecoration.size) || !Dp.m4515equalsimpl0(this.rippleRadius, visibleDecoration.rippleRadius) || !Offset.m2831equalsimpl0(this.offset, visibleDecoration.offset)) {
            return false;
        }
        long j = visibleDecoration.color;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.color, j) && Float.compare(this.angle, visibleDecoration.angle) == 0;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public float getAlpha() {
        return this.alpha;
    }

    public final float getAngle() {
        return this.angle;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public float getBorderAlpha() {
        return this.borderAlpha;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m6482getColor0d7_KjU() {
        return this.color;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public float getIconAlpha() {
        return this.iconAlpha;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* renamed from: getOffset-F1C5BW0 */
    public long mo6468getOffsetF1C5BW0() {
        return this.offset;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* renamed from: getRippleRadius-D9Ej5fM */
    public float mo6469getRippleRadiusD9Ej5fM() {
        return this.rippleRadius;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* renamed from: getSize-NH-jbRc */
    public long mo6470getSizeNHjbRc() {
        return this.size;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.borderAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.iconAlpha, Float.hashCode(this.alpha) * 31, 31), 31), 31, this.size);
        Dp.Companion companion = Dp.Companion;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.rippleRadius, iM, 31), 31, this.offset);
        Color.Companion companion2 = Color.Companion;
        return Float.hashCode(this.angle) + ChangeSize$$ExternalSyntheticOutline0.m(iM2, 31, this.color);
    }

    public String toString() {
        String strM2875toStringimpl = Size.m2875toStringimpl(this.size);
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.rippleRadius);
        String strM2837toStringimpl = Offset.m2837toStringimpl(this.offset);
        String strM3003toStringimpl = Color.m3003toStringimpl(this.color);
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("VisibleDecoration(alpha=", this.alpha, ", iconAlpha=", this.iconAlpha, ", borderAlpha=");
        sbM.append(this.borderAlpha);
        sbM.append(", size=");
        sbM.append(strM2875toStringimpl);
        sbM.append(", rippleRadius=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl, ", offset=", strM2837toStringimpl, ", color=");
        sbM.append(strM3003toStringimpl);
        sbM.append(", angle=");
        sbM.append(this.angle);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ VisibleDecoration(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this(1.0f, f, f2, j, f3, j2, j3, f4);
    }
}
