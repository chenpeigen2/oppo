package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$EditTileKt$$ExternalSyntheticLambda1 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        EditModeHeaderState editModeHeaderState = (EditModeHeaderState) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1159725213, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1159725213.<anonymous> (EditTile.kt:549)");
        }
        int iOrdinal = editModeHeaderState.ordinal();
        if (iOrdinal == 0) {
            i = 2099403343;
            i2 = R.string.tap_to_position_tile;
        } else {
            if (iOrdinal != 1) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 2099401597);
            }
            i = 2099406388;
            i2 = R.string.select_to_rearrange_tiles;
        }
        TextKt.m1734TextNvy7gAk(SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composer, i, i2, composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getBodyMedium(), composer, 0, 0, 131070);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
