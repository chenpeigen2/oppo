package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        long j = this.f$1;
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setScaleY(fFloatValue);
        reusableGraphicsLayerScope.setScaleX(fFloatValue);
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(j);
        return Unit.INSTANCE;
    }
}
