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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSizeNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    private State fontResolutionState;
    private TextFieldSize minSizeState;
    private final TextStyle style;

    public TextFieldSizeNode(TextStyle textStyle) {
        this.style = textStyle;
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
        TextFieldSize textFieldSize = this.minSizeState;
        if (textFieldSize == null) {
            throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Min size state is not set.");
        }
        State state = this.fontResolutionState;
        if (state == null) {
            throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Font resolution state is not set.");
        }
        long jM778cachedMinSizeOrComputeMinSizeYEO4UFw = textFieldSize.m778cachedMinSizeOrComputeMinSizeYEO4UFw(state.getValue());
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.m4507constrainN9IONVI(j, ConstraintsKt.Constraints$default((int) (jM778cachedMinSizeOrComputeMinSizeYEO4UFw >> 32), 0, (int) (jM778cachedMinSizeOrComputeMinSizeYEO4UFw & 4294967295L), 0, 10)));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        TextFieldSizeNode$$ExternalSyntheticLambda0 textFieldSizeNode$$ExternalSyntheticLambda0 = new TextFieldSizeNode$$ExternalSyntheticLambda0();
        textFieldSizeNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, textFieldSizeNode$$ExternalSyntheticLambda0, 4, null);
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
        TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(this.style, DelegatableNodeKt.requireLayoutDirection(this));
        FontFamily.Resolver resolver = (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver());
        updateFontResolutionState(textStyleResolveDefaults, resolver);
        LayoutDirection layoutDirectionRequireLayoutDirection = DelegatableNodeKt.requireLayoutDirection(this);
        Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
        State state = this.fontResolutionState;
        if (state == null) {
            throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Font resolution state is not set.");
        }
        this.minSizeState = new TextFieldSize(layoutDirectionRequireLayoutDirection, densityRequireDensity, resolver, textStyleResolveDefaults, state.getValue());
    }

    @Override // androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onDensityChange() {
        TextFieldSize textFieldSize = this.minSizeState;
        if (textFieldSize != null) {
            TextFieldSize.update$default(textFieldSize, null, DelegatableNodeKt.requireDensity(this), null, 29);
        }
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.fontResolutionState = null;
        this.minSizeState = null;
    }

    @Override // androidx.compose.ui.node.DelegatableNode
    public final void onLayoutDirectionChange() {
        TextFieldSize textFieldSize = this.minSizeState;
        if (textFieldSize != null) {
            TextFieldSize.update$default(textFieldSize, DelegatableNodeKt.requireLayoutDirection(this), null, null, 30);
        }
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    public final void update(TextStyle textStyle) {
        TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(textStyle, DelegatableNodeKt.requireLayoutDirection(this));
        updateFontResolutionState(textStyleResolveDefaults, (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver()));
        TextFieldSize textFieldSize = this.minSizeState;
        if (textFieldSize == null) {
            throw InlineClassHelperKt$$ExternalSyntheticOutline0.m("Min size state is not set.");
        }
        TextFieldSize.update$default(textFieldSize, null, null, textStyleResolveDefaults, 23);
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }

    public final void updateFontResolutionState(TextStyle textStyle, FontFamily.Resolver resolver) {
        FontFamily fontFamily = textStyle.getFontFamily();
        FontWeight fontWeight = textStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontStyle fontStyleM4237getFontStyle4Lr2A7w = textStyle.m4237getFontStyle4Lr2A7w();
        int iM4279getNormal_LCdwA = fontStyleM4237getFontStyle4Lr2A7w != null ? fontStyleM4237getFontStyle4Lr2A7w.value : FontStyle.Companion.m4279getNormal_LCdwA();
        FontSynthesis fontSynthesisM4238getFontSynthesisZQGJjVo = textStyle.m4238getFontSynthesisZQGJjVo();
        this.fontResolutionState = resolver.mo4262resolveDPcqOEQ(fontFamily, fontWeight, iM4279getNormal_LCdwA, fontSynthesisM4238getFontSynthesisZQGJjVo != null ? fontSynthesisM4238getFontSynthesisZQGJjVo.value : FontSynthesis.Companion.m4282getAllGVVA2EU());
        LayoutModifierNodeKt.invalidateMeasurement(this);
    }
}
