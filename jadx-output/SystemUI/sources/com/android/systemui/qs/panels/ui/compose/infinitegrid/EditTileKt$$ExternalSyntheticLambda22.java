package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.compose.selection.TileState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda22 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ ResizingState f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        MutableState mutableState = this.f$2;
        ResizingState resizingState = this.f$3;
        if (((TileState) mutableState.getValue()) == TileState.Removable) {
            function0.invoke();
        } else if (((TileState) mutableState.getValue()) == TileState.Selected) {
            BuildersKt.launch$default(coroutineScope, null, null, new EditTileKt$TileGridCell$4$1$1(resizingState, null), 3);
        }
        return Unit.INSTANCE;
    }
}
