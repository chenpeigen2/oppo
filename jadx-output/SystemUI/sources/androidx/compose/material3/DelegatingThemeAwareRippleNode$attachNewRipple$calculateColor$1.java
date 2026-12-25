package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 implements ColorProducer {
    public /* synthetic */ DelegatingThemeAwareRippleNode this$0;

    @Override // androidx.compose.ui.graphics.ColorProducer
    /* renamed from: invoke-0d7_KjU, reason: not valid java name */
    public final long mo1245invoke0d7_KjU() {
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.this$0;
        long jMo1245invoke0d7_KjU = delegatingThemeAwareRippleNode.color.mo1245invoke0d7_KjU();
        if (jMo1245invoke0d7_KjU != 16) {
            return jMo1245invoke0d7_KjU;
        }
        RippleConfiguration rippleConfiguration = (RippleConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.getLocalRippleConfiguration());
        return (rippleConfiguration == null || rippleConfiguration.m1554getColor0d7_KjU() == 16) ? ((Color) CompositionLocalConsumerModifierNodeKt.currentValueOf(delegatingThemeAwareRippleNode, ContentColorKt.getLocalContentColor())).value : rippleConfiguration.m1554getColor0d7_KjU();
    }
}
