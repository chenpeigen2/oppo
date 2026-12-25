package com.android.compose.animation.scene;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.node.TraversableNode;
import com.android.compose.animation.scene.debug.StlDebugConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ElementNode$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ElementNode f$0;

    public /* synthetic */ ElementNode$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
                return Unit.INSTANCE;
            case 1:
                return ElementNode.$r8$lambda$NSKdvf2eod_oOufySaJdyJoOBZc(this.f$0, (GraphicsLayerScope) obj);
            default:
                ElementNode.$r8$lambda$SE0KAj8mmJRbiTpqq4D5klPgT_Y((TraversableNode) obj);
                return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
        }
    }
}
