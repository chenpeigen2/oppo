package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ EnterTransition f$1;
    public /* synthetic */ ExitTransition f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f$0;
        EnterTransition enterTransition = this.f$1;
        ExitTransition exitTransition = this.f$2;
        String str = this.f$3;
        Function3 function3 = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        MessageAnimatedListItemVisibilityKt.AnimatedVisibilityAfterInitialComposition(obj3, enterTransition, exitTransition, str, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
