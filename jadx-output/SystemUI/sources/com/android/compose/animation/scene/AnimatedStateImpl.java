package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatedStateImpl implements AnimatedState {
    public final boolean canOverflow;
    private final ContentKey content;
    private final ElementKey element;
    public final Object fallbackValue;
    private final ValueKey key;
    private final SceneTransitionLayoutImpl layoutImpl;

    public AnimatedStateImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey, ElementKey elementKey, ValueKey valueKey, boolean z, Object obj) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.content = contentKey;
        this.element = elementKey;
        this.key = valueKey;
        this.canOverflow = z;
        this.fallbackValue = obj;
    }

    public static Object get(SharedValue sharedValue, ContentKey contentKey) {
        SharedTargetValue sharedTargetValue = (SharedTargetValue) sharedValue.getTargetValues().get(contentKey);
        if (sharedTargetValue != null) {
            return sharedTargetValue.getValue();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0143, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01a0 A[EDGE_INSN: B:151:0x01a0->B:89:0x01a0 BREAK  A[LOOP:3: B:68:0x0154->B:88:0x019d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea A[EDGE_INSN: B:41:0x00ea->B:146:0x00f0 BREAK  A[LOOP:1: B:20:0x0066->B:43:0x00ed]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019d A[LOOP:3: B:68:0x0154->B:88:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e0  */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r3v22, types: [com.android.compose.animation.scene.content.state.TransitionState$Transition] */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // com.android.compose.animation.scene.AnimatedState, androidx.compose.runtime.State
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getValue() {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.AnimatedStateImpl.getValue():java.lang.Object");
    }

    public final Object interpolateSharedValue(Object obj, Object obj2, TransitionState.Transition transition, SharedValue sharedValue) {
        float progress;
        if (obj.equals(obj2)) {
            return obj;
        }
        if (this.canOverflow) {
            progress = transition.getProgress();
        } else {
            progress = transition.getProgress();
            if (progress < 0.0f) {
                progress = 0.0f;
            }
            if (progress > 1.0f) {
                progress = 1.0f;
            }
        }
        return sharedValue.getType().lerp(obj, obj2, progress);
    }

    @Override // com.android.compose.animation.scene.AnimatedState
    public State unsafeCompositionState(Object obj, Composer composer, int i) {
        composer.startReplaceGroup(-356116167);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-356116167, i, -1, "com.android.compose.animation.scene.AnimatedStateImpl.unsafeCompositionState (AnimateSharedAsState.kt:573)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(obj, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        boolean z = (((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(this)) || (i & 48) == 32;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new AnimatedStateImpl$unsafeCompositionState$1$1(this, mutableState, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.LaunchedEffect(this, (Function2) objRememberedValue2, composer, (i >> 3) & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return mutableState;
    }
}
