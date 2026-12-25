package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda53 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ EditTileListState f$1;
    public /* synthetic */ MutableSelectionState f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Modifier f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        EditTileKt.AnimatedAvailableTilesGrid(this.f$0, this.f$1, this.f$2, this.f$3, this.f$5, this.f$6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(24577));
        return Unit.INSTANCE;
    }
}
