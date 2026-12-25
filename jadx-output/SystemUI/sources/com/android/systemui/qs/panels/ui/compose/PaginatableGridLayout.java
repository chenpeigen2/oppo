package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatableViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PaginatableGridLayout extends GridLayout {
    @Override // com.android.systemui.qs.panels.ui.compose.GridLayout
    /* synthetic */ void EditTileGrid(List list, Modifier modifier, Function2 function2, Function1 function1, Function1 function12, Function0 function0, Composer composer, int i);

    @Override // com.android.systemui.qs.panels.ui.compose.GridLayout
    /* synthetic */ void TileGrid(ContentScope contentScope, List list, Modifier modifier, Function0 function0, boolean z, Composer composer, int i);

    PaginatableViewModel.Factory getViewModelFactory();
}
