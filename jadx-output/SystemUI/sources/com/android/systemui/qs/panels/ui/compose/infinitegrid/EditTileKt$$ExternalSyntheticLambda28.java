package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda28 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableSelectionState f$0;
    public /* synthetic */ TileGridCell f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.select(this.f$1.getTile().getTileSpec());
                break;
            case 1:
                this.f$0.togglePlacementMode(this.f$1.getTile().getTileSpec());
                break;
            case 2:
                this.f$0.placeTileAt(this.f$1.getTile().getTileSpec());
                break;
            default:
                this.f$0.toggleSelection(this.f$1.getTile().getTileSpec());
                break;
        }
        return Boolean.TRUE;
    }
}
