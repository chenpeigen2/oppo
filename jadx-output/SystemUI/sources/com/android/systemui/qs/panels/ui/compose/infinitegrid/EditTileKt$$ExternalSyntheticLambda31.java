package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.shared.model.CategoryAndName;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda31 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ CategoryAndName f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((Function1) this.f$0).invoke(new ResizingState.ResizeOperation.FinalResizeOperation(((TileGridCell) this.f$1).getTile().getTileSpec(), !r3.isIcon()));
                return Unit.INSTANCE;
            case 1:
                ((Function1) this.f$0).invoke(new ResizingState.ResizeOperation.FinalResizeOperation(((TileGridCell) this.f$1).getTile().getTileSpec(), !r3.isIcon()));
                return Boolean.TRUE;
            default:
                ((MutableSelectionState) this.f$0).select(((EditTileViewModel) this.f$1).getTileSpec());
                return Unit.INSTANCE;
        }
    }
}
