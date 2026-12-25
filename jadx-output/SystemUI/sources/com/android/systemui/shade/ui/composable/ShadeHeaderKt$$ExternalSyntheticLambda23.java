package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda23 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ ShadeHeaderViewModel f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$1;
        boolean z = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        Modifier modifier = this.f$5;
        int i3 = this.f$6;
        ((Integer) obj2).getClass();
        ShadeHeaderKt.StatusIcons(contentScope, shadeHeaderViewModel, z, i, i2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
