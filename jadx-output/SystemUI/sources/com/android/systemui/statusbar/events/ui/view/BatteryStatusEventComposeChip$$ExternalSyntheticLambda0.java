package com.android.systemui.statusbar.events.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BatteryStatusEventComposeChip$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ BatteryStatusEventComposeChip$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        char c = 1;
        int i2 = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                int i3 = BatteryStatusEventComposeChip.$r8$clinit;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1443489792, iIntValue, -1, "com.android.systemui.statusbar.events.ui.view.BatteryStatusEventComposeChip.<anonymous>.<anonymous> (BatteryStatusEventComposeChip.kt:64)");
                    }
                    BatteryStatusEventComposeChip$$ExternalSyntheticLambda0 batteryStatusEventComposeChip$$ExternalSyntheticLambda0 = new BatteryStatusEventComposeChip$$ExternalSyntheticLambda0(c == true ? 1 : 0);
                    batteryStatusEventComposeChip$$ExternalSyntheticLambda0.f$0 = i2;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(378283126, true, batteryStatusEventComposeChip$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                int i4 = BatteryStatusEventComposeChip.$r8$clinit;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(378283126, iIntValue, -1, "com.android.systemui.statusbar.events.ui.view.BatteryStatusEventComposeChip.<anonymous>.<anonymous>.<anonymous> (BatteryStatusEventComposeChip.kt:64)");
                    }
                    BatteryStatusEventComposeChipKt.UnifiedBatteryChip(i2, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
