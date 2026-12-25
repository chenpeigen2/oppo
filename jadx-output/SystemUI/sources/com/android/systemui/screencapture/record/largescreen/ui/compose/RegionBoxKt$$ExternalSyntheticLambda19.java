package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        long j2 = this.f$1;
        State state = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) / 2.0f;
        if (((Boolean) state.getValue()).booleanValue()) {
            DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, j, drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(8.0f)), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, null, 0, 120);
            DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, j2, drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(14.0f)), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, new Stroke(drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(3.0f)), 0.0f, 0, 0, null, 30), 0, 104);
        } else {
            float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(6.0f));
            float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(20.0f));
            AndroidPath androidPath = (AndroidPath) AndroidPath_androidKt.Path();
            androidPath.moveTo(fIntBitsToFloat + fMo239toPx0680j_42, fIntBitsToFloat2);
            androidPath.lineTo(fIntBitsToFloat, fIntBitsToFloat2);
            androidPath.lineTo(fIntBitsToFloat, fIntBitsToFloat2 + fMo239toPx0680j_42);
            DrawScope.m3251drawPathLG529CI$default(drawScope, androidPath, j, new Stroke(fMo239toPx0680j_4, 0.0f, StrokeCap.Companion.m3166getRoundKaPHkGw(), StrokeJoin.Companion.m3171getRoundLxFBmk8(), null, 18), 0, 52);
        }
        return Unit.INSTANCE;
    }
}
