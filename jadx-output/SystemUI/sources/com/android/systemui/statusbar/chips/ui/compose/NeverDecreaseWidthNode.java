package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NeverDecreaseWidthNode extends Modifier.Node implements LayoutModifierNode {
    private Density density;
    private Locale locale;
    public int minWidth;
    public int textLength;

    public NeverDecreaseWidthNode(Density density, Locale locale, int i) {
        this.density = density;
        this.locale = locale;
        this.textLength = i;
    }

    public final Density getDensity() {
        return this.density;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final int getTextLength() {
        return this.textLength;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.m4507constrainN9IONVI(ConstraintsKt.Constraints$default(this.minWidth, 0, 0, 0, 14), j));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        this.minWidth = Math.max(this.minWidth, width);
        NeverDecreaseWidthNode$$ExternalSyntheticLambda0 neverDecreaseWidthNode$$ExternalSyntheticLambda0 = new NeverDecreaseWidthNode$$ExternalSyntheticLambda0();
        neverDecreaseWidthNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, neverDecreaseWidthNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setDensity(Density density) {
        if (!Intrinsics.areEqual(this.density, density)) {
            this.minWidth = 0;
        }
        this.density = density;
    }

    public final void setLocale(Locale locale) {
        if (!Intrinsics.areEqual(this.locale, locale)) {
            this.minWidth = 0;
        }
        this.locale = locale;
    }

    public final void setTextLength(int i) {
        if (this.textLength != i) {
            this.minWidth = 0;
        }
        this.textLength = i;
    }
}
