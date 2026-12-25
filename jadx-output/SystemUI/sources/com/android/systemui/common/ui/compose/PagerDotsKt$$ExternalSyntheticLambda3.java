package com.android.systemui.common.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ List f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1;
        long j;
        float f;
        float f2;
        PagerState pagerState = this.f$0;
        float f3 = this.f$1;
        float f4 = this.f$2;
        float f5 = this.f$3;
        List list = this.f$4;
        DrawScope drawScope = (DrawScope) obj;
        float f6 = drawScope.getLayoutDirection() == LayoutDirection.Rtl ? -1.0f : 1.0f;
        long jMo3229getCenterF1C5BW0 = drawScope.mo3229getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$12.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$12.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$12.getTransform()).m3242scale0AR0LA0(f6, 1.0f, jMo3229getCenterF1C5BW0);
            int currentPage = pagerState.getCurrentPageOffsetFraction() >= 0.0f ? pagerState.getCurrentPage() + 1 : pagerState.getCurrentPage() - 1;
            float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(f3);
            float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(f4);
            float fMo239toPx0680j_43 = drawScope.mo239toPx0680j_4(f5);
            float fAbs = Math.abs(pagerState.getCurrentPageOffsetFraction());
            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) / 2.0f;
            long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
            int pageCount = pagerState.getPageCount();
            int i = 0;
            float f7 = 0.0f;
            while (i < pageCount) {
                try {
                    if (i == currentPage) {
                        f2 = (fMo239toPx0680j_4 * fAbs) + fMo239toPx0680j_4;
                    } else if (i == pagerState.getCurrentPage()) {
                        f2 = fMo239toPx0680j_42 - (fMo239toPx0680j_4 * fAbs);
                    } else {
                        f = fMo239toPx0680j_4;
                        long j2 = ((Color) ((Animatable) list.get(i)).getValue()).value;
                        List list2 = list;
                        PagerState pagerState2 = pagerState;
                        int i2 = currentPage;
                        float f8 = fMo239toPx0680j_4;
                        float f9 = fMo239toPx0680j_42;
                        j = jMo3235getSizeNHjbRc;
                        canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
                        int i3 = pageCount;
                        int i4 = i;
                        long j3 = jFloatToRawIntBits;
                        DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j2, (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L))) & 4294967295L), j3, null, 0.0f, 0, 240);
                        f7 = f + fMo239toPx0680j_43 + f7;
                        canvasDrawScope$drawContext$12 = canvasDrawScope$drawContext$1;
                        jFloatToRawIntBits = j3;
                        pagerState = pagerState2;
                        pageCount = i3;
                        jMo3235getSizeNHjbRc = j;
                        i = i4 + 1;
                        currentPage = i2;
                        fMo239toPx0680j_4 = f8;
                        fMo239toPx0680j_42 = f9;
                        list = list2;
                    }
                    DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j2, (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L))) & 4294967295L), j3, null, 0.0f, 0, 240);
                    f7 = f + fMo239toPx0680j_43 + f7;
                    canvasDrawScope$drawContext$12 = canvasDrawScope$drawContext$1;
                    jFloatToRawIntBits = j3;
                    pagerState = pagerState2;
                    pageCount = i3;
                    jMo3235getSizeNHjbRc = j;
                    i = i4 + 1;
                    currentPage = i2;
                    fMo239toPx0680j_4 = f8;
                    fMo239toPx0680j_42 = f9;
                    list = list2;
                } catch (Throwable th) {
                    th = th;
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                    throw th;
                }
                f = f2;
                long j22 = ((Color) ((Animatable) list.get(i)).getValue()).value;
                List list22 = list;
                PagerState pagerState22 = pagerState;
                int i22 = currentPage;
                float f82 = fMo239toPx0680j_4;
                float f92 = fMo239toPx0680j_42;
                j = jMo3235getSizeNHjbRc;
                canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
                int i32 = pageCount;
                int i42 = i;
                long j32 = jFloatToRawIntBits;
            }
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$12, jMo3235getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
            j = jMo3235getSizeNHjbRc;
        }
    }
}
