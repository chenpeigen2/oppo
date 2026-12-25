package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRulesActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationRulesActivity f$0;

    public /* synthetic */ NotificationRulesActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        NotificationRulesActivity notificationRulesActivity = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                int i2 = NotificationRulesActivity.$r8$clinit;
                int i3 = 1;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-574702638, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity.onCreate.<anonymous> (NotificationRulesActivity.kt:62)");
                    }
                    NotificationRulesActivity$$ExternalSyntheticLambda0 notificationRulesActivity$$ExternalSyntheticLambda0 = new NotificationRulesActivity$$ExternalSyntheticLambda0(i3);
                    notificationRulesActivity$$ExternalSyntheticLambda0.f$0 = notificationRulesActivity;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-1185199800, true, notificationRulesActivity$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                return NotificationRulesActivity.$r8$lambda$oyWRF2kz_tB7hHLg5myILrzsEB8(notificationRulesActivity, composer, iIntValue);
        }
    }
}
