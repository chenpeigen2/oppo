package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HideTextIfDoesNotFitNode extends Modifier.Node implements LayoutModifierNode {
    public float endPadding;
    public float maxTextWidth;
    public float startPadding;
    private String text;
    private TextMeasurer textMeasurer;
    private TextStyle textStyle;

    public HideTextIfDoesNotFitNode(String str, TextStyle textStyle, TextMeasurer textMeasurer, float f, float f2, float f3) {
        this.text = str;
        this.textStyle = textStyle;
        this.textMeasurer = textMeasurer;
        this.maxTextWidth = f;
        this.startPadding = f2;
        this.endPadding = f3;
    }

    /* renamed from: getEndPadding-D9Ej5fM, reason: not valid java name */
    public final float m6721getEndPaddingD9Ej5fM() {
        return this.endPadding;
    }

    /* renamed from: getMaxTextWidth-D9Ej5fM, reason: not valid java name */
    public final float m6722getMaxTextWidthD9Ej5fM() {
        return this.maxTextWidth;
    }

    /* renamed from: getStartPadding-D9Ej5fM, reason: not valid java name */
    public final float m6723getStartPaddingD9Ej5fM() {
        return this.startPadding;
    }

    public final String getText() {
        return this.text;
    }

    public final TextMeasurer getTextMeasurer() {
        return this.textMeasurer;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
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
        float fM4514constructorimpl = Dp.m4514constructorimpl(this.startPadding + this.endPadding);
        int iMin = Math.min(measureScope.mo233roundToPx0680j_4(this.maxTextWidth), Constraints.m4498getMaxWidthimpl(j) - measureScope.mo233roundToPx0680j_4(fM4514constructorimpl));
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int i = iMin < iM4500getMinWidthimpl ? iM4500getMinWidthimpl : iMin;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, i, 0, 0, 13, null));
        TextMeasurer textMeasurer = this.textMeasurer;
        if (((int) (textMeasurer.m4209measurewNUYSr0(this.text, this.textStyle, TextOverflow.Companion.m4484getClipgIe3tQ8(), (1012 & 8) != 0, Integer.MAX_VALUE, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), textMeasurer.defaultLayoutDirection, textMeasurer.defaultDensity, textMeasurer.defaultFontFamilyResolver, false).m4205getSizeYbymL2g() >> 32)) > i) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new HideTextIfDoesNotFitNode$$ExternalSyntheticLambda1(), 4, null);
        }
        int height = placeableMo3825measureBRTryo0.getHeight();
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(fM4514constructorimpl) + placeableMo3825measureBRTryo0.getWidth();
        HideTextIfDoesNotFitNode$$ExternalSyntheticLambda0 hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0 = new HideTextIfDoesNotFitNode$$ExternalSyntheticLambda0();
        hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMo233roundToPx0680j_4, height, null, hideTextIfDoesNotFitNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    /* renamed from: setEndPadding-0680j_4, reason: not valid java name */
    public final void m6724setEndPadding0680j_4(float f) {
        this.endPadding = f;
    }

    /* renamed from: setMaxTextWidth-0680j_4, reason: not valid java name */
    public final void m6725setMaxTextWidth0680j_4(float f) {
        this.maxTextWidth = f;
    }

    /* renamed from: setStartPadding-0680j_4, reason: not valid java name */
    public final void m6726setStartPadding0680j_4(float f) {
        this.startPadding = f;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextMeasurer(TextMeasurer textMeasurer) {
        this.textMeasurer = textMeasurer;
    }

    public final void setTextStyle(TextStyle textStyle) {
        this.textStyle = textStyle;
    }
}
