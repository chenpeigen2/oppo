package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeaderKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Function0 function0 = this.f$1;
        Function3 function3 = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).intValue();
        HeaderKt.Header(str, function0, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
