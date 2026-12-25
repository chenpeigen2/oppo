package com.android.compose.layout;

import android.graphics.Point;
import android.util.Log;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContainerConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ContainerConfig";
    public float maxLongEdge;
    public float maxShortEdge;
    public float minLongEdge;
    public float minShortEdge;
    public float sizeFraction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: calculateContainerPlacement-m8Kt_7k, reason: not valid java name */
    public final ContainerPlacement m4962calculateContainerPlacementm8Kt_7k(Density density, long j, ContainerLayout containerLayout, int i, int i2) {
        long jConstraints;
        Point point;
        float f = this.maxShortEdge;
        float f2 = this.maxLongEdge;
        float f3 = this.minShortEdge;
        float f4 = this.minLongEdge;
        int iOrdinal = containerLayout.ordinal();
        if (iOrdinal == 0) {
            jConstraints = ConstraintsKt.Constraints(density.mo233roundToPx0680j_4(f4), density.mo233roundToPx0680j_4(f2), density.mo233roundToPx0680j_4(f3), density.mo233roundToPx0680j_4(f));
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            jConstraints = ConstraintsKt.Constraints(density.mo233roundToPx0680j_4(f3), density.mo233roundToPx0680j_4(f), density.mo233roundToPx0680j_4(f4), density.mo233roundToPx0680j_4(f2));
        }
        float fM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        float f5 = this.sizeFraction;
        long jMin = (Math.min(RangesKt___RangesKt.coerceIn((int) (fM4498getMaxWidthimpl * f5), Constraints.m4500getMinWidthimpl(jConstraints), Constraints.m4498getMaxWidthimpl(jConstraints)), Constraints.m4498getMaxWidthimpl(j)) << 32) | (Math.min(RangesKt___RangesKt.coerceIn((int) (Constraints.m4497getMaxHeightimpl(j) * f5), Constraints.m4499getMinHeightimpl(jConstraints), Constraints.m4497getMaxHeightimpl(jConstraints)), Constraints.m4497getMaxHeightimpl(j) - (i2 + i)) & 4294967295L);
        if (Constraints.m4494getHasBoundedWidthimpl(j) && Constraints.m4493getHasBoundedHeightimpl(j)) {
            int iM4498getMaxWidthimpl = (Constraints.m4498getMaxWidthimpl(j) - ((int) (jMin >> 32))) / 2;
            int iM4497getMaxHeightimpl = (Constraints.m4497getMaxHeightimpl(j) - ((int) (jMin & 4294967295L))) / 2;
            if (i > iM4497getMaxHeightimpl) {
                i2 = iM4497getMaxHeightimpl - (i - iM4497getMaxHeightimpl);
            } else if (i2 <= iM4497getMaxHeightimpl) {
                i2 = iM4497getMaxHeightimpl;
            }
            point = new Point(iM4498getMaxWidthimpl, i2);
        } else {
            Log.w(TAG, "Container can be placed only in bounded constraints, are " + Constraints.m4501toStringimpl(j));
            point = new Point(0, 0);
        }
        return new ContainerPlacement(jMin, point);
    }

    /* renamed from: getMaxLongEdge-D9Ej5fM, reason: not valid java name */
    public final float m4963getMaxLongEdgeD9Ej5fM() {
        return this.maxLongEdge;
    }

    /* renamed from: getMaxShortEdge-D9Ej5fM, reason: not valid java name */
    public final float m4964getMaxShortEdgeD9Ej5fM() {
        return this.maxShortEdge;
    }

    /* renamed from: getMinLongEdge-D9Ej5fM, reason: not valid java name */
    public final float m4965getMinLongEdgeD9Ej5fM() {
        return this.minLongEdge;
    }

    /* renamed from: getMinShortEdge-D9Ej5fM, reason: not valid java name */
    public final float m4966getMinShortEdgeD9Ej5fM() {
        return this.minShortEdge;
    }

    public final float getSizeFraction() {
        return this.sizeFraction;
    }
}
