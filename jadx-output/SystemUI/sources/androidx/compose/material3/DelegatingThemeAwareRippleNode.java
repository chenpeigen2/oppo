package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DelegatingThemeAwareRippleNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, ObserverModifierNode {
    public final boolean bounded;
    private final ColorProducer color;
    private final InteractionSource interactionSource;
    public final float radius;
    private DelegatableNode rippleNode;

    /* renamed from: $r8$lambda$oWvMm-5Az_E8HCj_L1633idKe1E, reason: not valid java name */
    public static Unit m1244$r8$lambda$oWvMm5Az_E8HCj_L1633idKe1E(DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode) {
        RippleConfiguration rippleConfiguration = (RippleConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.getLocalRippleConfiguration());
        DelegatableNode delegatableNode = delegatingThemeAwareRippleNode.rippleNode;
        if (rippleConfiguration == null) {
            if (delegatableNode != null) {
                delegatingThemeAwareRippleNode.undelegate(delegatableNode);
            }
            delegatingThemeAwareRippleNode.rippleNode = null;
        } else if (delegatableNode == null) {
            DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 = new DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1();
            delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1.this$0 = delegatingThemeAwareRippleNode;
            VarHandle.storeStoreFence();
            DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 = new DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0(1);
            delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0.f$0 = delegatingThemeAwareRippleNode;
            VarHandle.storeStoreFence();
            delegatingThemeAwareRippleNode.rippleNode = delegatingThemeAwareRippleNode.delegate(androidx.compose.material.ripple.RippleKt.m1032createRippleModifierNodeTDGSqEk(delegatingThemeAwareRippleNode.interactionSource, delegatingThemeAwareRippleNode.bounded, delegatingThemeAwareRippleNode.radius, delegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1, delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0));
        }
        return Unit.INSTANCE;
    }

    public DelegatingThemeAwareRippleNode(InteractionSource interactionSource, boolean z, float f, ColorProducer colorProducer) {
        this.interactionSource = interactionSource;
        this.bounded = z;
        this.radius = f;
        this.color = colorProducer;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 = new DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0(0);
        delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0 = new DelegatingThemeAwareRippleNode$$ExternalSyntheticLambda0(0);
        delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, delegatingThemeAwareRippleNode$$ExternalSyntheticLambda0);
    }
}
