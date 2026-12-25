package com.android.compose.animation;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.unit.IntSizeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ GraphicsLayer f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GraphicsLayer graphicsLayer = this.f$0;
        boolean z = this.f$1;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        ExpandableKt$$ExternalSyntheticLambda13 expandableKt$$ExternalSyntheticLambda13 = new ExpandableKt$$ExternalSyntheticLambda13(1);
        expandableKt$$ExternalSyntheticLambda13.f$0 = contentDrawScope;
        VarHandle.storeStoreFence();
        contentDrawScope.mo3231recordJVtK1S4(graphicsLayer, IntSizeKt.m4580toIntSizeuvyYCjk(contentDrawScope.mo3230getSizeNHjbRc()), expandableKt$$ExternalSyntheticLambda13);
        if (z) {
            GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        }
        return Unit.INSTANCE;
    }
}
