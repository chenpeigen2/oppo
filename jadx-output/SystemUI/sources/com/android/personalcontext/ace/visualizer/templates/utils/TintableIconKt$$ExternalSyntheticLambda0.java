package com.android.personalcontext.ace.visualizer.templates.utils;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TintableIconKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TintableIcon f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TintableIcon tintableIcon = this.f$0;
        Modifier modifier = this.f$1;
        long j = this.f$2;
        String str = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        TintableIconKt.m5338IconOrImagecf5BqRc(tintableIcon, modifier, j, str, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
