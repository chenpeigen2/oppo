package com.android.systemui.qs.composefragment.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class GridAnchorKt {
    public static final void GridAnchor(ContentScope contentScope, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        ContentScope contentScope2;
        Composer composerStartRestartGroup = composer.startRestartGroup(548119371);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(548119371, i3, -1, "com.android.systemui.qs.composefragment.ui.GridAnchor (GridAnchor.kt:28)");
            }
            contentScope2 = contentScope;
            contentScope2.Element(QuickSettings$Elements.INSTANCE.getGridAnchor(), modifier2, ComposableSingletons$GridAnchorKt.INSTANCE.m6404x4e31b5c(), composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 384 | ((i3 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            contentScope2 = contentScope;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            GridAnchorKt$$ExternalSyntheticLambda0 gridAnchorKt$$ExternalSyntheticLambda0 = new GridAnchorKt$$ExternalSyntheticLambda0();
            gridAnchorKt$$ExternalSyntheticLambda0.f$0 = contentScope2;
            gridAnchorKt$$ExternalSyntheticLambda0.f$1 = modifier;
            gridAnchorKt$$ExternalSyntheticLambda0.f$2 = i;
            gridAnchorKt$$ExternalSyntheticLambda0.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(gridAnchorKt$$ExternalSyntheticLambda0);
        }
    }
}
