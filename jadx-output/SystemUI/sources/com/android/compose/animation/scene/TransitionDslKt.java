package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TransitionDslKt {
    private static final HighestZIndexContentPicker DefaultElementContentPicker = HighestZIndexContentPicker.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.TransitionDslKt$DefaultElementContentPicker$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements StaticElementContentPicker {
        public /* synthetic */ Set $contents;
        public Set contents;

        @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
        public final ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
            boolean zContains = this.$contents.contains(transition.getFromContent());
            boolean zContains2 = this.$contents.contains(transition.getToContent());
            if (zContains && zContains2) {
                return HighestZIndexContentPicker.INSTANCE.contentDuringTransition(elementKey, transition, j, j2);
            }
            if (zContains2) {
                return transition.getToContent();
            }
            if (zContains) {
                return transition.getFromContent();
            }
            JobSupport$$ExternalSyntheticBUOutline0.m("transition ", transition, " should not have been picked for element ", elementKey.getDebugName());
            return null;
        }

        @Override // com.android.compose.animation.scene.StaticElementContentPicker
        public Set<ContentKey> getContents() {
            return this.contents;
        }

        @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
        public /* bridge */ /* synthetic */ ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
            return super.pickSingleContentIn(set, transition, elementKey);
        }
    }

    public static final StaticElementContentPicker DefaultElementContentPicker(Set<? extends ContentKey> set) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$contents = set;
        anonymousClass1.contents = set;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final HighestZIndexContentPicker getDefaultElementContentPicker() {
        return DefaultElementContentPicker;
    }

    public static final SceneTransitions transitions(Function1 function1) {
        return TransitionDslImplKt.transitionsImpl(function1);
    }
}
