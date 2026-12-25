package androidx.compose.material.ripple;

import android.view.View;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidRippleNode extends RippleNode implements RippleHostKey {
    private RippleContainer rippleContainer;
    private RippleHostView rippleHostView;

    private final RippleContainer getOrCreateRippleContainer() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.getClass();
            return rippleContainer;
        }
        RippleContainer rippleContainerAccess$createAndAttachRippleContainerIfNeeded = Ripple_androidKt.access$createAndAttachRippleContainerIfNeeded(Ripple_androidKt.access$findNearestViewGroup((View) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, AndroidCompositionLocals_androidKt.getLocalView())));
        this.rippleContainer = rippleContainerAccess$createAndAttachRippleContainerIfNeeded;
        return rippleContainerAccess$createAndAttachRippleContainerIfNeeded;
    }

    private final void setRippleHostView(RippleHostView rippleHostView) {
        this.rippleHostView = rippleHostView;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    @Override // androidx.compose.material.ripple.RippleNode
    /* renamed from: addRipple-12SF9DM, reason: not valid java name */
    public void mo1024addRipple12SF9DM(PressInteraction.Press press, long j, float f) {
        RippleHostView rippleHostView = getOrCreateRippleContainer().getRippleHostView(this);
        boolean bounded = getBounded();
        int iRoundToInt = MathKt.roundToInt(f);
        long jM1034getRippleColor0d7_KjU = m1034getRippleColor0d7_KjU();
        float pressedAlpha = ((RippleAlpha) getRippleAlpha().invoke()).getPressedAlpha();
        AndroidRippleNode$$ExternalSyntheticLambda0 androidRippleNode$$ExternalSyntheticLambda0 = new AndroidRippleNode$$ExternalSyntheticLambda0();
        androidRippleNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        rippleHostView.m1029addRippleKOepWvA(press, bounded, j, iRoundToInt, jM1034getRippleColor0d7_KjU, pressedAlpha, androidRippleNode$$ExternalSyntheticLambda0);
        setRippleHostView(rippleHostView);
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public void drawRipples(DrawScope drawScope) {
        Canvas canvas = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas();
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            long jM1035getRippleSizeNHjbRc = m1035getRippleSizeNHjbRc();
            int iRoundToInt = MathKt.roundToInt(getTargetRadius());
            rippleHostView.m1030setRipplePropertiesbiQXAtU(((RippleAlpha) getRippleAlpha().invoke()).getPressedAlpha(), jM1035getRippleSizeNHjbRc, m1034getRippleColor0d7_KjU(), iRoundToInt);
            rippleHostView.draw(AndroidCanvas_androidKt.getNativeCanvas(canvas));
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.disposeRippleIfNeeded(this);
        }
    }

    @Override // androidx.compose.material.ripple.RippleNode, androidx.compose.ui.node.LayoutAwareModifierNode
    public /* bridge */ /* synthetic */ void onPlaced(LayoutCoordinates layoutCoordinates) {
        super.onPlaced(layoutCoordinates);
    }

    @Override // androidx.compose.material.ripple.RippleHostKey
    public final void onResetRippleHostView() {
        setRippleHostView(null);
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public void removeRipple(PressInteraction.Press press) {
        RippleHostView rippleHostView = this.rippleHostView;
        if (rippleHostView != null) {
            rippleHostView.removeRipple();
        }
    }
}
