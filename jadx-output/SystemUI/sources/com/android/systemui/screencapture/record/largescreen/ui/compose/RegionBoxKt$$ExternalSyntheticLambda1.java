package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ RegionBoxState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        RegionBoxState regionBoxState = this.f$1;
        DrawScope drawScope = (DrawScope) obj;
        DrawScope.m3253drawRectnJ9OG0$default(drawScope, j, 0L, 0L, 0.0f, null, null, 0, 126);
        Rect rect = regionBoxState.getRect();
        if (rect != null) {
            DrawScope.m3253drawRectnJ9OG0$default(drawScope, Color.Companion.m3027getTransparent0d7_KjU(), rect.m2856getTopLeftF1C5BW0(), rect.m2854getSizeNHjbRc(), 0.0f, null, null, BlendMode.Companion.m2939getClear0nO6VwU(), 56);
        }
        return Unit.INSTANCE;
    }
}
