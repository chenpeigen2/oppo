package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenScopeImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenScopeImpl$ElementScopeImpl$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ LockscreenScopeImpl.ElementScopeImpl f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LockscreenScopeImpl.ElementScopeImpl elementScopeImpl = this.f$0;
        Function3 function3 = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        elementScopeImpl.content(function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
