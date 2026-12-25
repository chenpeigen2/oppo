package androidx.compose.material3;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultTooltipCaretShape implements Shape {
    public final long caretSize;

    public DefaultTooltipCaretShape(long j) {
        this.caretSize = j;
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        Path Path = AndroidPath_androidKt.Path();
        long j2 = this.caretSize;
        float fMo239toPx0680j_4 = density.mo239toPx0680j_4(DpSize.m4542getWidthD9Ej5fM(j2));
        float fMo239toPx0680j_42 = density.mo239toPx0680j_4(DpSize.m4540getHeightD9Ej5fM(j2));
        AndroidPath androidPath = (AndroidPath) Path;
        androidPath.moveTo(0.0f, 0.0f);
        androidPath.lineTo(fMo239toPx0680j_4 / 2.0f, 0.0f);
        androidPath.lineTo(0.0f, fMo239toPx0680j_42);
        androidPath.lineTo((-fMo239toPx0680j_4) / 2.0f, 0.0f);
        androidPath.close();
        return new Outline.Generic(androidPath);
    }

    /* renamed from: getCaretSize-MYxV2XQ, reason: not valid java name */
    public final long m1243getCaretSizeMYxV2XQ() {
        return this.caretSize;
    }
}
