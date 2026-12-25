package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda24 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ BorderStroke f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = this.f$0;
        Modifier modifier = this.f$1;
        long j2 = this.f$2;
        BorderStroke borderStroke = this.f$3;
        Function1 function1 = this.f$4;
        MutableInteractionSource mutableInteractionSource = this.f$5;
        Function3 function3 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).getClass();
        FooterActionsKt.m6427CircleExpandablevMW4a_I(j, modifier, j2, borderStroke, function1, mutableInteractionSource, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
