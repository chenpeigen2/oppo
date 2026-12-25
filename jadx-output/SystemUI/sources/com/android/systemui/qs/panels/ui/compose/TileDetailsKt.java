package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileDetailsKt {
    public static final void TileDetails(Modifier modifier, DetailsViewModel detailsViewModel, Function0 function0, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(726287787);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(detailsViewModel) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                Modifier.Companion companion = Modifier.Companion;
            }
            if (i5 != 0) {
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = TileDetailsKt$TileDetails$1$1.INSTANCE;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(726287787, i3, -1, "com.android.systemui.qs.panels.ui.compose.TileDetails (TileDetails.kt:94)");
            }
            Path$$ExternalSyntheticBUOutline0.m$1("QsDetailedView should be enabled");
            return;
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileDetailsKt$$ExternalSyntheticLambda0 tileDetailsKt$$ExternalSyntheticLambda0 = new TileDetailsKt$$ExternalSyntheticLambda0();
            tileDetailsKt$$ExternalSyntheticLambda0.f$0 = modifier;
            tileDetailsKt$$ExternalSyntheticLambda0.f$1 = detailsViewModel;
            tileDetailsKt$$ExternalSyntheticLambda0.f$2 = function0;
            tileDetailsKt$$ExternalSyntheticLambda0.f$3 = i;
            tileDetailsKt$$ExternalSyntheticLambda0.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileDetailsKt$$ExternalSyntheticLambda0);
        }
    }
}
