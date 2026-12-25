package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        boolean z = this.f$1;
        Function1 function1 = this.f$2;
        Function0 function0 = this.f$3;
        Function0 function02 = this.f$4;
        boolean z2 = this.f$5;
        long j = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).intValue();
        PinBouncerKt.m5506DigitButton3EhgFcU(i, z, function1, function0, function02, z2, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
