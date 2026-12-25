package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MarqueeModifierNode$runAnimation$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MarqueeModifierNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MarqueeModifierNode marqueeModifierNode = this.f$0;
        if (marqueeModifierNode.getContentWidth() <= marqueeModifierNode.getContainerWidth()) {
            return null;
        }
        if (marqueeModifierNode.m190getAnimationModeZbEOnfQ() == MarqueeAnimationMode.Companion.m186getWhileFocusedZbEOnfQ() && !marqueeModifierNode.getHasFocus()) {
            return null;
        }
        return Float.valueOf(marqueeModifierNode.getSpacingPx() + marqueeModifierNode.getContentWidth());
    }
}
