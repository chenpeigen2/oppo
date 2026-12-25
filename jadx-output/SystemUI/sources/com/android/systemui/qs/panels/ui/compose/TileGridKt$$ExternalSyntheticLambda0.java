package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.ui.viewmodel.TileGridViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileGridKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ TileGridViewModel f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        TileGridViewModel tileGridViewModel = this.f$1;
        Modifier modifier = this.f$2;
        Function0 function0 = this.f$3;
        boolean z = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        TileGridKt.TileGrid(contentScope, tileGridViewModel, modifier, function0, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
