package androidx.compose.foundation.text;

import androidx.compose.foundation.internal.InlineClassHelperKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HeightInLinesNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode, ObserverModifierNode {
    public boolean dirty;
    private State fontResolutionState;
    public int maxLines;
    public int minLines;
    private TextStyle resolvedStyle;
    private TextStyle textStyle;
    public int precomputedMinLinesHeight = -1;
    public int precomputedMaxLinesHeight = -1;

    public HeightInLinesNode(TextStyle textStyle, int i, int i2) {
        this.textStyle = textStyle;
        this.minLines = i;
        this.maxLines = i2;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (this.dirty) {
            TextStyle textStyleRequireResolvedStyle = requireResolvedStyle();
            FontFamily.Resolver resolver = (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver());
            int iComputeSizeForDefaultText = (int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyleRequireResolvedStyle, measureScope, resolver, TextFieldDelegateKt.getEmptyTextReplacement(), 1) & 4294967295L);
            int iComputeSizeForDefaultText2 = ((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyleRequireResolvedStyle, measureScope, resolver, TextFieldDelegateKt.getEmptyTextReplacement() + '\n' + TextFieldDelegateKt.getEmptyTextReplacement(), 2) & 4294967295L)) - iComputeSizeForDefaultText;
            int i = this.minLines;
            this.precomputedMinLinesHeight = i == 1 ? -1 : ((i - 1) * iComputeSizeForDefaultText2) + iComputeSizeForDefaultText;
            int i2 = this.maxLines;
            this.precomputedMaxLinesHeight = i2 == Integer.MAX_VALUE ? -1 : ((i2 - 1) * iComputeSizeForDefaultText2) + iComputeSizeForDefaultText;
            this.dirty = false;
        }
        int i3 = this.precomputedMinLinesHeight;
        int iCoerceIn = i3 != -1 ? RangesKt___RangesKt.coerceIn(i3, Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j)) : Constraints.m4499getMinHeightimpl(j);
        int i4 = this.precomputedMaxLinesHeight;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, iCoerceIn, i4 != -1 ? RangesKt___RangesKt.coerceIn(i4, Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j)) : Constraints.m4497getMaxHeightimpl(j), 3, null));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        HeightInLinesNode$$ExternalSyntheticLambda2 heightInLinesNode$$ExternalSyntheticLambda2 = new HeightInLinesNode$$ExternalSyntheticLambda2();
        heightInLinesNode$$ExternalSyntheticLambda2.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, heightInLinesNode$$ExternalSyntheticLambda2, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        FontFamily.Resolver resolver = (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver());
        this.resolvedStyle = TextStyleKt.resolveDefaults(this.textStyle, DelegatableNodeKt.requireLayoutDirection(this));
        FontFamily fontFamily = requireResolvedStyle().getFontFamily();
        FontWeight fontWeight = requireResolvedStyle().getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontStyle fontStyleM4237getFontStyle4Lr2A7w = requireResolvedStyle().m4237getFontStyle4Lr2A7w();
        int iM4279getNormal_LCdwA = fontStyleM4237getFontStyle4Lr2A7w != null ? fontStyleM4237getFontStyle4Lr2A7w.value : FontStyle.Companion.m4279getNormal_LCdwA();
        FontSynthesis fontSynthesisM4238getFontSynthesisZQGJjVo = requireResolvedStyle().m4238getFontSynthesisZQGJjVo();
        this.fontResolutionState = resolver.mo4262resolveDPcqOEQ(fontFamily, fontWeight, iM4279getNormal_LCdwA, fontSynthesisM4238getFontSynthesisZQGJjVo != null ? fontSynthesisM4238getFontSynthesisZQGJjVo.value : FontSynthesis.Companion.m4282getAllGVVA2EU());
        HeightInLinesNode$$ExternalSyntheticLambda0 heightInLinesNode$$ExternalSyntheticLambda0 = new HeightInLinesNode$$ExternalSyntheticLambda0(0);
        heightInLinesNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, heightInLinesNode$$ExternalSyntheticLambda0);
        this.dirty = true;
    }

    @Override // androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onDensityChange() {
        this.dirty = true;
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.resolvedStyle = null;
        this.fontResolutionState = null;
        this.dirty = false;
    }

    @Override // androidx.compose.ui.node.DelegatableNode
    public final void onLayoutDirectionChange() {
        this.resolvedStyle = TextStyleKt.resolveDefaults(this.textStyle, DelegatableNodeKt.requireLayoutDirection(this));
        this.dirty = true;
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        if (this.fontResolutionState != null) {
            HeightInLinesNode$$ExternalSyntheticLambda0 heightInLinesNode$$ExternalSyntheticLambda0 = new HeightInLinesNode$$ExternalSyntheticLambda0(1);
            heightInLinesNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ObserverModifierNodeKt.observeReads(this, heightInLinesNode$$ExternalSyntheticLambda0);
        }
        this.dirty = true;
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    public final State requireFontResolutionState() {
        State state = this.fontResolutionState;
        if (state != null) {
            return state;
        }
        throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Font resolution state is not set.");
    }

    public final TextStyle requireResolvedStyle() {
        TextStyle textStyle = this.resolvedStyle;
        if (textStyle != null) {
            return textStyle;
        }
        throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Resolved style is not set.");
    }

    public final void update(TextStyle textStyle, int i, int i2) {
        if (Intrinsics.areEqual(this.textStyle, textStyle) && this.minLines == i && this.maxLines == i2) {
            return;
        }
        this.textStyle = textStyle;
        this.minLines = i;
        this.maxLines = i2;
        this.resolvedStyle = TextStyleKt.resolveDefaults(textStyle, DelegatableNodeKt.requireLayoutDirection(this));
        this.dirty = true;
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }
}
