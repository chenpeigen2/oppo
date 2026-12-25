package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocalStatusIconContextKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TintedIconManager.Factory f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TintedIconManager.Factory factory = this.f$0;
        Function2 function2 = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        LocalStatusIconContextKt.WithStatusIconContext(factory, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
