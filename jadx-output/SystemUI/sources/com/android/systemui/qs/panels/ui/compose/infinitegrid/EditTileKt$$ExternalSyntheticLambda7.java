package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ ResizingState f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            r12 = this;
            com.android.systemui.qs.panels.ui.compose.selection.ResizingState r0 = r12.f$0
            kotlin.jvm.functions.Function0 r1 = r12.f$1
            float r2 = r12.f$2
            float r12 = r12.f$3
            r3 = r13
            androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
            androidx.compose.ui.layout.Measurable r14 = (androidx.compose.ui.layout.Measurable) r14
            androidx.compose.ui.unit.Constraints r15 = (androidx.compose.ui.unit.Constraints) r15
            kotlin.Pair r13 = r0.getBounds()
            java.lang.Object r0 = r13.component1()
            java.lang.Float r0 = (java.lang.Float) r0
            java.lang.Object r13 = r13.component2()
            java.lang.Float r13 = (java.lang.Float) r13
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            if (r13 == 0) goto L49
            float r13 = r13.floatValue()
            int r13 = kotlin.math.MathKt.roundToInt(r13)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            long r5 = r15.value
            int r5 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r5)
            if (r13 <= r5) goto L40
            goto L41
        L40:
            r4 = 0
        L41:
            if (r4 == 0) goto L49
            int r13 = r4.intValue()
        L47:
            r6 = r13
            goto L50
        L49:
            long r4 = r15.value
            int r13 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r4)
            goto L47
        L50:
            long r4 = r15.value
            r10 = 12
            r11 = 0
            r8 = 0
            r9 = 0
            r7 = r6
            long r6 = androidx.compose.ui.unit.Constraints.m4491copyZbe2FdA$default(r4, r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.layout.Placeable r13 = r14.mo3825measureBRTryo0(r6)
            r14 = 0
            int r15 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            r6 = 1073741824(0x40000000, float:2.0)
            if (r15 != 0) goto L79
            int r14 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r4)
            int r12 = r3.mo233roundToPx0680j_4(r12)
            int r14 = r14 - r12
            float r12 = (float) r14
            float r12 = r12 / r6
            float r14 = r3.mo239toPx0680j_4(r2)
            float r12 = r12 - r14
        L77:
            r14 = r4
            goto L95
        L79:
            if (r0 == 0) goto L90
            float r14 = r0.floatValue()
            int r14 = kotlin.math.MathKt.roundToInt(r14)
            int r12 = r3.mo233roundToPx0680j_4(r12)
            int r14 = r14 - r12
            float r12 = (float) r14
            float r12 = r12 / r6
            float r14 = r3.mo239toPx0680j_4(r2)
            float r14 = r12 - r14
        L90:
            r12 = 1065353216(0x3f800000, float:1.0)
            float r12 = r12 - r1
            float r12 = r12 * r14
            goto L77
        L95:
            int r4 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r14)
            int r5 = androidx.compose.ui.unit.Constraints.m4497getMaxHeightimpl(r14)
            com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda16 r7 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda16
            r7.<init>()
            r7.f$0 = r13
            r7.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r8 = 4
            r9 = 0
            r6 = 0
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda7.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
