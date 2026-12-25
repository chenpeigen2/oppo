package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MinimumInteractiveModifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    private Map<AlignmentLine, Integer> alignmentLinesCache;

    private final Map<AlignmentLine, Integer> getAlignmentLinesCache() {
        Map<AlignmentLine, Integer> map = this.alignmentLinesCache;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        this.alignmentLinesCache = linkedHashMap;
        return linkedHashMap;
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
        float f = ((Dp) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize())).value;
        float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        if (f < fM4514constructorimpl) {
            f = fM4514constructorimpl;
        }
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(f);
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        boolean z = this.isAttached && !Float.isNaN(fM4514constructorimpl2) && Dp.m4513compareTo0680j_4(fM4514constructorimpl2, Dp.m4514constructorimpl(0.0f)) > 0;
        int iMo233roundToPx0680j_4 = !Float.isNaN(fM4514constructorimpl2) ? measureScope.mo233roundToPx0680j_4(fM4514constructorimpl2) : 0;
        int iMax = z ? Math.max(placeableMo3825measureBRTryo0.getWidth(), iMo233roundToPx0680j_4) : placeableMo3825measureBRTryo0.getWidth();
        int iMax2 = z ? Math.max(placeableMo3825measureBRTryo0.getHeight(), iMo233roundToPx0680j_4) : placeableMo3825measureBRTryo0.getHeight();
        if (z) {
            Map<AlignmentLine, Integer> alignmentLinesCache = getAlignmentLinesCache();
            VerticalAlignmentLine minimumInteractiveLeftAlignmentLine = InteractiveComponentSizeKt.getMinimumInteractiveLeftAlignmentLine();
            int iRound = Math.round((iMo233roundToPx0680j_4 - placeableMo3825measureBRTryo0.getWidth()) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            alignmentLinesCache.put(minimumInteractiveLeftAlignmentLine, Integer.valueOf(iRound));
            HorizontalAlignmentLine minimumInteractiveTopAlignmentLine = InteractiveComponentSizeKt.getMinimumInteractiveTopAlignmentLine();
            int iRound2 = Math.round((iMo233roundToPx0680j_4 - placeableMo3825measureBRTryo0.getHeight()) / 2.0f);
            alignmentLinesCache.put(minimumInteractiveTopAlignmentLine, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map<AlignmentLine, Integer> mapEmptyMap = this.alignmentLinesCache;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        MinimumInteractiveModifierNode$$ExternalSyntheticLambda0 minimumInteractiveModifierNode$$ExternalSyntheticLambda0 = new MinimumInteractiveModifierNode$$ExternalSyntheticLambda0();
        minimumInteractiveModifierNode$$ExternalSyntheticLambda0.f$0 = iMax;
        minimumInteractiveModifierNode$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo0;
        minimumInteractiveModifierNode$$ExternalSyntheticLambda0.f$2 = iMax2;
        VarHandle.storeStoreFence();
        return measureScope.layout(iMax, iMax2, mapEmptyMap, minimumInteractiveModifierNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }
}
