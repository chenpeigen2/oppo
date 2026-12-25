package com.android.compose.animation.scene;

import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ObservableTransitionState {
    static /* synthetic */ boolean isIdle$default(ObservableTransitionState observableTransitionState, SceneKey sceneKey, OverlayKey overlayKey, int i) {
        if ((i & 1) != 0) {
            sceneKey = null;
        }
        if ((i & 2) != 0) {
            overlayKey = null;
        }
        return observableTransitionState.isIdle(sceneKey, overlayKey);
    }

    static /* synthetic */ boolean isTransitioning$default(ObservableTransitionState observableTransitionState, ContentKey contentKey, ContentKey contentKey2, int i) {
        if ((i & 1) != 0) {
            contentKey = null;
        }
        if ((i & 2) != 0) {
            contentKey2 = null;
        }
        return observableTransitionState.isTransitioning(contentKey, contentKey2);
    }

    default Flow currentOverlays() {
        if (this instanceof Idle) {
            return FlowKt.flowOf(((Idle) this).getCurrentOverlays());
        }
        if (this instanceof Transition.ChangeScene) {
            return FlowKt.flowOf(((Transition.ChangeScene) this).getCurrentOverlays());
        }
        if (this instanceof Transition.OverlayTransition) {
            return ((Transition.OverlayTransition) this).getCurrentOverlays();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    default Flow currentScene() {
        if (this instanceof Idle) {
            return FlowKt.flowOf(((Idle) this).getCurrentScene());
        }
        if (this instanceof Transition.ChangeScene) {
            return ((Transition.ChangeScene) this).getCurrentScene();
        }
        if (this instanceof Transition.ShowOrHideOverlay) {
            return FlowKt.flowOf(((Transition.ShowOrHideOverlay) this).getCurrentScene());
        }
        if (this instanceof Transition.ReplaceOverlay) {
            return FlowKt.flowOf(((Transition.ReplaceOverlay) this).getCurrentScene());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    default boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
        if (!(this instanceof Idle)) {
            return false;
        }
        if (sceneKey == null || Intrinsics.areEqual(((Idle) this).getCurrentScene(), sceneKey)) {
            return overlayKey == null || ((Idle) this).getCurrentOverlays().contains(overlayKey);
        }
        return false;
    }

    default boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        if (!(this instanceof Transition)) {
            return false;
        }
        if (contentKey == null || Intrinsics.areEqual(((Transition) this).getFromContent(), contentKey)) {
            return contentKey2 == null || Intrinsics.areEqual(((Transition) this).getToContent(), contentKey2);
        }
        return false;
    }

    default boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
        return isTransitioning(contentKey, contentKey2) || isTransitioning(contentKey2, contentKey);
    }

    default boolean isTransitioningFromOrTo(ContentKey contentKey) {
        return isTransitioning$default(this, contentKey, null, 2) || isTransitioning$default(this, null, contentKey, 1);
    }

    default boolean isTransitioningSets(Set<? extends ContentKey> set, Set<? extends ContentKey> set2) {
        if (!(this instanceof Transition)) {
            return false;
        }
        if (set == null || set.contains(((Transition) this).getFromContent())) {
            return set2 == null || set2.contains(((Transition) this).getToContent());
        }
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Transition implements ObservableTransitionState {
        public static final Companion Companion = new Companion();
        private final ContentKey fromContent;
        private final Flow isInPreviewStage;
        public final boolean isInitiatedByUserInput;
        private final Flow isUserInputOngoing;
        private final TransitionKey key;
        private final Flow previewProgress;
        private final Flow progress;
        private final ContentKey toContent;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes5.dex */
        public final class Companion {
            public final ShowOrHideOverlay hideOverlay(OverlayKey overlayKey, SceneKey sceneKey, Flow flow, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, TransitionKey transitionKey) {
                return new ShowOrHideOverlay(overlayKey, overlayKey, sceneKey, sceneKey, flow, flow2, z, flow3, flow4, flow5, transitionKey);
            }

            public final ChangeScene invoke(SceneKey sceneKey, SceneKey sceneKey2, Flow flow, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, Set<OverlayKey> set, TransitionKey transitionKey) {
                return new ChangeScene(sceneKey, sceneKey2, flow, set, flow2, z, flow3, flow4, flow5, transitionKey);
            }

            public final ShowOrHideOverlay showOverlay(OverlayKey overlayKey, SceneKey sceneKey, Flow flow, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, TransitionKey transitionKey) {
                return new ShowOrHideOverlay(overlayKey, sceneKey, overlayKey, sceneKey, flow, flow2, z, flow3, flow4, flow5, transitionKey);
            }
        }

        public Transition(ContentKey contentKey, ContentKey contentKey2, Flow flow, boolean z, Flow flow2, Flow flow3, Flow flow4, TransitionKey transitionKey) {
            this.fromContent = contentKey;
            this.toContent = contentKey2;
            this.progress = flow;
            this.isInitiatedByUserInput = z;
            this.isUserInputOngoing = flow2;
            this.previewProgress = flow3;
            this.isInPreviewStage = flow4;
            this.key = transitionKey;
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ Flow currentOverlays() {
            return super.currentOverlays();
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ Flow currentScene() {
            return super.currentScene();
        }

        public final ContentKey getFromContent() {
            return this.fromContent;
        }

        public final TransitionKey getKey() {
            return this.key;
        }

        public final Flow getPreviewProgress() {
            return this.previewProgress;
        }

        public final Flow getProgress() {
            return this.progress;
        }

        public final ContentKey getToContent() {
            return this.toContent;
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isIdle(ContentKey contentKey) {
            return super.isIdle(contentKey);
        }

        public final Flow isInPreviewStage() {
            return this.isInPreviewStage;
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
            return super.isTransitioning(contentKey, contentKey2);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
            return super.isTransitioningBetween(contentKey, contentKey2);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey) {
            return super.isTransitioningFromOrTo(contentKey);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioningSets(Set set, Set set2) {
            return super.isTransitioningSets(set, set2);
        }

        public final Flow isUserInputOngoing() {
            return this.isUserInputOngoing;
        }

        public String toString() {
            return StringsKt__IndentKt.trimMargin("Transition\n                |(from=" + this.fromContent + ",\n                | to=" + this.toContent + ",\n                | isInitiatedByUserInput=" + this.isInitiatedByUserInput + ",\n                | isUserInputOngoing=" + this.isUserInputOngoing + "\n                |)", "|");
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes5.dex */
        public final class ChangeScene extends Transition {
            private final Set<OverlayKey> currentOverlays;
            private final Flow currentScene;
            private final SceneKey fromScene;
            private final SceneKey toScene;

            public ChangeScene(SceneKey sceneKey, SceneKey sceneKey2, Flow flow, Set<OverlayKey> set, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, TransitionKey transitionKey) {
                super(sceneKey, sceneKey2, flow2, z, flow3, flow4, flow5, transitionKey);
                this.fromScene = sceneKey;
                this.toScene = sceneKey2;
                this.currentScene = flow;
                this.currentOverlays = set;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentOverlays() {
                return super.currentOverlays();
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentScene() {
                return super.currentScene();
            }

            public final Set<OverlayKey> getCurrentOverlays() {
                return this.currentOverlays;
            }

            public final Flow getCurrentScene() {
                return this.currentScene;
            }

            public final SceneKey getFromScene() {
                return this.fromScene;
            }

            public final SceneKey getToScene() {
                return this.toScene;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(ContentKey contentKey) {
                return super.isIdle(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioning(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioningBetween(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey) {
                return super.isTransitioningFromOrTo(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningSets(Set set, Set set2) {
                return super.isTransitioningSets(set, set2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
                return super.isIdle(sceneKey, overlayKey);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes5.dex */
        public abstract class OverlayTransition extends Transition {
            private final Flow currentOverlays;
            private final SceneKey currentScene;

            public OverlayTransition(ContentKey contentKey, ContentKey contentKey2, SceneKey sceneKey, Flow flow, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, TransitionKey transitionKey) {
                super(contentKey, contentKey2, flow2, z, flow3, flow4, flow5, transitionKey);
                this.currentScene = sceneKey;
                this.currentOverlays = flow;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentOverlays() {
                return super.currentOverlays();
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentScene() {
                return super.currentScene();
            }

            public final Flow getCurrentOverlays() {
                return this.currentOverlays;
            }

            public final SceneKey getCurrentScene() {
                return this.currentScene;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(ContentKey contentKey) {
                return super.isIdle(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioning(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioningBetween(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey) {
                return super.isTransitioningFromOrTo(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningSets(Set set, Set set2) {
                return super.isTransitioningSets(set, set2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
                return super.isIdle(sceneKey, overlayKey);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes5.dex */
        public final class ReplaceOverlay extends OverlayTransition {
            private final OverlayKey fromOverlay;
            private final OverlayKey toOverlay;

            public ReplaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, SceneKey sceneKey, Flow flow, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, TransitionKey transitionKey) {
                super(overlayKey, overlayKey2, sceneKey, flow, flow2, z, flow3, flow4, flow5, transitionKey);
                this.fromOverlay = overlayKey;
                this.toOverlay = overlayKey2;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentOverlays() {
                return super.currentOverlays();
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentScene() {
                return super.currentScene();
            }

            public final OverlayKey getFromOverlay() {
                return this.fromOverlay;
            }

            public final OverlayKey getToOverlay() {
                return this.toOverlay;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(ContentKey contentKey) {
                return super.isIdle(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioning(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioningBetween(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey) {
                return super.isTransitioningFromOrTo(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningSets(Set set, Set set2) {
                return super.isTransitioningSets(set, set2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
                return super.isIdle(sceneKey, overlayKey);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes5.dex */
        public final class ShowOrHideOverlay extends OverlayTransition {
            private final OverlayKey overlay;

            public ShowOrHideOverlay(OverlayKey overlayKey, ContentKey contentKey, ContentKey contentKey2, SceneKey sceneKey, Flow flow, Flow flow2, boolean z, Flow flow3, Flow flow4, Flow flow5, TransitionKey transitionKey) {
                super(contentKey, contentKey2, sceneKey, flow, flow2, z, flow3, flow4, flow5, transitionKey);
                this.overlay = overlayKey;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentOverlays() {
                return super.currentOverlays();
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ Flow currentScene() {
                return super.currentScene();
            }

            public final OverlayKey getOverlay() {
                return this.overlay;
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(ContentKey contentKey) {
                return super.isIdle(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioning(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
                return super.isTransitioningBetween(contentKey, contentKey2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey) {
                return super.isTransitioningFromOrTo(contentKey);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isTransitioningSets(Set set, Set set2) {
                return super.isTransitioningSets(set, set2);
            }

            @Override // com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition, com.android.compose.animation.scene.ObservableTransitionState.Transition, com.android.compose.animation.scene.ObservableTransitionState
            public /* bridge */ /* synthetic */ boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
                return super.isIdle(sceneKey, overlayKey);
            }
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
            return super.isIdle(sceneKey, overlayKey);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Idle implements ObservableTransitionState {
        private final Set<OverlayKey> currentOverlays;
        private final SceneKey currentScene;

        public Idle(SceneKey sceneKey, Set<OverlayKey> set) {
            this.currentScene = sceneKey;
            this.currentOverlays = set;
        }

        public final SceneKey component1() {
            return this.currentScene;
        }

        public final Set<OverlayKey> component2() {
            return this.currentOverlays;
        }

        public final Idle copy(SceneKey sceneKey, Set<OverlayKey> set) {
            return new Idle(sceneKey, set);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ Flow currentOverlays() {
            return super.currentOverlays();
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ Flow currentScene() {
            return super.currentScene();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return Intrinsics.areEqual(this.currentScene, idle.currentScene) && Intrinsics.areEqual(this.currentOverlays, idle.currentOverlays);
        }

        public final Set<OverlayKey> getCurrentOverlays() {
            return this.currentOverlays;
        }

        public final SceneKey getCurrentScene() {
            return this.currentScene;
        }

        public final int hashCode() {
            return this.currentOverlays.hashCode() + (this.currentScene.hashCode() * 31);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isIdle(ContentKey contentKey) {
            return super.isIdle(contentKey);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
            return super.isTransitioning(contentKey, contentKey2);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
            return super.isTransitioningBetween(contentKey, contentKey2);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey) {
            return super.isTransitioningFromOrTo(contentKey);
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isTransitioningSets(Set set, Set set2) {
            return super.isTransitioningSets(set, set2);
        }

        public String toString() {
            return "Idle(currentScene=" + this.currentScene + ", currentOverlays=" + this.currentOverlays + ")";
        }

        @Override // com.android.compose.animation.scene.ObservableTransitionState
        public /* bridge */ /* synthetic */ boolean isIdle(SceneKey sceneKey, OverlayKey overlayKey) {
            return super.isIdle(sceneKey, overlayKey);
        }

        public Idle(SceneKey sceneKey) {
            this(sceneKey, 0);
        }

        public /* synthetic */ Idle(SceneKey sceneKey, int i) {
            this(sceneKey, (Set<OverlayKey>) SetsKt__SetsKt.emptySet());
        }
    }

    default boolean isIdle(ContentKey contentKey) {
        if (contentKey instanceof SceneKey) {
            return isIdle$default(this, (SceneKey) contentKey, null, 2);
        }
        if (contentKey instanceof OverlayKey) {
            return isIdle$default(this, null, (OverlayKey) contentKey, 1);
        }
        if (contentKey == null) {
            return this instanceof Idle;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }
}
