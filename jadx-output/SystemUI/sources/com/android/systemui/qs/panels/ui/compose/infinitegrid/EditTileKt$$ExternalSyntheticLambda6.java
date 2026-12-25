package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ InfiniteGridSnapshotViewModel f$2;
    public /* synthetic */ SnapshotStateList f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ ScrollState f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditTileListState editTileListState = this.f$0;
        List list = this.f$1;
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$2;
        SnapshotStateList snapshotStateList = this.f$3;
        Modifier modifier = this.f$4;
        ScrollState scrollState = this.f$5;
        Function0 function0 = this.f$6;
        Function1 function1 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        EditTileKt.DefaultEditTileGrid(editTileListState, list, infiniteGridSnapshotViewModel, snapshotStateList, modifier, scrollState, function0, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
