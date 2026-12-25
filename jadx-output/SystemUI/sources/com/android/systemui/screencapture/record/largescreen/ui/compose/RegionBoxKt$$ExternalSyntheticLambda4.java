package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ RegionBoxState f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            androidx.compose.ui.geometry.Rect r0 = r8.f$0
            float r1 = r8.f$1
            com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxState r8 = r8.f$2
            r5 = r9
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            r10 = r9 & 3
            r2 = 2
            if (r10 == r2) goto L16
            r10 = 1
            goto L17
        L16:
            r10 = 0
        L17:
            r2 = r9 & 1
            boolean r10 = r5.shouldExecute(r10, r2)
            if (r10 == 0) goto L87
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2e
            r10 = -1
            java.lang.String r2 = "com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBox.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RegionBox.kt:584)"
            r3 = -289299761(0xffffffffeec1a2cf, float:-2.9963715E28)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r9, r10, r2)
        L2e:
            float r9 = r0.getRight()
            float r10 = r0.getLeft()
            float r9 = r9 - r10
            int r2 = kotlin.math.MathKt.roundToInt(r9)
            float r9 = r0.getBottom()
            float r10 = r0.getTop()
            float r9 = r9 - r10
            int r3 = kotlin.math.MathKt.roundToInt(r9)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            boolean r10 = r5.changed(r0)
            boolean r4 = r5.changed(r1)
            r10 = r10 | r4
            java.lang.Object r4 = r5.rememberedValue()
            if (r10 != 0) goto L61
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r4 != r10) goto L72
        L61:
            com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda15 r4 = new com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda15
            r4.<init>()
            r4.f$0 = r0
            r4.f$1 = r1
            r4.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r4)
        L72:
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.layout.LayoutModifierKt.layout(r9, r4)
            r6 = 0
            r7 = 0
            com.android.systemui.screencapture.record.largescreen.ui.compose.RegionDimensionsPillKt.RegionDimensionsPill(r2, r3, r4, r5, r6, r7)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L8a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8a
        L87:
            r5.skipToGroupEnd()
        L8a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
