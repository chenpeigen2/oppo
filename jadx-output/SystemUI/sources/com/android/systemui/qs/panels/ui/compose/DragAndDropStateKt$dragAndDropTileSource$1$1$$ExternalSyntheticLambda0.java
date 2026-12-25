package com.android.systemui.qs.panels.ui.compose;

import android.content.ClipData;
import androidx.compose.foundation.draganddrop.DragAndDropSourceScope;
import androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode;
import androidx.compose.runtime.State;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SizedTile f$0;
    public /* synthetic */ DragType f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ DragAndDropSourceScope f$3;
    public /* synthetic */ State f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SizedTile sizedTile = this.f$0;
        DragType dragType = this.f$1;
        Function0 function0 = this.f$2;
        DragAndDropSourceScope dragAndDropSourceScope = this.f$3;
        State state = this.f$4;
        if (((DragAndDropState) state.getValue()).getDragInProgress()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        ((DragAndDropState) state.getValue()).onStarted(sizedTile, dragType);
        function0.invoke();
        ((LegacyDragAndDropSourceNode.AnonymousClass1.C00011) dragAndDropSourceScope).startTransfer(new DragAndDropTransferData(new ClipData("tilespec", new String[]{"qstile/tilespec"}, new ClipData.Item(((EditTileViewModel) sizedTile.getTile()).getTileSpec().getSpec())), null, 512));
        return Unit.INSTANCE;
    }
}
