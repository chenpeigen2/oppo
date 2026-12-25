package androidx.compose.material.ripple;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StateLayer {
    public final boolean bounded;
    private Interaction currentInteraction;
    private final Function0 rippleAlpha;
    private final Animatable animatedAlpha = AnimatableKt.Animatable(0.0f, 0.01f);
    private final List<Interaction> interactions = new ArrayList();

    public StateLayer(boolean z, Function0 function0) {
        this.bounded = z;
        this.rippleAlpha = function0;
    }

    /* renamed from: drawStateLayer-mxwnekA, reason: not valid java name */
    public final void m1038drawStateLayermxwnekA(DrawScope drawScope, float f, long j) {
        float fFloatValue = ((Number) this.animatedAlpha.getValue()).floatValue();
        if (fFloatValue > 0.0f) {
            long jColor = ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), fFloatValue, Color.m3000getColorSpaceimpl(j));
            if (!this.bounded) {
                DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, jColor, f, 0L, 0.0f, null, 0, 124);
                return;
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
            int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, iM2993getIntersectrtfAjoo);
                DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, jColor, f, 0L, 0.0f, null, 0, 124);
            } finally {
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            }
        }
    }

    public final void handleInteraction$material_ripple(Interaction interaction, CoroutineScope coroutineScope) {
        if (interaction instanceof HoverInteraction$Enter) {
            this.interactions.add(interaction);
        } else if (interaction instanceof HoverInteraction$Exit) {
            this.interactions.remove(((HoverInteraction$Exit) interaction).getEnter());
        } else if (interaction instanceof FocusInteraction$Focus) {
            this.interactions.add(interaction);
        } else if (interaction instanceof FocusInteraction$Unfocus) {
            this.interactions.remove(((FocusInteraction$Unfocus) interaction).getFocus());
        } else if (interaction instanceof DragInteraction.Start) {
            this.interactions.add(interaction);
        } else if (interaction instanceof DragInteraction.Stop) {
            this.interactions.remove(((DragInteraction.Stop) interaction).getStart());
        } else if (!(interaction instanceof DragInteraction.Cancel)) {
            return;
        } else {
            this.interactions.remove(((DragInteraction.Cancel) interaction).getStart());
        }
        Interaction interaction2 = (Interaction) CollectionsKt___CollectionsKt.lastOrNull((List) this.interactions);
        if (Intrinsics.areEqual(this.currentInteraction, interaction2)) {
            return;
        }
        if (interaction2 != null) {
            RippleAlpha rippleAlpha = (RippleAlpha) this.rippleAlpha.invoke();
            BuildersKt.launch$default(coroutineScope, null, null, new StateLayer$handleInteraction$1(this, interaction2 instanceof HoverInteraction$Enter ? rippleAlpha.getHoveredAlpha() : interaction2 instanceof FocusInteraction$Focus ? rippleAlpha.getFocusedAlpha() : interaction2 instanceof DragInteraction.Start ? rippleAlpha.getDraggedAlpha() : 0.0f, RippleKt.access$incomingStateLayerAnimationSpecFor(interaction2), null), 3);
        } else {
            BuildersKt.launch$default(coroutineScope, null, null, new StateLayer$handleInteraction$2(this, RippleKt.access$outgoingStateLayerAnimationSpecFor(this.currentInteraction), null), 3);
        }
        this.currentInteraction = interaction2;
    }
}
