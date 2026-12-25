package com.android.compose.animation.scene;

import android.util.Log;
import android.view.ViewRootImpl;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableSceneTransitionLayoutStateImpl implements MutableSceneTransitionLayoutState {
    private Function1 canChangeScene;
    private Function1 canHideOverlay;
    private Function2 canReplaceOverlay;
    private Function1 canShowOverlay;
    private final Thread creationThread = Thread.currentThread();
    public boolean deferTransitionProgress;
    private final Set<TransitionState.Transition> finishedTransitions;
    private Function1 onSnap;
    private Function1 onTransitionEnd;
    private Function1 onTransitionStart;
    private final State transformationFactoriesWithElevation$delegate;
    private final MutableState transitionStates$delegate;
    private final Function0 uiDelegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface UiDelegate {
        CoroutineScope getCoroutineScope();

        MotionScheme getMotionScheme();

        SceneTransitions getTransitions();

        ViewRootImpl getViewRootImpl();

        void setTransitions(SceneTransitions sceneTransitions);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransition$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MutableSceneTransitionLayoutStateImpl.this.startTransition(null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransitionImmediately$1, reason: invalid class name and case insensitive filesystem */
    final class C11511 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $chain;
        final /* synthetic */ TransitionState.Transition $transition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11511(TransitionState.Transition transition, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$transition = transition;
            this.$chain = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MutableSceneTransitionLayoutStateImpl.this.new C11511(this.$transition, this.$chain, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = MutableSceneTransitionLayoutStateImpl.this;
                TransitionState.Transition transition = this.$transition;
                boolean z = this.$chain;
                this.label = 1;
                if (mutableSceneTransitionLayoutStateImpl.startTransition(transition, z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$whLzmp-CBjF8y_vi7ij3YnMv0vU, reason: not valid java name */
    public static Unit m4897$r8$lambda$whLzmpCBjF8y_vi7ij3YnMv0vU(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, TransitionState.Transition transition) {
        mutableSceneTransitionLayoutStateImpl.onTransitionStart.invoke(transition);
        return Unit.INSTANCE;
    }

    public MutableSceneTransitionLayoutStateImpl(SceneKey sceneKey, Set<OverlayKey> set, Function1 function1, Function1 function12, Function1 function13, Function2 function2, Function1 function14, Function1 function15, Function1 function16, boolean z, Function0 function0) {
        this.canChangeScene = function1;
        this.canShowOverlay = function12;
        this.canHideOverlay = function13;
        this.canReplaceOverlay = function2;
        this.onTransitionStart = function14;
        this.onTransitionEnd = function15;
        this.onSnap = function16;
        this.deferTransitionProgress = z;
        this.uiDelegate = function0;
        this.transitionStates$delegate = SnapshotStateKt.mutableStateOf(CollectionsKt__CollectionsJVMKt.listOf(new TransitionState.Idle(sceneKey, set)), SnapshotStateKt.structuralEqualityPolicy());
        MutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1 mutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1 = new MutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1();
        mutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.transformationFactoriesWithElevation$delegate = SnapshotStateKt.derivedStateOf(mutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1);
        this.finishedTransitions = new LinkedHashSet();
    }

    public static /* synthetic */ void getFinishedTransitions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout$annotations() {
    }

    private final List<SharedElementTransformation.Factory> getTransformationFactoriesWithElevation() {
        return (List) this.transformationFactoriesWithElevation$delegate.getValue();
    }

    public static final void replaceOverlay$animate$12(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey, TransitionState.Transition.ReplaceOverlay replaceOverlay, boolean z) {
        if (coroutineScope == null) {
            coroutineScope = ((UiDelegate) mutableSceneTransitionLayoutStateImpl.uiDelegate.invoke()).getCoroutineScope();
        }
        AnimateOverlayKt.replaceOverlay(coroutineScope, mutableSceneTransitionLayoutStateImpl, z ? overlayKey : overlayKey2, z ? overlayKey2 : overlayKey, transitionKey, replaceOverlay, z);
    }

    private final void setTransitionStates(List<? extends TransitionState> list) {
        this.transitionStates$delegate.setValue(list);
    }

    public final void addTransitionToTransitionStates(TransitionState.Transition transition, boolean z) {
        TransitionState transitionState = (TransitionState) CollectionsKt___CollectionsKt.last((List) getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        if (transitionState instanceof TransitionState.Idle) {
            if (getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() == 1) {
                setTransitionStates(CollectionsKt__CollectionsJVMKt.listOf(transition));
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            }
        }
        if (!(transitionState instanceof TransitionState.Transition)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        ((TransitionState.Transition) transitionState).freezeAndAnimateToCurrentState();
        boolean z2 = getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() >= 100;
        if (z && !z2) {
            setTransitionStates(CollectionsKt___CollectionsKt.plus((Collection<? extends TransitionState.Transition>) getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), transition));
            return;
        }
        if (z2) {
            StringBuilder sb = new StringBuilder("Potential leak detected in SceneTransitionLayoutState!\n  Some transition(s) never called STLState.finishTransition().\n");
            sb.append("  Transitions (size=" + getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() + "):");
            sb.append('\n');
            List<TransitionState> transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            int size = transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
            for (int i = 0; i < size; i++) {
                TransitionState.Transition transition2 = (TransitionState.Transition) transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
                ContentKey fromContent = transition2.getFromContent();
                ContentKey toContent = transition2.getToContent();
                sb.append("  [" + (this.finishedTransitions.contains(transition2) ? SurfaceAnimValueHolder.PROPERTY_X : " ") + "] " + fromContent + " => " + toContent + " (" + transition2 + ")");
                sb.append('\n');
            }
            Log.wtf("SceneTransitionLayoutState", sb.toString());
        }
        List<TransitionState.Transition> currentTransitions = getCurrentTransitions();
        int size2 = currentTransitions.size();
        for (int i2 = 0; i2 < size2; i2++) {
            finishTransition(currentTransitions.get(i2));
        }
        if (getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        } else if (getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(0) instanceof TransitionState.Idle) {
            setTransitionStates(CollectionsKt__CollectionsJVMKt.listOf(transition));
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        }
    }

    public final void checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.creationThread;
        if (threadCurrentThread == thread) {
            return;
        }
        throw new IllegalStateException(StringsKt__IndentKt.trimIndent("\n                    Only the original thread that created a SceneTransitionLayoutState can mutate it\n                      Expected: " + thread.getName() + "\n                      Current: " + threadCurrentThread.getName() + "\n                ").toString());
    }

    public final void finishTransition(TransitionState.Transition transition) {
        checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (this.finishedTransitions.contains(transition)) {
            return;
        }
        CoroutineScopeKt.cancel(transition.getCoroutineScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null);
        List<TransitionState> transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.contains(transition)) {
            Log.i("SceneTransitionLayoutState", "finishTransition(transition=" + transition + ")");
            List<TransitionState> list = transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!(transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i) instanceof TransitionState.Transition)) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                    return;
                }
            }
            this.finishedTransitions.add(transition);
            if (this.finishedTransitions.size() != transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size()) {
                return;
            }
            TransitionState transitionState = (TransitionState) CollectionsKt___CollectionsKt.last((List) transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!CollectionsKt___CollectionsKt.contains(this.finishedTransitions, transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i2))) {
                    return;
                }
            }
            TransitionState.Idle idle = new TransitionState.Idle(transitionState.getCurrentScene(), transitionState.getCurrentOverlays());
            Log.i("SceneTransitionLayoutState", "all transitions finished. idle=" + idle);
            this.finishedTransitions.clear();
            setTransitionStates(CollectionsKt__CollectionsJVMKt.listOf(idle));
        }
    }

    public final Function1 getCanChangeScene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.canChangeScene;
    }

    public final Function1 getCanHideOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.canHideOverlay;
    }

    public final Function2 getCanReplaceOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.canReplaceOverlay;
    }

    public final Function1 getCanShowOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.canShowOverlay;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public Set<OverlayKey> getCurrentOverlays() {
        return getTransitionState().getCurrentOverlays();
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public SceneKey getCurrentScene() {
        return getTransitionState().getCurrentScene();
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public /* bridge */ /* synthetic */ TransitionState.Transition getCurrentTransition() {
        return super.getCurrentTransition();
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public List<TransitionState.Transition> getCurrentTransitions() {
        if (!(CollectionsKt___CollectionsKt.last((List) getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) instanceof TransitionState.Idle)) {
            return getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        if (getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() == 1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        return null;
    }

    public final boolean getDeferTransitionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.deferTransitionProgress;
    }

    public final Set<TransitionState.Transition> getFinishedTransitions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.finishedTransitions;
    }

    public final MotionScheme getMotionScheme() {
        return ((UiDelegate) this.uiDelegate.invoke()).getMotionScheme();
    }

    public final Function1 getOnSnap$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.onSnap;
    }

    public final Function1 getOnTransitionEnd$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.onTransitionEnd;
    }

    public final Function1 getOnTransitionStart$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.onTransitionStart;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public TransitionState getTransitionState() {
        return getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(CollectionsKt__CollectionsKt.getLastIndex(getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()));
    }

    public final List<TransitionState> getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return (List) this.transitionStates$delegate.getValue();
    }

    public final SceneTransitions getTransitions() {
        return ((UiDelegate) this.uiDelegate.invoke()).getTransitions();
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    public void hideOverlay(OverlayKey overlayKey, CoroutineScope coroutineScope, TransitionKey transitionKey) {
        checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        TransitionState transitionState = getTransitionState();
        if (transitionState.getCurrentOverlays().contains(overlayKey)) {
            SceneKey currentScene = transitionState.getCurrentScene();
            if (transitionState instanceof TransitionState.Transition.ShowOrHideOverlay) {
                TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = (TransitionState.Transition.ShowOrHideOverlay) transitionState;
                if (Intrinsics.areEqual(showOrHideOverlay.getOverlay(), overlayKey) && Intrinsics.areEqual(showOrHideOverlay.getFromOrToScene(), currentScene)) {
                    boolean zAreEqual = Intrinsics.areEqual(overlayKey, showOrHideOverlay.getToContent());
                    if (coroutineScope == null) {
                        coroutineScope = ((UiDelegate) this.uiDelegate.invoke()).getCoroutineScope();
                    }
                    AnimateOverlayKt.showOrHideOverlay(coroutineScope, this, overlayKey, currentScene, false, transitionKey, showOrHideOverlay, zAreEqual);
                    return;
                }
            }
            if (coroutineScope == null) {
                coroutineScope = ((UiDelegate) this.uiDelegate.invoke()).getCoroutineScope();
            }
            AnimateOverlayKt.showOrHideOverlay(coroutineScope, this, overlayKey, currentScene, false, transitionKey, null, false);
        }
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isCurrentScene(SceneKey sceneKey) {
        return Intrinsics.areEqual(getTransitionState().getCurrentScene(), sceneKey);
    }

    public final boolean isElevationPossible$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ContentKey contentKey, ElementKey elementKey) {
        if (getTransformationFactoriesWithElevation().isEmpty()) {
            return false;
        }
        List<SharedElementTransformation.Factory> transformationFactoriesWithElevation = getTransformationFactoriesWithElevation();
        int size = transformationFactoriesWithElevation.size();
        for (int i = 0; i < size; i++) {
            SharedElementTransformation.Factory factory = transformationFactoriesWithElevation.get(i);
            if (Intrinsics.areEqual(factory.getElevateInContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), contentKey) && (elementKey == null || factory.getMatcher$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().matches(elementKey, contentKey))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isIdle(ContentKey contentKey) {
        return getTransitionState().isIdle(contentKey);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isInCurrentOverlays(OverlayKey overlayKey) {
        return getTransitionState().getCurrentOverlays().contains(overlayKey);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        TransitionState.Transition currentTransition = getCurrentTransition();
        if (currentTransition == null) {
            return false;
        }
        return currentTransition.isTransitioning(contentKey, contentKey2);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
        TransitionState.Transition currentTransition = getCurrentTransition();
        if (currentTransition == null) {
            return false;
        }
        return currentTransition.isTransitioningBetween(contentKey, contentKey2);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioningFromOrTo(ContentKey contentKey) {
        TransitionState.Transition currentTransition = getCurrentTransition();
        if (currentTransition == null) {
            return false;
        }
        return currentTransition.isTransitioningFromOrTo(contentKey);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    public void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, CoroutineScope coroutineScope, TransitionKey transitionKey) {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl;
        OverlayKey overlayKey3;
        OverlayKey overlayKey4;
        CoroutineScope coroutineScope2;
        TransitionKey transitionKey2;
        checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        TransitionState transitionState = getTransitionState();
        if (Intrinsics.areEqual(overlayKey, overlayKey2)) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("replaceOverlay must be called with different overlays (from = to = ", overlayKey.getDebugName(), ")"));
            return;
        }
        if (!transitionState.getCurrentOverlays().contains(overlayKey)) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) CursorUtil$$ExternalSyntheticOutline0.m("Overlay ", overlayKey.getDebugName(), " is not shown so it can't be replaced by ", overlayKey2.getDebugName()));
            return;
        }
        if (transitionState.getCurrentOverlays().contains(overlayKey2)) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) CursorUtil$$ExternalSyntheticOutline0.m("Overlay ", overlayKey2.getDebugName(), " is already shown so it can't replace ", overlayKey.getDebugName()));
            return;
        }
        if (transitionState instanceof TransitionState.Transition.ReplaceOverlay) {
            TransitionState.Transition.ReplaceOverlay replaceOverlay = (TransitionState.Transition.ReplaceOverlay) transitionState;
            if (Intrinsics.areEqual(replaceOverlay.getFromOverlay(), overlayKey) && Intrinsics.areEqual(replaceOverlay.getToOverlay(), overlayKey2)) {
                replaceOverlay$animate$12(coroutineScope, this, overlayKey2, overlayKey, transitionKey, replaceOverlay, false);
                return;
            }
            mutableSceneTransitionLayoutStateImpl = this;
            overlayKey3 = overlayKey;
            if (Intrinsics.areEqual(replaceOverlay.getFromOverlay(), overlayKey2) && Intrinsics.areEqual(replaceOverlay.getToOverlay(), overlayKey3)) {
                replaceOverlay$animate$12(coroutineScope, mutableSceneTransitionLayoutStateImpl, overlayKey2, overlayKey3, transitionKey, replaceOverlay, true);
                return;
            } else {
                coroutineScope2 = coroutineScope;
                overlayKey4 = overlayKey2;
                transitionKey2 = transitionKey;
            }
        } else {
            mutableSceneTransitionLayoutStateImpl = this;
            overlayKey3 = overlayKey;
            overlayKey4 = overlayKey2;
            coroutineScope2 = coroutineScope;
            transitionKey2 = transitionKey;
        }
        replaceOverlay$animate$12(coroutineScope2, mutableSceneTransitionLayoutStateImpl, overlayKey4, overlayKey3, transitionKey2, null, false);
    }

    public final void setCanChangeScene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1) {
        this.canChangeScene = function1;
    }

    public final void setCanHideOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1) {
        this.canHideOverlay = function1;
    }

    public final void setCanReplaceOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function2 function2) {
        this.canReplaceOverlay = function2;
    }

    public final void setCanShowOverlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1) {
        this.canShowOverlay = function1;
    }

    public final void setDeferTransitionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(boolean z) {
        this.deferTransitionProgress = z;
    }

    public final void setOnSnap$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1) {
        this.onSnap = function1;
    }

    public final void setOnTransitionEnd$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1) {
        this.onTransitionEnd = function1;
    }

    public final void setOnTransitionStart$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1) {
        this.onTransitionStart = function1;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    public Pair<TransitionState.Transition.ChangeScene, Job> setTargetScene(SceneKey sceneKey, CoroutineScope coroutineScope, TransitionKey transitionKey) {
        checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (coroutineScope == null) {
            coroutineScope = ((UiDelegate) this.uiDelegate.invoke()).getCoroutineScope();
        }
        return AnimateToSceneKt.animateToScene(coroutineScope, this, sceneKey, transitionKey);
    }

    public final void setTransitions(SceneTransitions sceneTransitions) {
        ((UiDelegate) this.uiDelegate.invoke()).setTransitions(sceneTransitions);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    public void showOverlay(OverlayKey overlayKey, CoroutineScope coroutineScope, TransitionKey transitionKey) {
        checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        TransitionState transitionState = getTransitionState();
        if (transitionState.getCurrentOverlays().contains(overlayKey)) {
            return;
        }
        SceneKey currentScene = transitionState.getCurrentScene();
        if (transitionState instanceof TransitionState.Transition.ShowOrHideOverlay) {
            TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = (TransitionState.Transition.ShowOrHideOverlay) transitionState;
            if (Intrinsics.areEqual(showOrHideOverlay.getOverlay(), overlayKey) && Intrinsics.areEqual(showOrHideOverlay.getFromOrToScene(), currentScene)) {
                boolean zAreEqual = Intrinsics.areEqual(overlayKey, showOrHideOverlay.getFromContent());
                if (coroutineScope == null) {
                    coroutineScope = ((UiDelegate) this.uiDelegate.invoke()).getCoroutineScope();
                }
                AnimateOverlayKt.showOrHideOverlay(coroutineScope, this, overlayKey, currentScene, true, transitionKey, showOrHideOverlay, zAreEqual);
                return;
            }
        }
        if (coroutineScope == null) {
            coroutineScope = ((UiDelegate) this.uiDelegate.invoke()).getCoroutineScope();
        }
        AnimateOverlayKt.showOrHideOverlay(coroutineScope, this, overlayKey, currentScene, true, transitionKey, null, false);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState, com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState
    public void snapTo(SceneKey sceneKey, Set<OverlayKey> set) {
        Log.i("SceneTransitionLayoutState", "snapTo(scene=" + sceneKey + ", overlays=" + set + ")");
        checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        List<TransitionState.Transition> currentTransitions = getCurrentTransitions();
        int size = currentTransitions.size();
        for (int i = 0; i < size; i++) {
            finishTransition(currentTransitions.get(i));
        }
        if (getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        } else {
            if (!getCurrentTransitions().isEmpty()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            }
            TransitionState.Idle idle = new TransitionState.Idle(sceneKey, set);
            setTransitionStates(CollectionsKt__CollectionsJVMKt.listOf(idle));
            this.onSnap.invoke(idle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object startTransition(com.android.compose.animation.scene.content.state.TransitionState.Transition r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransition$1 r0 = (com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransition$1 r0 = new com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransition$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$0
            com.android.compose.animation.scene.content.state.TransitionState$Transition r7 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2e
            goto Lc7
        L2e:
            r8 = move-exception
            goto Ld2
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "startTransition(transition="
            r9.<init>(r2)
            r9.append(r7)
            java.lang.String r2 = ", chain="
            r9.append(r2)
            r9.append(r8)
            java.lang.String r2 = ")"
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            java.lang.String r4 = "SceneTransitionLayoutState"
            android.util.Log.i(r4, r9)
            r6.checkThread$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            kotlin.jvm.functions.Function0 r9 = r6.uiDelegate
            java.lang.Object r9 = r9.invoke()
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$UiDelegate r9 = (com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate) r9
            android.view.ViewRootImpl r9 = r9.getViewRootImpl()
            if (r9 == 0) goto L82
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "startTransition("
            r4.<init>(r5)
            r4.append(r7)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r9.notifyRendererOfExpensiveFrame(r2)
        L82:
            com.android.compose.animation.scene.content.state.TransitionState r9 = r6.getTransitionState()
            com.android.compose.animation.scene.SceneKey r2 = r9.getCurrentScene()
            r7.setCurrentSceneWhenTransitionStarted(r2)
            java.util.Set r9 = r9.getCurrentOverlays()
            r7.setCurrentOverlaysWhenTransitionStarted(r9)
            com.android.compose.animation.scene.ContentKey r9 = r7.getFromContent()
            com.android.compose.animation.scene.ContentKey r2 = r7.getToContent()
            com.android.compose.animation.scene.SceneTransitions r4 = r6.getTransitions()
            com.android.compose.animation.scene.TransitionKey r5 = r7.getKey()
            com.android.compose.animation.scene.TransitionSpecImpl r9 = r4.transitionSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(r9, r2, r5)
            r7.prepare$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(r9)
            r6.addTransitionToTransitionStates(r7, r8)     // Catch: java.lang.Throwable -> L2e
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0 r9 = new com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L2e
            r9.<init>()     // Catch: java.lang.Throwable -> L2e
            r9.f$0 = r6     // Catch: java.lang.Throwable -> L2e
            r9.f$1 = r7     // Catch: java.lang.Throwable -> L2e
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L2e
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2e
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = r7.runInternal$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(r9, r0)     // Catch: java.lang.Throwable -> L2e
            if (r8 != r1) goto Lc7
            return r1
        Lc7:
            r6.finishTransition(r7)
            kotlin.jvm.functions.Function1 r6 = r6.onTransitionEnd
            r6.invoke(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        Ld2:
            r6.finishTransition(r7)
            kotlin.jvm.functions.Function1 r6 = r6.onTransitionEnd
            r6.invoke(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.startTransition(com.android.compose.animation.scene.content.state.TransitionState$Transition, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    public Job startTransitionImmediately(TransitionState.Transition transition, boolean z) {
        return startTransitionImmediately(((UiDelegate) this.uiDelegate.invoke()).getCoroutineScope(), transition, z);
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutState
    public Job startTransitionImmediately(CoroutineScope coroutineScope, TransitionState.Transition transition, boolean z) {
        return BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new C11511(transition, z, null), 1);
    }
}
