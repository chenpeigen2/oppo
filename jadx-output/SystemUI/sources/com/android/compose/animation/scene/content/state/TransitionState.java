package com.android.compose.animation.scene.content.state;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.TransformationSpec;
import com.android.compose.animation.scene.TransformationSpecImpl;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.TransitionSpecImpl;
import com.android.mechanics.GestureContext;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.MutexImpl$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TransitionState {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Idle implements TransitionState {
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

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public Set<OverlayKey> getCurrentOverlays() {
            return this.currentOverlays;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public SceneKey getCurrentScene() {
            return this.currentScene;
        }

        public final int hashCode() {
            return this.currentOverlays.hashCode() + (this.currentScene.hashCode() * 31);
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isIdle(ContentKey contentKey) {
            return contentKey == null || contentKey.equals(getCurrentScene()) || CollectionsKt___CollectionsKt.contains(getCurrentOverlays(), contentKey);
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
            return false;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
            return false;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isTransitioningFromOrTo(ContentKey contentKey) {
            return false;
        }

        public String toString() {
            return "Idle(currentScene=" + this.currentScene + ", currentOverlays=" + this.currentOverlays + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class Transition implements TransitionState {
        private CoroutineScope _coroutineScope;
        private Integer _cuj;
        private String _cujTag;
        public Set currentOverlaysWhenTransitionStarted;
        public SceneKey currentSceneWhenTransitionStarted;
        private final ContentKey fromContent;
        private Animatable interruptionDecay;
        public boolean isPrepared;
        private final TransitionKey key;
        private TransformationSpecImpl previewTransformationSpec;
        private final Transition replacedTransition;
        private final ContentKey toContent;
        private final MutableState isProgressStable$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        private TransformationSpecImpl transformationSpec = TransformationSpec.Companion.getEmpty$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ChangeScene extends Transition {
            private final SceneKey fromScene;
            private final SceneKey toScene;

            public ChangeScene(SceneKey sceneKey, SceneKey sceneKey2, Transition transition) {
                super(sceneKey, sceneKey2, transition);
                this.fromScene = sceneKey;
                this.toScene = sceneKey2;
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition, com.android.compose.animation.scene.content.state.TransitionState
            public final Set<OverlayKey> getCurrentOverlays() {
                return getCurrentOverlaysWhenTransitionStarted();
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition, com.android.compose.animation.scene.content.state.TransitionState
            public abstract /* synthetic */ SceneKey getCurrentScene();

            public final SceneKey getFromScene() {
                return this.fromScene;
            }

            public final SceneKey getToScene() {
                return this.toScene;
            }

            public String toString() {
                return CarZone$$ExternalSyntheticOutline0.m("ChangeScene(fromScene=", this.fromScene.getDebugName(), ", toScene=", this.toScene.getDebugName(), ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class OverlayTransition extends Transition {
            private final State currentOverlays$delegate;

            public OverlayTransition(ContentKey contentKey, ContentKey contentKey2, Transition transition) {
                super(contentKey, contentKey2, transition);
                TransitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0 transitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0 = new TransitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0();
                transitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.currentOverlays$delegate = SnapshotStateKt.derivedStateOf(transitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0);
            }

            public abstract Set<OverlayKey> computeCurrentOverlays();

            @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition, com.android.compose.animation.scene.content.state.TransitionState
            public final Set<OverlayKey> getCurrentOverlays() {
                return (Set) this.currentOverlays$delegate.getValue();
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition, com.android.compose.animation.scene.content.state.TransitionState
            public final SceneKey getCurrentScene() {
                return getCurrentSceneWhenTransitionStarted();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ReplaceOverlay extends OverlayTransition {
            private final OverlayKey fromOverlay;
            private final OverlayKey toOverlay;

            public ReplaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, Transition transition) {
                super(overlayKey, overlayKey2, transition);
                this.fromOverlay = overlayKey;
                this.toOverlay = overlayKey2;
                if (Intrinsics.areEqual(overlayKey, overlayKey2)) {
                    MutexImpl$$ExternalSyntheticBUOutline0.m("fromOverlay (", overlayKey, ") and toOverlay (", overlayKey2, ") cannot be the same");
                    throw null;
                }
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition.OverlayTransition
            public final Set<OverlayKey> computeCurrentOverlays() {
                OverlayKey effectivelyShownOverlay = getEffectivelyShownOverlay();
                if (Intrinsics.areEqual(effectivelyShownOverlay, this.fromOverlay)) {
                    OverlayKey overlayKey = this.fromOverlay;
                    OverlayKey overlayKey2 = this.toOverlay;
                    Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
                    setCreateSetBuilder.addAll(getCurrentOverlaysWhenTransitionStarted());
                    setCreateSetBuilder.remove(overlayKey2);
                    setCreateSetBuilder.add(overlayKey);
                    return SetsKt__SetsJVMKt.build(setCreateSetBuilder);
                }
                if (Intrinsics.areEqual(effectivelyShownOverlay, this.toOverlay)) {
                    OverlayKey overlayKey3 = this.toOverlay;
                    OverlayKey overlayKey4 = this.fromOverlay;
                    Set setCreateSetBuilder2 = SetsKt__SetsJVMKt.createSetBuilder();
                    setCreateSetBuilder2.addAll(getCurrentOverlaysWhenTransitionStarted());
                    setCreateSetBuilder2.remove(overlayKey4);
                    setCreateSetBuilder2.add(overlayKey3);
                    return SetsKt__SetsJVMKt.build(setCreateSetBuilder2);
                }
                throw new IllegalStateException(("effectivelyShownOverlay=" + getEffectivelyShownOverlay() + ", should be equal to fromOverlay=" + this.fromOverlay + " or toOverlay=" + this.toOverlay).toString());
            }

            public abstract OverlayKey getEffectivelyShownOverlay();

            public final OverlayKey getFromOverlay() {
                return this.fromOverlay;
            }

            public final OverlayKey getToOverlay() {
                return this.toOverlay;
            }

            public String toString() {
                return CarZone$$ExternalSyntheticOutline0.m("ReplaceOverlay(fromOverlay=", this.fromOverlay.getDebugName(), ", toOverlay=", this.toOverlay.getDebugName(), ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ShowOrHideOverlay extends OverlayTransition {
            private final SceneKey fromOrToScene;
            private final OverlayKey overlay;

            public ShowOrHideOverlay(OverlayKey overlayKey, SceneKey sceneKey, ContentKey contentKey, ContentKey contentKey2, Transition transition) {
                super(contentKey, contentKey2, transition);
                this.overlay = overlayKey;
                this.fromOrToScene = sceneKey;
                if (Intrinsics.areEqual(contentKey, sceneKey) && Intrinsics.areEqual(contentKey2, overlayKey)) {
                    return;
                }
                if (Intrinsics.areEqual(contentKey, overlayKey) && Intrinsics.areEqual(contentKey2, sceneKey)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("invalid ShowOrHideOverlay transition:\n");
                sb.append("  fromContent: " + contentKey);
                sb.append('\n');
                sb.append("  toContent: " + contentKey2);
                sb.append('\n');
                sb.append("  fromOrToScene: " + sceneKey);
                sb.append('\n');
                sb.append("  overlay: " + overlayKey);
                sb.append('\n');
                throw new IllegalStateException(sb.toString().toString());
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition.OverlayTransition
            public final Set<OverlayKey> computeCurrentOverlays() {
                return isEffectivelyShown() ? SetsKt___SetsKt.plus(getCurrentOverlaysWhenTransitionStarted(), this.overlay) : SetsKt___SetsKt.minus(getCurrentOverlaysWhenTransitionStarted(), this.overlay);
            }

            public final SceneKey getFromOrToScene() {
                return this.fromOrToScene;
            }

            public final OverlayKey getOverlay() {
                return this.overlay;
            }

            public abstract boolean isEffectivelyShown();

            public String toString() {
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", ExifInterface$$ExternalSyntheticOutline1.m("ShowOrHideOverlay(overlay=", this.overlay.getDebugName(), ", fromOrToScene=", this.fromOrToScene.getDebugName(), ", isShowing="), Intrinsics.areEqual(this.overlay, getToContent()));
            }
        }

        public Transition(ContentKey contentKey, ContentKey contentKey2, Transition transition) {
            this.fromContent = contentKey;
            this.toContent = contentKey2;
            this.replacedTransition = transition;
            if (Intrinsics.areEqual(contentKey, contentKey2)) {
                MutexImpl$$ExternalSyntheticBUOutline0.m("fromContent (", contentKey, ") and toContent (", contentKey2, ") cannot be the same");
                throw null;
            }
            if (transition != null) {
                if (Intrinsics.areEqual(transition.fromContent, contentKey) && Intrinsics.areEqual(transition.toContent, contentKey2)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("invalid replacedTransition:\n");
                sb.append("  fromContent: " + contentKey);
                sb.append('\n');
                sb.append("  toContent: " + contentKey2);
                sb.append('\n');
                sb.append("  replacedTransition.fromContent: " + transition.fromContent);
                sb.append('\n');
                sb.append("  replacedTransition.toContent: " + transition.toContent);
                sb.append('\n');
                throw new IllegalStateException(sb.toString().toString());
            }
        }

        public static /* synthetic */ void getCuj$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setProgressStable(boolean z) {
            this.isProgressStable$delegate.setValue(Boolean.valueOf(z));
        }

        public final void checkIsPrepared(String str) {
            if (this.isPrepared) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("TransitionState.Transition.", str, " can be accessed only after the transition is prepared"));
        }

        public abstract void freezeAndAnimateToCurrentState();

        public final CoroutineScope getCoroutineScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            CoroutineScope coroutineScope = this._coroutineScope;
            if (coroutineScope != null) {
                return coroutineScope;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Transition.coroutineScope can only be accessed once the transition was started ");
            return null;
        }

        public final Integer getCuj() {
            return get_cuj$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }

        public final String getCujTag() {
            return get_cujTag$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public abstract /* synthetic */ Set getCurrentOverlays();

        public final Set<OverlayKey> getCurrentOverlaysWhenTransitionStarted() {
            Set<OverlayKey> set = this.currentOverlaysWhenTransitionStarted;
            if (set != null) {
                return set;
            }
            return null;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public abstract /* synthetic */ SceneKey getCurrentScene();

        public final SceneKey getCurrentSceneWhenTransitionStarted() {
            SceneKey sceneKey = this.currentSceneWhenTransitionStarted;
            if (sceneKey != null) {
                return sceneKey;
            }
            return null;
        }

        public final ContentKey getFromContent() {
            return this.fromContent;
        }

        public GestureContext getGestureContext() {
            return getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getDefaultGestureContext();
        }

        public TransitionKey getKey() {
            return this.key;
        }

        public float getPreviewProgress() {
            return 0.0f;
        }

        public float getPreviewProgressVelocity() {
            return 0.0f;
        }

        public final TransformationSpecImpl getPreviewTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            checkIsPrepared("previewTransformationSpec");
            return this.previewTransformationSpec;
        }

        public abstract float getProgress();

        public abstract float getProgressVelocity();

        public final Transition getReplacedTransition() {
            return this.replacedTransition;
        }

        public final ContentKey getToContent() {
            return this.toContent;
        }

        public final TransformationSpecImpl getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            checkIsPrepared("transformationSpec");
            return this.transformationSpec;
        }

        public final Integer get_cuj$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            checkIsPrepared("_cuj");
            return this._cuj;
        }

        public final String get_cujTag$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            checkIsPrepared("_cujTag");
            return this._cujTag;
        }

        public float interruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
            Transition transition = this.replacedTransition;
            if (transition != null) {
                return transition.interruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneTransitionLayoutImpl);
            }
            Animatable Animatable = this.interruptionDecay;
            if (Animatable == null) {
                Animatable = AnimatableKt.Animatable(1.0f, 0.001f);
                BuildersKt.launch$default(sceneTransitionLayoutImpl.getAnimationScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null, null, new TransitionState$Transition$interruptionProgress$create$1(Animatable, sceneTransitionLayoutImpl, null), 3);
                this.interruptionDecay = Animatable;
            }
            return ((Number) Animatable.getValue()).floatValue();
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isIdle(ContentKey contentKey) {
            return false;
        }

        public boolean isInPreviewStage() {
            return false;
        }

        public abstract boolean isInitiatedByUserInput();

        public final boolean isProgressStable() {
            return ((Boolean) this.isProgressStable$delegate.getValue()).booleanValue();
        }

        public final boolean isToCurrentContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            ContentKey contentKey = this.toContent;
            if (this instanceof ChangeScene) {
                return Intrinsics.areEqual(getCurrentScene(), contentKey);
            }
            if (this instanceof ReplaceOverlay) {
                return Intrinsics.areEqual(((ReplaceOverlay) this).getEffectivelyShownOverlay(), contentKey);
            }
            if (this instanceof ShowOrHideOverlay) {
                ShowOrHideOverlay showOrHideOverlay = (ShowOrHideOverlay) this;
                return showOrHideOverlay.isEffectivelyShown() == Intrinsics.areEqual(contentKey, showOrHideOverlay.getOverlay());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
            if (contentKey == null || Intrinsics.areEqual(this.fromContent, contentKey)) {
                return contentKey2 == null || Intrinsics.areEqual(this.toContent, contentKey2);
            }
            return false;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
            return isTransitioning(contentKey, contentKey2) || isTransitioning(contentKey2, contentKey);
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public boolean isTransitioningFromOrTo(ContentKey contentKey) {
            return Intrinsics.areEqual(this.fromContent, contentKey) || Intrinsics.areEqual(this.toContent, contentKey);
        }

        public abstract boolean isUserInputOngoing();

        public void onTransitionPrepared$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        }

        public final void prepare$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(TransitionSpecImpl transitionSpecImpl) {
            this.transformationSpec = transitionSpecImpl.transformationSpec(this);
            this.previewTransformationSpec = transitionSpecImpl.previewTransformationSpec(this);
            this._cuj = transitionSpecImpl.getCuj();
            this._cujTag = transitionSpecImpl.getCujTag();
            this.isPrepared = true;
            onTransitionPrepared$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }

        public final float progressTo(ContentKey contentKey) {
            if (Intrinsics.areEqual(contentKey, this.toContent)) {
                return getProgress();
            }
            if (Intrinsics.areEqual(contentKey, this.fromContent)) {
                return 1.0f - getProgress();
            }
            throw new IllegalArgumentException("content (" + contentKey + ") should be either toContent (" + this.toContent + ") or fromContent (" + this.fromContent + ")");
        }

        public abstract Object run(Continuation continuation);

        public final Object runInternal$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function0 function0, Continuation continuation) {
            if (this._coroutineScope == null) {
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new TransitionState$Transition$runInternal$3(this, function0, null), continuation);
                return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("A Transition can be started only once.");
            return null;
        }

        public final void setCurrentOverlaysWhenTransitionStarted(Set<OverlayKey> set) {
            this.currentOverlaysWhenTransitionStarted = set;
        }

        public final void setCurrentSceneWhenTransitionStarted(SceneKey sceneKey) {
            this.currentSceneWhenTransitionStarted = sceneKey;
        }

        public final void setTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(TransformationSpecImpl transformationSpecImpl) {
            this.transformationSpec = transformationSpecImpl;
        }
    }

    static /* synthetic */ boolean isTransitioning$default(TransitionState transitionState, ContentKey contentKey, ContentKey contentKey2, int i) {
        if ((i & 1) != 0) {
            contentKey = null;
        }
        if ((i & 2) != 0) {
            contentKey2 = null;
        }
        return transitionState.isTransitioning(contentKey, contentKey2);
    }

    Set<OverlayKey> getCurrentOverlays();

    SceneKey getCurrentScene();

    boolean isIdle(ContentKey contentKey);

    boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2);

    boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2);

    boolean isTransitioningFromOrTo(ContentKey contentKey);
}
