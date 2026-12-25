package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ Path f$0;
    public /* synthetic */ Brush f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Path path = this.f$0;
        Brush brush = this.f$1;
        DrawScope drawScope = (DrawScope) obj;
        AndroidPath androidPath = (AndroidPath) path;
        androidPath.moveTo(0.0f, Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) * 0.6375f);
        androidPath.lineTo(0.0f, Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) * 0.3625f);
        androidPath.lineTo(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)), 0.0f);
        androidPath.lineTo(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)));
        androidPath.lineTo(0.0f, Float.intBitsToFloat((int) (4294967295L & drawScope.mo3230getSizeNHjbRc())) * 0.6375f);
        DrawScope.m3250drawPathGBMwjPU$default(drawScope, androidPath, brush, 0.0f, null, null, 0, 60);
        androidPath.rewind();
        return Unit.INSTANCE;
    }
}
