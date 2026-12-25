package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayShadeKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ VerticalExpandContainerSpec f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        boolean z = this.f$1;
        VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$2;
        Modifier modifier = this.f$3;
        Function2 function2 = this.f$4;
        Function2 function22 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        OverlayShadeKt.Panel(contentScope, z, verticalExpandContainerSpec, modifier, function2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
