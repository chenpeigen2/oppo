package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.communal.ui.compose.Communal$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromCommunalToGoneTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        Communal$Elements communal$Elements = Communal$Elements.INSTANCE;
        propertyTransformationBuilder.fade(communal$Elements.getGrid());
        propertyTransformationBuilder.fade(communal$Elements.getScrim());
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, communal$Elements.getGrid(), 0.0f, Dp.m4514constructorimpl(-48.0f), 2);
        return Unit.INSTANCE;
    }
}
