package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ SharedTransitionScope f$0;
    public /* synthetic */ AnimatedContentScope f$1;
    public /* synthetic */ ToolbarViewModel f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SharedTransitionScope sharedTransitionScope = this.f$0;
        AnimatedContentScope animatedContentScope = this.f$1;
        ToolbarViewModel toolbarViewModel = this.f$2;
        Function0 function0 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        ToolbarKt.StandardToolbarLayout(sharedTransitionScope, animatedContentScope, toolbarViewModel, function0, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
