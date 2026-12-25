package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.content.res.Resources;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.DragAndDropState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda24 implements Function2 {
    public /* synthetic */ LazyGridItemScope f$0;
    public /* synthetic */ TileGridCell f$1;
    public /* synthetic */ Modifier f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$2;
    public /* synthetic */ DragAndDropState f$3;
    public /* synthetic */ MutableSelectionState f$4;
    public /* synthetic */ LazyGridState f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ CoroutineScope f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        LazyGridItemScope lazyGridItemScope = this.f$0;
        TileGridCell tileGridCell = this.f$1;
        int i = this.f$2;
        DragAndDropState dragAndDropState = this.f$3;
        MutableSelectionState mutableSelectionState = this.f$4;
        LazyGridState lazyGridState = this.f$5;
        Function1 function1 = this.f$6;
        Function1 function12 = this.f$7;
        CoroutineScope coroutineScope = this.f$8;
        int i2 = this.f$9;
        Modifier modifier = this.f$10;
        int i3 = this.f$11;
        ((Integer) obj2).getClass();
        EditTileKt.TileGridCell(lazyGridItemScope, tileGridCell, i, dragAndDropState, mutableSelectionState, lazyGridState, function1, function12, coroutineScope, i2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
