package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CurrentRulesScreenKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-770111851, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.CurrentRulesScreen.<anonymous>.<anonymous>.<anonymous> (CurrentRulesScreen.kt:70)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.notification_rules_activity_title, composer, 0);
            CurrentRulesScreenKt$$ExternalSyntheticLambda8 currentRulesScreenKt$$ExternalSyntheticLambda8 = new CurrentRulesScreenKt$$ExternalSyntheticLambda8();
            currentRulesScreenKt$$ExternalSyntheticLambda8.f$0 = function02;
            VarHandle.storeStoreFence();
            HeaderKt.Header(strStringResource, function0, ComposableLambdaKt.rememberComposableLambda(1670739793, true, currentRulesScreenKt$$ExternalSyntheticLambda8, composer, 54), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
