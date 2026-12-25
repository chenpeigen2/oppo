package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AccessibilityUtilKt {
    public static final float HorizontalSemanticsBoundsPadding;
    private static final Modifier IncreaseHorizontalSemanticsBounds;
    private static final Modifier IncreaseVerticalSemanticsBounds;
    public static final float VerticalSemanticsBoundsPadding;

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(10.0f);
        HorizontalSemanticsBoundsPadding = fM4514constructorimpl;
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(10.0f);
        VerticalSemanticsBoundsPadding = fM4514constructorimpl2;
        Modifier.Companion companion = Modifier.Companion;
        final int i = 0;
        final int i2 = 0;
        IncreaseHorizontalSemanticsBounds = PaddingKt.m466paddingVpY3zN4$default(SemanticsModifierKt.semantics(LayoutModifierKt.layout(companion, new Function3() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        MeasureScope measureScope = (MeasureScope) obj;
                        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(AccessibilityUtilKt.HorizontalSemanticsBoundsPadding);
                        long j = ((Constraints) obj3).value;
                        int i3 = iMo233roundToPx0680j_4 * 2;
                        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(i3, 0, j));
                        int height = placeableMo3825measureBRTryo0.getHeight();
                        int width = placeableMo3825measureBRTryo0.getWidth() - i3;
                        AccessibilityUtilKt$$ExternalSyntheticLambda4 accessibilityUtilKt$$ExternalSyntheticLambda4 = new AccessibilityUtilKt$$ExternalSyntheticLambda4(0);
                        accessibilityUtilKt$$ExternalSyntheticLambda4.f$0 = placeableMo3825measureBRTryo0;
                        accessibilityUtilKt$$ExternalSyntheticLambda4.f$1 = iMo233roundToPx0680j_4;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, width, height, null, accessibilityUtilKt$$ExternalSyntheticLambda4, 4, null);
                    default:
                        MeasureScope measureScope2 = (MeasureScope) obj;
                        int iMo233roundToPx0680j_42 = measureScope2.mo233roundToPx0680j_4(AccessibilityUtilKt.VerticalSemanticsBoundsPadding);
                        int i4 = iMo233roundToPx0680j_42 * 2;
                        Placeable placeableMo3825measureBRTryo02 = ((Measurable) obj2).mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(0, i4, ((Constraints) obj3).value));
                        int height2 = placeableMo3825measureBRTryo02.getHeight() - i4;
                        int width2 = placeableMo3825measureBRTryo02.getWidth();
                        AccessibilityUtilKt$$ExternalSyntheticLambda4 accessibilityUtilKt$$ExternalSyntheticLambda42 = new AccessibilityUtilKt$$ExternalSyntheticLambda4(1);
                        accessibilityUtilKt$$ExternalSyntheticLambda42.f$0 = placeableMo3825measureBRTryo02;
                        accessibilityUtilKt$$ExternalSyntheticLambda42.f$1 = iMo233roundToPx0680j_42;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, width2, height2, null, accessibilityUtilKt$$ExternalSyntheticLambda42, 4, null);
                }
            }
        }), true, new Function1() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                }
                return Unit.INSTANCE;
            }
        }), fM4514constructorimpl, 0.0f, 2, null);
        final int i3 = 1;
        IncreaseVerticalSemanticsBounds = PaddingKt.m466paddingVpY3zN4$default(SemanticsModifierKt.semantics(LayoutModifierKt.layout(companion, new Function3() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        MeasureScope measureScope = (MeasureScope) obj;
                        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(AccessibilityUtilKt.HorizontalSemanticsBoundsPadding);
                        long j = ((Constraints) obj3).value;
                        int i32 = iMo233roundToPx0680j_4 * 2;
                        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(i32, 0, j));
                        int height = placeableMo3825measureBRTryo0.getHeight();
                        int width = placeableMo3825measureBRTryo0.getWidth() - i32;
                        AccessibilityUtilKt$$ExternalSyntheticLambda4 accessibilityUtilKt$$ExternalSyntheticLambda4 = new AccessibilityUtilKt$$ExternalSyntheticLambda4(0);
                        accessibilityUtilKt$$ExternalSyntheticLambda4.f$0 = placeableMo3825measureBRTryo0;
                        accessibilityUtilKt$$ExternalSyntheticLambda4.f$1 = iMo233roundToPx0680j_4;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, width, height, null, accessibilityUtilKt$$ExternalSyntheticLambda4, 4, null);
                    default:
                        MeasureScope measureScope2 = (MeasureScope) obj;
                        int iMo233roundToPx0680j_42 = measureScope2.mo233roundToPx0680j_4(AccessibilityUtilKt.VerticalSemanticsBoundsPadding);
                        int i4 = iMo233roundToPx0680j_42 * 2;
                        Placeable placeableMo3825measureBRTryo02 = ((Measurable) obj2).mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(0, i4, ((Constraints) obj3).value));
                        int height2 = placeableMo3825measureBRTryo02.getHeight() - i4;
                        int width2 = placeableMo3825measureBRTryo02.getWidth();
                        AccessibilityUtilKt$$ExternalSyntheticLambda4 accessibilityUtilKt$$ExternalSyntheticLambda42 = new AccessibilityUtilKt$$ExternalSyntheticLambda4(1);
                        accessibilityUtilKt$$ExternalSyntheticLambda42.f$0 = placeableMo3825measureBRTryo02;
                        accessibilityUtilKt$$ExternalSyntheticLambda42.f$1 = iMo233roundToPx0680j_42;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, width2, height2, null, accessibilityUtilKt$$ExternalSyntheticLambda42, 4, null);
                }
            }
        }), true, new Function1() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                }
                return Unit.INSTANCE;
            }
        }), 0.0f, fM4514constructorimpl2, 1, null);
    }

    public static final float getHorizontalSemanticsBoundsPadding() {
        return HorizontalSemanticsBoundsPadding;
    }

    public static /* synthetic */ void getHorizontalSemanticsBoundsPadding$annotations() {
    }

    public static final Modifier getIncreaseHorizontalSemanticsBounds() {
        return IncreaseHorizontalSemanticsBounds;
    }

    public static final Modifier getIncreaseVerticalSemanticsBounds() {
        return IncreaseVerticalSemanticsBounds;
    }

    public static final float getVerticalSemanticsBoundsPadding() {
        return VerticalSemanticsBoundsPadding;
    }

    public static /* synthetic */ void getVerticalSemanticsBoundsPadding$annotations() {
    }
}
