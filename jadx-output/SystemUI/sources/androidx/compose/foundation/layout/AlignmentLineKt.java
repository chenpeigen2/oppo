package androidx.compose.foundation.layout;

import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AlignmentLineKt {
    /* renamed from: access$alignmentLineOffsetMeasure-tjqqzMA, reason: not valid java name */
    public static final MeasureResult m367access$alignmentLineOffsetMeasuretjqqzMA(MeasureScope measureScope, AlignmentLine alignmentLine, float f, float f2, Measurable measurable, long j) {
        boolean z = alignmentLine instanceof HorizontalAlignmentLine;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(z ? Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 11, null) : Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
        int i = placeableMo3825measureBRTryo0.get(alignmentLine);
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        int height = z ? placeableMo3825measureBRTryo0.getHeight() : placeableMo3825measureBRTryo0.getWidth();
        int iM4497getMaxHeightimpl = (z ? Constraints.m4497getMaxHeightimpl(j) : Constraints.m4498getMaxWidthimpl(j)) - height;
        int iCoerceIn = RangesKt___RangesKt.coerceIn((!Float.isNaN(f) ? measureScope.mo233roundToPx0680j_4(f) : 0) - i, 0, iM4497getMaxHeightimpl);
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(((!Float.isNaN(f2) ? measureScope.mo233roundToPx0680j_4(f2) : 0) - height) + i, 0, iM4497getMaxHeightimpl - iCoerceIn);
        int width = z ? placeableMo3825measureBRTryo0.getWidth() : Math.max(placeableMo3825measureBRTryo0.getWidth() + iCoerceIn + iCoerceIn2, Constraints.m4500getMinWidthimpl(j));
        int iMax = z ? Math.max(placeableMo3825measureBRTryo0.getHeight() + iCoerceIn + iCoerceIn2, Constraints.m4499getMinHeightimpl(j)) : placeableMo3825measureBRTryo0.getHeight();
        AlignmentLineKt$$ExternalSyntheticLambda0 alignmentLineKt$$ExternalSyntheticLambda0 = new AlignmentLineKt$$ExternalSyntheticLambda0();
        alignmentLineKt$$ExternalSyntheticLambda0.f$0 = alignmentLine;
        alignmentLineKt$$ExternalSyntheticLambda0.f$1 = f;
        alignmentLineKt$$ExternalSyntheticLambda0.f$2 = iCoerceIn;
        alignmentLineKt$$ExternalSyntheticLambda0.f$3 = width;
        alignmentLineKt$$ExternalSyntheticLambda0.f$4 = iCoerceIn2;
        alignmentLineKt$$ExternalSyntheticLambda0.f$5 = placeableMo3825measureBRTryo0;
        alignmentLineKt$$ExternalSyntheticLambda0.f$6 = iMax;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, iMax, null, alignmentLineKt$$ExternalSyntheticLambda0, 4, null);
    }

    /* renamed from: paddingFrom-4j6BHR0, reason: not valid java name */
    public static final Modifier m368paddingFrom4j6BHR0(Modifier modifier, final AlignmentLine alignmentLine, final float f, final float f2) {
        return modifier.then(new AlignmentLineOffsetDpElement(alignmentLine, f, f2, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-4j6BHR0$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("paddingFrom");
                inspectorInfo.getProperties().set("alignmentLine", alignmentLine);
                ClickableElement$$ExternalSyntheticOutline0.m(f, inspectorInfo.getProperties(), "before", inspectorInfo).set("after", Dp.m4512boximpl(f2));
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    /* renamed from: paddingFrom-Y_r0B1c, reason: not valid java name */
    public static final Modifier m369paddingFromY_r0B1c(Modifier modifier, final AlignmentLine alignmentLine, long j, long j2) {
        AlignmentLine alignmentLine2;
        final long j3;
        final long j4;
        Function1 noInspectorInfo;
        if (InspectableValueKt.isDebugInspectorInfoEnabled) {
            j3 = j;
            j4 = j2;
            noInspectorInfo = new Function1() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-Y_r0B1c$$inlined$debugInspectorInfo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    InspectorInfo inspectorInfo = (InspectorInfo) obj;
                    inspectorInfo.setName("paddingFrom");
                    inspectorInfo.getProperties().set("alignmentLine", alignmentLine);
                    inspectorInfo.getProperties().set("before", TextUnit.m4582boximpl(j3));
                    inspectorInfo.getProperties().set("after", TextUnit.m4582boximpl(j4));
                    return Unit.INSTANCE;
                }
            };
            alignmentLine2 = alignmentLine;
        } else {
            alignmentLine2 = alignmentLine;
            j3 = j;
            j4 = j2;
            noInspectorInfo = InspectableValueKt.getNoInspectorInfo();
        }
        return modifier.then(new AlignmentLineOffsetTextUnitElement(alignmentLine2, j3, j4, noInspectorInfo));
    }

    /* renamed from: paddingFromBaseline-VpY3zN4, reason: not valid java name */
    public static final Modifier m370paddingFromBaselineVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(!Float.isNaN(f) ? m368paddingFrom4j6BHR0(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline(), f, Dp.Companion.m4522getUnspecifiedD9Ej5fM()) : Modifier.Companion).then(!Float.isNaN(f2) ? m368paddingFrom4j6BHR0(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline(), Dp.Companion.m4522getUnspecifiedD9Ej5fM(), f2) : Modifier.Companion);
    }

    /* renamed from: paddingFromBaseline-wCyjxdI, reason: not valid java name */
    public static final Modifier m371paddingFromBaselinewCyjxdI(Modifier modifier, long j, long j2) {
        TextUnit.Companion companion = TextUnit.Companion;
        return modifier.then((j & 1095216660480L) == 0 ? Modifier.Companion : m369paddingFromY_r0B1c(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline(), j, TextUnit.Companion.m4589getUnspecifiedXSAIIZE())).then((j2 & 1095216660480L) == 0 ? Modifier.Companion : m369paddingFromY_r0B1c(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline(), TextUnit.Companion.m4589getUnspecifiedXSAIIZE(), j2));
    }
}
