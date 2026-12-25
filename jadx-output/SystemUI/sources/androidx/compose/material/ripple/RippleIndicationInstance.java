package androidx.compose.material.ripple;

import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RippleIndicationInstance implements IndicationInstance {
    public final boolean bounded;
    private final StateLayer stateLayer;

    public RippleIndicationInstance(boolean z, State state) {
        this.bounded = z;
        RippleIndicationInstance$$ExternalSyntheticLambda0 rippleIndicationInstance$$ExternalSyntheticLambda0 = new RippleIndicationInstance$$ExternalSyntheticLambda0();
        rippleIndicationInstance$$ExternalSyntheticLambda0.f$0 = state;
        VarHandle.storeStoreFence();
        this.stateLayer = new StateLayer(z, rippleIndicationInstance$$ExternalSyntheticLambda0);
    }

    public abstract void addRipple(PressInteraction.Press press, CoroutineScope coroutineScope);

    @Override // androidx.compose.foundation.IndicationInstance
    public abstract /* synthetic */ void drawIndication(ContentDrawScope contentDrawScope);

    /* renamed from: drawStateLayer-H2RKhps, reason: not valid java name */
    public final void m1031drawStateLayerH2RKhps(DrawScope drawScope, float f, long j) {
        this.stateLayer.m1038drawStateLayermxwnekA(drawScope, Float.isNaN(f) ? RippleAnimationKt.m1027getRippleEndRadiuscSwnlzA(drawScope, this.bounded, drawScope.mo3230getSizeNHjbRc()) : drawScope.mo239toPx0680j_4(f), j);
    }

    public abstract void removeRipple(PressInteraction.Press press);

    public final void updateStateLayer$material_ripple(Interaction interaction, CoroutineScope coroutineScope) {
        this.stateLayer.handleInteraction$material_ripple(interaction, coroutineScope);
    }
}
