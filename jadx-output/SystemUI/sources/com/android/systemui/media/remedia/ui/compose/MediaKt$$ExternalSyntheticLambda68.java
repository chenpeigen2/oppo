package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda68 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        Function0 function0 = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setAlpha(f);
        reusableGraphicsLayerScope.setRotationZ(((Number) function0.invoke()).floatValue() * 90.0f);
        return Unit.INSTANCE;
    }
}
