package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ InfiniteGridLayout f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InfiniteGridLayout infiniteGridLayout = this.f$0;
        ContentScope contentScope = this.f$1;
        List<TileViewModel> list = this.f$2;
        Modifier modifier = this.f$3;
        Function0 function0 = this.f$4;
        boolean z = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        infiniteGridLayout.TileGrid(contentScope, list, modifier, function0, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
