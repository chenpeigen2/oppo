package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        float f2 = this.f$3;
        long j = this.f$4;
        long j2 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        ResizeableItemFrameKt.m5654DragHandleQSRXp68(f, function0, modifier, f2, j, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
