package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ OffsetOverscrollEffect f$0;
    public /* synthetic */ OffsetOverscrollEffect f$1;
    public /* synthetic */ ContentScope f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$0;
        OffsetOverscrollEffect offsetOverscrollEffect2 = this.f$1;
        ContentScope contentScope = this.f$2;
        Density density = (Density) obj;
        float overscrollDistance = offsetOverscrollEffect2.getOverscrollDistance() + offsetOverscrollEffect.getOverscrollDistance();
        OverscrollEffect verticalOverscrollEffect = contentScope.getVerticalOverscrollEffect();
        OffsetOverscrollEffect offsetOverscrollEffect3 = verticalOverscrollEffect instanceof OffsetOverscrollEffect ? (OffsetOverscrollEffect) verticalOverscrollEffect : null;
        float overscrollDistance2 = overscrollDistance + (offsetOverscrollEffect3 != null ? offsetOverscrollEffect3.getOverscrollDistance() : 0.0f);
        OffsetOverscrollEffect.Companion companion = OffsetOverscrollEffect.Companion;
        return Integer.valueOf(companion.m4955computeOffsetwH6b6FI(density, overscrollDistance2, companion.m4956getDefaultMaxDistanceD9Ej5fM()));
    }
}
