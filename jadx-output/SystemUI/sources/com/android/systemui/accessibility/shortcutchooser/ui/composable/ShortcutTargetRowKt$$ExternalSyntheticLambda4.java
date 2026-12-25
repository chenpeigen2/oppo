package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutTargetRowKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1846976500, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.PickerSwitch.<anonymous> (ShortcutTargetRow.kt:197)");
            }
            if (z) {
                composer.startReplaceGroup(450916298);
                IconKt.m1372Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, SwitchDefaults.INSTANCE.m1663getIconSizeD9Ej5fM()), 0L, composer, 48, 8);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(451148426);
                IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, SwitchDefaults.INSTANCE.m1663getIconSizeD9Ej5fM()), 0L, composer, 48, 8);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
