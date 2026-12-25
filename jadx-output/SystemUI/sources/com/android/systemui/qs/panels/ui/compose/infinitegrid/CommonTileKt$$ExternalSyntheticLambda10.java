package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableIntState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableIntState mutableIntState = this.f$0;
        switch (i) {
            case 0:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                if (((SnapshotMutableIntStateImpl) mutableIntState).getIntValue() > Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() >> 32))) {
                    reusableGraphicsLayerScope.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3053getOffscreenNrFUSI());
                }
                break;
            case 1:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                layoutNodeDrawScope.drawContent();
                if (((SnapshotMutableIntStateImpl) mutableIntState).getIntValue() > Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32))) {
                    float fMo239toPx0680j_4 = layoutNodeDrawScope.mo239toPx0680j_4(CommonTileDefaults.INSTANCE.m6447getTileLabelBlurWidthD9Ej5fM());
                    if (layoutNodeDrawScope.getLayoutDirection() == LayoutDirection.Rtl) {
                        Color.Companion companion = Color.Companion;
                        CommonTileKt.drawFadedEdge(layoutNodeDrawScope, 0.0f, fMo239toPx0680j_4, CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{Color.m2994boximpl(companion.m3027getTransparent0d7_KjU()), Color.m2994boximpl(companion.m3018getBlack0d7_KjU())}));
                    } else {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)) - fMo239toPx0680j_4;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32));
                        Color.Companion companion2 = Color.Companion;
                        CommonTileKt.drawFadedEdge(layoutNodeDrawScope, fIntBitsToFloat, fIntBitsToFloat2, CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{Color.m2994boximpl(companion2.m3018getBlack0d7_KjU()), Color.m2994boximpl(companion2.m3027getTransparent0d7_KjU())}));
                    }
                }
                break;
            default:
                ((SnapshotMutableIntStateImpl) mutableIntState).setIntValue((int) (((TextLayoutResult) obj).m4205getSizeYbymL2g() >> 32));
                break;
        }
        return Unit.INSTANCE;
    }
}
