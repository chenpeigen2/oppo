package com.android.mechanics.compose.modifier;

import android.util.Log;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.mechanics.GestureContext;
import com.android.mechanics.spec.InputDirection;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class GestureContextUtilsKt {
    private static final String TAG = "GestureContextUtils";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.compose.modifier.GestureContextUtilsKt$gestureContextOrDefault$1, reason: invalid class name */
    public final class AnonymousClass1 implements GestureContext {
        public /* synthetic */ ContentScope $this_gestureContextOrDefault;
        public TransitionState.Transition lastTransitionForDebug;
        public GestureContext lastTransitionGestureContext;

        private final GestureContext getGestureContext() {
            TransitionState transitionState = this.$this_gestureContextOrDefault.getLayoutState().getTransitionState();
            if (transitionState instanceof TransitionState.Idle) {
                return this.lastTransitionGestureContext;
            }
            if (!(transitionState instanceof TransitionState.Transition)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            TransitionState.Transition transition = (TransitionState.Transition) transitionState;
            GestureContext gestureContext = transition.getGestureContext();
            this.lastTransitionForDebug = transition;
            this.lastTransitionGestureContext = gestureContext;
            return gestureContext;
        }

        @Override // com.android.mechanics.GestureContext
        public InputDirection getDirection() {
            InputDirection direction;
            GestureContext gestureContext = getGestureContext();
            if (gestureContext != null && (direction = gestureContext.getDirection()) != null) {
                return direction;
            }
            InputDirection inputDirection = InputDirection.Max;
            logOrThrow("direction");
            return inputDirection;
        }

        @Override // com.android.mechanics.GestureContext
        public float getDragOffset() {
            GestureContext gestureContext = getGestureContext();
            if (gestureContext != null) {
                return gestureContext.getDragOffset();
            }
            logOrThrow("dragOffset");
            return 0.0f;
        }

        public final void logOrThrow(String str) {
            ContentScope contentScope = this.$this_gestureContextOrDefault;
            StringBuilder sb = new StringBuilder();
            NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("Cannot resolve '", str, "': ", sb);
            GestureContext gestureContext = getGestureContext();
            if (gestureContext == null) {
                sb.append("Cannot retrieve a GestureContext");
            } else {
                sb.append("Found GestureContext(");
                sb.append("direction=" + gestureContext.getDirection() + ", ");
                sb.append("dragOffset=" + gestureContext.getDragOffset() + ")");
            }
            TransitionState transitionState = contentScope.getLayoutState().getTransitionState();
            sb.append(" from the current transitionState=" + transitionState + ". ");
            if (TransitionState.isTransitioning$default(transitionState, null, null, 3)) {
                sb.append("Have you defined the `intrinsicDirection` in the transition DSL?");
            } else {
                sb.append("The previous transition didn't have a GestureContext, ");
                sb.append("check " + this.lastTransitionForDebug);
            }
            Log.wtf(GestureContextUtilsKt.TAG, sb.toString());
        }
    }

    public static final GestureContext gestureContextOrDefault(ContentScope contentScope) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_gestureContextOrDefault = contentScope;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
