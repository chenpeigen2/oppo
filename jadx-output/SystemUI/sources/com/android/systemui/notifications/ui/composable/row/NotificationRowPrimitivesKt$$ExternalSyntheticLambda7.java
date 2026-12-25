package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        DrawScope drawScope = (DrawScope) obj;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(100.0f));
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(100.0f));
        DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, 0L, 0L, (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_42) & 4294967295L), null, 0.0f, 0, 246);
        return Unit.INSTANCE;
    }
}
