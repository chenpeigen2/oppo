package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.relocation.BringIntoViewRequesterNode;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldTextLayoutModifierNode extends DelegatingNode implements LayoutModifierNode, GlobalPositionAwareModifierNode, CompositionLocalConsumerModifierNode {
    private Map<AlignmentLine, Integer> baselineCache;
    private final BringIntoViewRequesterNode bringIntoViewRequesterNode;
    public boolean singleLine;
    private TextLayoutState textLayoutState;

    public TextFieldTextLayoutModifierNode(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z, Function2 function2, KeyboardOptions keyboardOptions) {
        this.textLayoutState = textLayoutState;
        this.singleLine = z;
        this.bringIntoViewRequesterNode = (BringIntoViewRequesterNode) delegate(new BringIntoViewRequesterNode(textLayoutState.getBringIntoViewRequester()));
        this.textLayoutState.setOnTextLayout(function2);
        TextLayoutState textLayoutState2 = this.textLayoutState;
        boolean z2 = this.singleLine;
        textLayoutState2.updateNonMeasureInputs(transformedTextFieldState, textStyle, z2, !z2, keyboardOptions);
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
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
        TextLayoutResult textLayoutResultM875layoutWithNewMeasureInputshBUhpc = this.textLayoutState.m875layoutWithNewMeasureInputshBUhpc(measureScope, measureScope.getLayoutDirection(), (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver()), j);
        Constraints.Companion companion = Constraints.Companion;
        int iM4205getSizeYbymL2g = (int) (textLayoutResultM875layoutWithNewMeasureInputshBUhpc.m4205getSizeYbymL2g() >> 32);
        int iM4205getSizeYbymL2g2 = (int) (textLayoutResultM875layoutWithNewMeasureInputshBUhpc.m4205getSizeYbymL2g() >> 32);
        int iM4205getSizeYbymL2g3 = (int) (textLayoutResultM875layoutWithNewMeasureInputshBUhpc.m4205getSizeYbymL2g() & 4294967295L);
        int iM4205getSizeYbymL2g4 = (int) (textLayoutResultM875layoutWithNewMeasureInputshBUhpc.m4205getSizeYbymL2g() & 4294967295L);
        companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4503fitPrioritizingWidthZbe2FdA(iM4205getSizeYbymL2g, iM4205getSizeYbymL2g2, iM4205getSizeYbymL2g3, iM4205getSizeYbymL2g4));
        this.textLayoutState.m876setMinHeightForSingleLineField0680j_4(this.singleLine ? measureScope.mo236toDpu2uoSUM(TextDelegateKt.ceilToIntPx(textLayoutResultM875layoutWithNewMeasureInputshBUhpc.getLineBottom(0))) : Dp.m4514constructorimpl(0.0f));
        Map<AlignmentLine, Integer> linkedHashMap = this.baselineCache;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResultM875layoutWithNewMeasureInputshBUhpc.getFirstBaseline())));
        linkedHashMap.put(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResultM875layoutWithNewMeasureInputshBUhpc.getLastBaseline())));
        this.baselineCache = linkedHashMap;
        int iM4205getSizeYbymL2g5 = (int) (textLayoutResultM875layoutWithNewMeasureInputshBUhpc.m4205getSizeYbymL2g() >> 32);
        int iM4205getSizeYbymL2g6 = (int) (textLayoutResultM875layoutWithNewMeasureInputshBUhpc.m4205getSizeYbymL2g() & 4294967295L);
        Map<AlignmentLine, Integer> map = this.baselineCache;
        map.getClass();
        TextFieldTextLayoutModifierNode$$ExternalSyntheticLambda0 textFieldTextLayoutModifierNode$$ExternalSyntheticLambda0 = new TextFieldTextLayoutModifierNode$$ExternalSyntheticLambda0();
        textFieldTextLayoutModifierNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return measureScope.layout(iM4205getSizeYbymL2g5, iM4205getSizeYbymL2g6, map, textFieldTextLayoutModifierNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        this.textLayoutState.setTextLayoutNodeCoordinates(layoutCoordinates);
    }

    public final void updateNode(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z, Function2 function2, KeyboardOptions keyboardOptions) {
        TextLayoutState textLayoutState2 = this.textLayoutState;
        this.textLayoutState = textLayoutState;
        textLayoutState.setOnTextLayout(function2);
        this.singleLine = z;
        this.textLayoutState.updateNonMeasureInputs(transformedTextFieldState, textStyle, z, !z, keyboardOptions);
        if (Intrinsics.areEqual(textLayoutState2, textLayoutState)) {
            return;
        }
        this.bringIntoViewRequesterNode.updateRequester(textLayoutState.getBringIntoViewRequester());
    }
}
