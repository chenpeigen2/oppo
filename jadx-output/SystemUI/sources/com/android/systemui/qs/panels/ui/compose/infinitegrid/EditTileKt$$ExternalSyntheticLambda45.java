package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda45 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                MutableSelectionState mutableSelectionState = (MutableSelectionState) this.f$1;
                function1.invoke(new EditAction.SetTiles(((EditTileListState) this.f$2.getValue()).tileSpecs()));
                mutableSelectionState.select((TileSpec) obj);
                return Unit.INSTANCE;
            default:
                State state = this.f$2;
                EditTileListState editTileListState = (EditTileListState) this.f$1;
                Function1 function12 = this.f$0;
                ResizingState.ResizeOperation resizeOperation = (ResizingState.ResizeOperation) obj;
                if (resizeOperation instanceof ResizingState.ResizeOperation.TemporaryResizeOperation) {
                    ((EditTileListState) state.getValue()).resizeTile(resizeOperation.getSpec(), resizeOperation.getToIcon());
                } else {
                    if (!(resizeOperation instanceof ResizingState.ResizeOperation.FinalResizeOperation)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    ResizingState.ResizeOperation.FinalResizeOperation finalResizeOperation = (ResizingState.ResizeOperation.FinalResizeOperation) resizeOperation;
                    if ((!editTileListState.getLargeTilesSpecs().contains(finalResizeOperation.getSpec())) != finalResizeOperation.getToIcon()) {
                        function12.invoke(new EditAction.ResizeTile(finalResizeOperation.getSpec(), finalResizeOperation.getToIcon()));
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
