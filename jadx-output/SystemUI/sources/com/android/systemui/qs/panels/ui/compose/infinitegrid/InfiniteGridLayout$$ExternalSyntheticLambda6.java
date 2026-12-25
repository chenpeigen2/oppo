package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ InfiniteGridLayout f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InfiniteGridLayout infiniteGridLayout = this.f$0;
        List<EditTileViewModel> list = this.f$1;
        Modifier modifier = this.f$2;
        Function2 function2 = this.f$3;
        Function1 function1 = this.f$4;
        Function1 function12 = this.f$5;
        Function0 function0 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        infiniteGridLayout.EditTileGrid(list, modifier, function2, function1, function12, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
