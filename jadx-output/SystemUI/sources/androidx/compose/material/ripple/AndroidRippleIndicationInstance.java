package androidx.compose.material.ripple;

import android.view.ViewGroup;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver, RippleHostKey {
    public final boolean bounded;
    private final State color;
    private final MutableState invalidateTick$delegate;
    private final Function0 onInvalidateRipple;
    public final float radius;
    private final State rippleAlpha;
    private RippleContainer rippleContainer;
    private final MutableState rippleHostView$delegate;
    public int rippleRadius;
    public long rippleSize;
    private final ViewGroup view;

    public static Unit $r8$lambda$qOBNGScZ2_LutsAd1dVFCeBp9ao(AndroidRippleIndicationInstance androidRippleIndicationInstance) {
        androidRippleIndicationInstance.setInvalidateTick(!androidRippleIndicationInstance.getInvalidateTick());
        return Unit.INSTANCE;
    }

    public AndroidRippleIndicationInstance(boolean z, float f, State state, State state2, ViewGroup viewGroup) {
        super(z, state2);
        this.bounded = z;
        this.radius = f;
        this.color = state;
        this.rippleAlpha = state2;
        this.view = viewGroup;
        this.rippleHostView$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.invalidateTick$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
        this.rippleSize = Size.Companion.m2879getZeroNHjbRc();
        this.rippleRadius = -1;
        AndroidRippleIndicationInstance$$ExternalSyntheticLambda0 androidRippleIndicationInstance$$ExternalSyntheticLambda0 = new AndroidRippleIndicationInstance$$ExternalSyntheticLambda0();
        androidRippleIndicationInstance$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onInvalidateRipple = androidRippleIndicationInstance$$ExternalSyntheticLambda0;
    }

    private final boolean getInvalidateTick() {
        return ((Boolean) this.invalidateTick$delegate.getValue()).booleanValue();
    }

    private final RippleContainer getOrCreateRippleContainer() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.getClass();
            return rippleContainer;
        }
        RippleContainer rippleContainerAccess$createAndAttachRippleContainerIfNeeded = Ripple_androidKt.access$createAndAttachRippleContainerIfNeeded(this.view);
        this.rippleContainer = rippleContainerAccess$createAndAttachRippleContainerIfNeeded;
        return rippleContainerAccess$createAndAttachRippleContainerIfNeeded;
    }

    private final RippleHostView getRippleHostView() {
        return (RippleHostView) this.rippleHostView$delegate.getValue();
    }

    private final void setInvalidateTick(boolean z) {
        this.invalidateTick$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setRippleHostView(RippleHostView rippleHostView) {
        this.rippleHostView$delegate.setValue(rippleHostView);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public void addRipple(PressInteraction.Press press, CoroutineScope coroutineScope) {
        RippleHostView rippleHostView = getOrCreateRippleContainer().getRippleHostView(this);
        rippleHostView.m1029addRippleKOepWvA(press, this.bounded, this.rippleSize, this.rippleRadius, ((Color) this.color.getValue()).value, ((RippleAlpha) this.rippleAlpha.getValue()).getPressedAlpha(), this.onInvalidateRipple);
        setRippleHostView(rippleHostView);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance, androidx.compose.foundation.IndicationInstance
    public void drawIndication(ContentDrawScope contentDrawScope) {
        this.rippleSize = contentDrawScope.mo3230getSizeNHjbRc();
        float f = this.radius;
        this.rippleRadius = Float.isNaN(f) ? MathKt.roundToInt(RippleAnimationKt.m1027getRippleEndRadiuscSwnlzA(contentDrawScope, this.bounded, contentDrawScope.mo3230getSizeNHjbRc())) : ((LayoutNodeDrawScope) contentDrawScope).mo233roundToPx0680j_4(f);
        long j = ((Color) this.color.getValue()).value;
        float pressedAlpha = ((RippleAlpha) this.rippleAlpha.getValue()).getPressedAlpha();
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        m1031drawStateLayerH2RKhps(contentDrawScope, f, j);
        Canvas canvas = ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getCanvas();
        getInvalidateTick();
        RippleHostView rippleHostView = getRippleHostView();
        if (rippleHostView != null) {
            rippleHostView.m1030setRipplePropertiesbiQXAtU(pressedAlpha, contentDrawScope.mo3230getSizeNHjbRc(), j, this.rippleRadius);
            rippleHostView.draw(AndroidCanvas_androidKt.getNativeCanvas(canvas));
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.disposeRippleIfNeeded(this);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.disposeRippleIfNeeded(this);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
    }

    @Override // androidx.compose.material.ripple.RippleHostKey
    public final void onResetRippleHostView() {
        setRippleHostView(null);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public void removeRipple(PressInteraction.Press press) {
        RippleHostView rippleHostView = getRippleHostView();
        if (rippleHostView != null) {
            rippleHostView.removeRipple();
        }
    }
}
