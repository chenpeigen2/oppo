package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LowestZIndexContentPicker implements ElementContentPicker {
    public static final LowestZIndexContentPicker INSTANCE = new LowestZIndexContentPicker();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.LowestZIndexContentPicker$invoke$1, reason: invalid class name */
    public final class AnonymousClass1 implements StaticElementContentPicker {
        public Set contents;

        @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
        public final ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
            return LowestZIndexContentPicker.INSTANCE.contentDuringTransition(elementKey, transition, j, j2);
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

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
        return j < j2 ? transition.getFromContent() : transition.getToContent();
    }

    public final StaticElementContentPicker invoke(Set<? extends ContentKey> set) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.contents = set;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public /* bridge */ /* synthetic */ ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
