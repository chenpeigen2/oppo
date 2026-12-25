package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.qs.panels.ui.compose.DragAndDropState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda59 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ MutableSelectionState f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ DragAndDropState f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        EditTileKt.AvailableTileGrid(this.f$0, this.f$1, this.f$2, this.f$4, this.f$5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
