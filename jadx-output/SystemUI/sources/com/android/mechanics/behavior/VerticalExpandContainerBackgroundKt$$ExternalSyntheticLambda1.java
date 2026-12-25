package com.android.mechanics.behavior;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.unit.IntSizeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ GraphicsLayer f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ float f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GraphicsLayer graphicsLayer = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        long j3 = this.f$3;
        float f = this.f$4;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda2 verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda2 = new VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda2();
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda2.f$0 = contentDrawScope;
        VarHandle.storeStoreFence();
        contentDrawScope.mo3231recordJVtK1S4(graphicsLayer, IntSizeKt.m4580toIntSizeuvyYCjk(contentDrawScope.mo3230getSizeNHjbRc()), verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda2);
        DrawScope.m3255drawRoundRectuAw5IA$default(contentDrawScope, j, j2, j3, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), null, 0.0f, 0, 240);
        GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        return Unit.INSTANCE;
    }
}
