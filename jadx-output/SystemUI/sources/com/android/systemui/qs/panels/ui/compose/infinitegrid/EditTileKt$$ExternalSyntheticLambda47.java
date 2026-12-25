package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda47 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        DrawScope drawScope = (DrawScope) obj;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(EditModeTileDefaults.INSTANCE.m6455getGridBackgroundCornerRadiusD9Ej5fM());
        DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, 0L, 0L, (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_4) & 4294967295L), null, 0.15f, 0, 214);
        return Unit.INSTANCE;
    }
}
