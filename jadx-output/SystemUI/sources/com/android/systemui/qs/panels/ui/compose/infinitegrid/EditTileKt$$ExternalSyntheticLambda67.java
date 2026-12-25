package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.DragAndDropState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda67 implements Function2 {
    public /* synthetic */ EditTileViewModel f$0;
    public /* synthetic */ DragAndDropState f$1;
    public /* synthetic */ MutableSelectionState f$2;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        EditTileViewModel editTileViewModel = this.f$0;
        DragAndDropState dragAndDropState = this.f$1;
        MutableSelectionState mutableSelectionState = this.f$2;
        Function1 function1 = this.f$4;
        Modifier modifier = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        EditTileKt.AvailableTileGridCell(editTileViewModel, dragAndDropState, mutableSelectionState, function1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
