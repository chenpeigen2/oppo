package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.lifecycle.Lifecycle;
import com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileListenerKt {
    public static final void TileListener(List<TileViewModel> list, Function0 function0, Composer composer, int i) {
        int i2;
        List<TileViewModel> list2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1403942094);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1403942094, i2, -1, "com.android.systemui.qs.panels.ui.compose.TileListener (TileListener.kt:28)");
            }
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | ((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TileListenerKt$TileListener$1$1(list, function0, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            list2 = list;
            LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(list2, (Lifecycle) null, (Lifecycle.State) null, (CoroutineContext) null, (Function2) objRememberedValue, composerStartRestartGroup, i2 & 14, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            list2 = list;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileListenerKt$$ExternalSyntheticLambda0 tileListenerKt$$ExternalSyntheticLambda0 = new TileListenerKt$$ExternalSyntheticLambda0();
            tileListenerKt$$ExternalSyntheticLambda0.f$0 = list2;
            tileListenerKt$$ExternalSyntheticLambda0.f$1 = function0;
            tileListenerKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileListenerKt$$ExternalSyntheticLambda0);
        }
    }
}
