package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda48 implements Function1 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ MutableSelectionState f$1;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ State f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditTileListState editTileListState = this.f$0;
        MutableSelectionState mutableSelectionState = this.f$1;
        LazyGridState lazyGridState = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        Function1 function1 = this.f$4;
        State state = this.f$5;
        EditTileKt$$ExternalSyntheticLambda54 editTileKt$$ExternalSyntheticLambda54 = new EditTileKt$$ExternalSyntheticLambda54(0);
        editTileKt$$ExternalSyntheticLambda54.f$0 = function1;
        VarHandle.storeStoreFence();
        EditTileKt$$ExternalSyntheticLambda45 editTileKt$$ExternalSyntheticLambda45 = new EditTileKt$$ExternalSyntheticLambda45(1);
        editTileKt$$ExternalSyntheticLambda45.f$2 = state;
        editTileKt$$ExternalSyntheticLambda45.f$1 = editTileListState;
        editTileKt$$ExternalSyntheticLambda45.f$0 = function1;
        VarHandle.storeStoreFence();
        EditTileKt.EditTiles((LazyGridScope) obj, editTileListState, mutableSelectionState, lazyGridState, coroutineScope, editTileKt$$ExternalSyntheticLambda54, editTileKt$$ExternalSyntheticLambda45);
        return Unit.INSTANCE;
    }
}
