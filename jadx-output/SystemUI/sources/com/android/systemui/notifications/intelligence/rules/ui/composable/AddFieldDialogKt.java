package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AddFieldDialogKt {
    public static final void AddFieldDialog(List<? extends RulesScreenViewState.EditField> list, Function0 function0, Function1 function1, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1343777823);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1343777823, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.AddFieldDialog (AddFieldDialog.kt:32)");
            }
            AddFieldDialogKt$$ExternalSyntheticLambda0 addFieldDialogKt$$ExternalSyntheticLambda0 = new AddFieldDialogKt$$ExternalSyntheticLambda0();
            addFieldDialogKt$$ExternalSyntheticLambda0.f$0 = list;
            addFieldDialogKt$$ExternalSyntheticLambda0.f$1 = function0;
            addFieldDialogKt$$ExternalSyntheticLambda0.f$2 = function1;
            VarHandle.storeStoreFence();
            AndroidMenu_androidKt.m1040DropdownMenuIlH_yew(true, function0, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1060473530, true, addFieldDialogKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6, 48, 2044);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AddFieldDialogKt$$ExternalSyntheticLambda1 addFieldDialogKt$$ExternalSyntheticLambda1 = new AddFieldDialogKt$$ExternalSyntheticLambda1();
            addFieldDialogKt$$ExternalSyntheticLambda1.f$0 = list;
            addFieldDialogKt$$ExternalSyntheticLambda1.f$1 = function0;
            addFieldDialogKt$$ExternalSyntheticLambda1.f$2 = function1;
            addFieldDialogKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(addFieldDialogKt$$ExternalSyntheticLambda1);
        }
    }
}
