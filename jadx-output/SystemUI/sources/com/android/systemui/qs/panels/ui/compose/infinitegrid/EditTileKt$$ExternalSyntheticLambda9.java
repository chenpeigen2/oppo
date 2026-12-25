package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Function0 function0 = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        composer.startReplaceGroup(-1745496554);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1745496554, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTile.<anonymous>.<anonymous>.<anonymous> (EditTile.kt:1337)");
        }
        float fM4514constructorimpl = Dp.m4514constructorimpl(CommonTileDefaults.INSTANCE.getSmallTileIconSize(composer, 6) - Dp.m4514constructorimpl(((Number) function0.invoke()).floatValue() * f));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return Dp.m4512boximpl(fM4514constructorimpl);
    }
}
