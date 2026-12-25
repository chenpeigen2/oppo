package com.android.mechanics.compose.modifier;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import com.android.mechanics.spec.builder.MotionSpecBuilderScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FadeContentRevealNode$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FadeContentRevealNode$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return FadeContentRevealNode.m5176$r8$lambda$fvVVYq9seBuN9_7iqfdCAO4GQ((FadeContentRevealNode) obj2, (GraphicsLayerScope) obj);
            case 1:
                return FadeContentRevealNode.$r8$lambda$rjA87RI5jQUWDjsNeucAtair4UU((FadeContentRevealNode) obj2, (MotionSpecBuilderScope) obj);
            default:
                ((Placeable.PlacementScope) obj).m3854place70tqf50((Placeable) obj2, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
                return Unit.INSTANCE;
        }
    }
}
