package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function2 function22 = this.f$1;
        Function2 function23 = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        QSFragmentComposeKt.QuickSettingsLayout(function2, function22, function23, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
