package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AddFieldDialogKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ RulesScreenViewState.EditField f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        RulesScreenViewState.EditField editField = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1739747668, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.AddFieldDialog.<anonymous>.<anonymous> (AddFieldDialog.kt:36)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(294743256, 0, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.toText (AddFieldDialog.kt:47)");
            }
            if (editField instanceof RulesScreenViewState.EditField.People) {
                i = R.string.notification_rules_field_people;
            } else if (editField instanceof RulesScreenViewState.EditField.Apps) {
                i = R.string.notification_rules_field_app;
            } else {
                if (!(editField instanceof RulesScreenViewState.EditField.Keywords)) {
                    if (editField instanceof RulesScreenViewState.EditField.Action) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Actions should always be edited inline, not via the `Add` button");
                        return null;
                    }
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                i = R.string.notification_rules_field_keyword;
            }
            String strStringResource = StringResources_androidKt.stringResource(i, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m1734TextNvy7gAk(strStringResource, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
