package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsColorPickerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ State f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        float f = this.f$1;
        long j2 = this.f$2;
        State state = this.f$3;
        State state2 = this.f$4;
        DrawScope drawScope = (DrawScope) obj;
        DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, j, drawScope.mo239toPx0680j_4(((Dp) state.getValue()).value), 0L, 0.0f, new Stroke(drawScope.mo239toPx0680j_4(f), 0.0f, 0, 0, null, 30), 0, 108);
        DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, j2, drawScope.mo239toPx0680j_4(((Dp) state2.getValue()).value), 0L, 0.0f, null, 0, 124);
        return Unit.INSTANCE;
    }
}
