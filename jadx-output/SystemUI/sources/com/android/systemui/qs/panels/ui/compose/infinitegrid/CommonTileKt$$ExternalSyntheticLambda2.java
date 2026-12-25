package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                int iIntValue = num.intValue();
                composer.startReplaceGroup(444913389);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(444913389, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.LargeTileContent.<anonymous>.<anonymous>.<anonymous> (CommonTile.kt:175)");
                }
                float largeTileIconSize = CommonTileDefaults.INSTANCE.getLargeTileIconSize(composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return Dp.m4512boximpl(largeTileIconSize);
            default:
                int iIntValue2 = num.intValue();
                composer.startReplaceGroup(-111986000);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-111986000, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.SmallTileContent.<anonymous> (CommonTile.kt:243)");
                }
                float smallTileIconSize = CommonTileDefaults.INSTANCE.getSmallTileIconSize(composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return Dp.m4512boximpl(smallTileIconSize);
        }
    }
}
