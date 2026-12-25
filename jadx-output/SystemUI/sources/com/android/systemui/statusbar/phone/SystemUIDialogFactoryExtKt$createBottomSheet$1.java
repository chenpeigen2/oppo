package com.android.systemui.statusbar.phone;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemUIDialogFactoryExtKt$createBottomSheet$1 implements Function2 {
    public static final SystemUIDialogFactoryExtKt$createBottomSheet$1 INSTANCE = new SystemUIDialogFactoryExtKt$createBottomSheet$1();

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        composer.startReplaceGroup(832503676);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(832503676, iIntValue, -1, "com.android.systemui.statusbar.phone.createBottomSheet.<anonymous> (SystemUIDialogFactoryExt.kt:147)");
        }
        long jM1191getSurfaceContainer0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1191getSurfaceContainer0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return Color.m2994boximpl(jM1191getSurfaceContainer0d7_KjU);
    }
}
