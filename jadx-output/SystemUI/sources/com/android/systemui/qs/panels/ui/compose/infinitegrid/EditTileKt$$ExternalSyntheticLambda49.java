package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda49 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ MutableSelectionState f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                EditTileKt.CurrentTilesGrid(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                Function1 function1 = this.f$2;
                EditTileListState editTileListState = this.f$0;
                MutableSelectionState mutableSelectionState = this.f$1;
                TileSpec tileSpec = (TileSpec) obj;
                if (((Boolean) obj2).booleanValue()) {
                    function1.invoke(new EditAction.RemoveTile(tileSpec));
                } else {
                    function1.invoke(new EditAction.SetTiles(editTileListState.tileSpecs()));
                    mutableSelectionState.select(tileSpec);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
