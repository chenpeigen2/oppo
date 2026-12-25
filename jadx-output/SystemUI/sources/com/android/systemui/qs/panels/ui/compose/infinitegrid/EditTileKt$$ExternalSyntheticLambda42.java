package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.qs.panels.ui.compose.DragType;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda42 implements Function3 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ MutableSelectionState f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ List f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EditTileListState editTileListState = this.f$0;
        MutableSelectionState mutableSelectionState = this.f$1;
        Function1 function1 = this.f$2;
        List list = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        boolean z = true;
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(767008037, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTile.kt:350)");
            }
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(16.0f)), composer, 6);
            EditTileKt.CurrentTilesGrid(editTileListState, mutableSelectionState, function1, composer, 0);
            if ((editTileListState.getDragInProgress() || mutableSelectionState.getPlacementEnabled()) && editTileListState.getDragType() != DragType.Move) {
                z = false;
            }
            EditTileKt.AnimatedAvailableTilesGrid(list, editTileListState, mutableSelectionState, z, function1, null, composer, 24576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
