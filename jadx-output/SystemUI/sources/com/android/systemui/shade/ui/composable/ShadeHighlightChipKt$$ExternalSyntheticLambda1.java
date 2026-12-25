package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHighlightChipKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DrawScope drawScope = (DrawScope) obj;
        long j = ((Color) this.f$0.getValue()).value;
        if (!ULong.m10838equalsimpl0(j, Color.Companion.m3028getUnspecified0d7_KjU())) {
            DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, 0L, 0L, 0L, null, 0.0f, 0, 254);
        }
        return Unit.INSTANCE;
    }
}
