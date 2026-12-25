package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModeTileGridKt$$ExternalSyntheticLambda3 implements Function4 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z = this.f$0;
        State state = this.f$1;
        int iIntValue = ((Integer) obj2).intValue();
        Composer composer = (Composer) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= composer.changed(iIntValue) ? 32 : 16;
        }
        if (composer.shouldExecute((iIntValue2 & 145) != 144, iIntValue2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(9169067, iIntValue2, -1, "com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTileGrid.<anonymous>.<anonymous>.<anonymous> (ModeTileGrid.kt:110)");
            }
            ModeTileViewModel modeTileViewModel = (ModeTileViewModel) ((List) state.getValue()).get(iIntValue);
            ModeTileType modeTileType = ModeTileGridKt.getModeTileType(z, iIntValue, ((List) state.getValue()).size());
            composer.startReplaceGroup(-1721870330);
            composer.endReplaceGroup();
            ModeTileKt.ModeTile(modeTileViewModel, null, modeTileType, ModeTileDimension.Companion.getDefault(), composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
