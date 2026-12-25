package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda21 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableSelectionState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MutableSelectionState mutableSelectionState = this.f$0;
                Function1 function1 = this.f$1;
                TileGridCell tileGridCell = (TileGridCell) this.f$2;
                mutableSelectionState.unSelect();
                function1.invoke(tileGridCell.getTile().getTileSpec());
                break;
            case 1:
                MutableSelectionState mutableSelectionState2 = this.f$0;
                EditTileListState editTileListState = (EditTileListState) this.f$2;
                Function1 function12 = this.f$1;
                TileSpec selection = mutableSelectionState2.getSelection();
                if (selection != null) {
                    TileSpec tileSpecFindNeighboringTile = editTileListState.findNeighboringTile(selection);
                    if (tileSpecFindNeighboringTile != null) {
                        mutableSelectionState2.select(tileSpecFindNeighboringTile);
                    }
                    function12.invoke(new EditAction.RemoveTile(selection));
                }
                break;
            default:
                Function1 function13 = this.f$1;
                EditTileViewModel editTileViewModel = (EditTileViewModel) this.f$2;
                MutableSelectionState mutableSelectionState3 = this.f$0;
                function13.invoke(editTileViewModel.getTileSpec());
                mutableSelectionState3.select(editTileViewModel.getTileSpec());
                break;
        }
        return Unit.INSTANCE;
    }
}
