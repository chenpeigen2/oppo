package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda22 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        DrawScope.m3245drawCircleVaOC9Bg$default(contentDrawScope, Color.Companion.m3018getBlack0d7_KjU(), (Size.m2873getMinDimensionimpl(contentDrawScope.mo3230getSizeNHjbRc()) / 2.0f) + this.f$0, contentDrawScope.mo3229getCenterF1C5BW0(), 0.0f, null, BlendMode.Companion.m2939getClear0nO6VwU(), 56);
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        return Unit.INSTANCE;
    }
}
