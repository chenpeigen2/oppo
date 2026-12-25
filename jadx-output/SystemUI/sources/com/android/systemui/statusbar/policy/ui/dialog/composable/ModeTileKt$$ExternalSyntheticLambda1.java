package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModeTileKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ModeTileViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ ModeTileType f$2;
    public /* synthetic */ ModeTileDimension f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ModeTileViewModel modeTileViewModel = this.f$0;
        Modifier modifier = this.f$1;
        ModeTileType modeTileType = this.f$2;
        ModeTileDimension modeTileDimension = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        ModeTileKt.ModeTile(modeTileViewModel, modifier, modeTileType, modeTileDimension, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
