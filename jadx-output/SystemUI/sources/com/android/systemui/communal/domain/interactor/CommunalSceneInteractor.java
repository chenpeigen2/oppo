package com.android.systemui.communal.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.communal.data.repository.CommunalSceneRepository;
import com.android.systemui.communal.data.repository.CommunalSceneRepositoryImpl;
import com.android.systemui.communal.shared.log.CommunalSceneLogger;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CommunalSceneInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "CommunalSceneInteractor";
    private final MutableStateFlow _editModeState;
    private final MutableStateFlow _isLaunchingWidget;
    private final CoroutineScope applicationScope;
    private final StateFlow currentScene;
    private final StateFlow editModeState;
    private final Flow isCommunalCurrentScene;
    private final Flow isCommunalSceneTransitioning;
    private final StateFlow isCommunalVisible;
    private final StateFlow isIdleOnCommunal;
    private final Flow isIdleOnCommunalNotEditMode;
    private final StateFlow isLaunchingWidget;
    private final Flow isTransitioningToOrIdleOnCommunal;
    private final KeyguardStateController keyguardStateController;
    private final CommunalSceneLogger logger;
    private final CoroutineDispatcher mainImmediateDispatcher;
    private final Set<OnSceneAboutToChangeListener> onSceneAboutToChangeListener;
    private final CommunalSceneRepository repository;
    private final StateFlow rotatedToPortrait;
    private final SceneInteractor sceneInteractor;
    private final StateFlow targetSceneChanged;
    private final StateFlow transitionStateFlow;
    private Flow willRotateToPortrait;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnSceneAboutToChangeListener {
        void onSceneAboutToChange(SceneKey sceneKey, KeyguardState keyguardState);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$changeScene$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardState $keyguardState;
        final /* synthetic */ String $loggingReason;
        final /* synthetic */ SceneKey $newScene;
        final /* synthetic */ TransitionKey $transitionKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, Continuation continuation) {
            super(2, continuation);
            this.$newScene = sceneKey;
            this.$loggingReason = str;
            this.$transitionKey = transitionKey;
            this.$keyguardState = keyguardState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalSceneInteractor.this.new AnonymousClass1(this.$newScene, this.$loggingReason, this.$transitionKey, this.$keyguardState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KeyguardState keyguardState;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(CommunalSceneInteractor.this.getCurrentScene().getValue(), this.$newScene)) {
                if (Intrinsics.areEqual(this.$newScene, CommunalScenes.Blank) && (keyguardState = this.$keyguardState) != null) {
                    CommunalSceneInteractor.access$notifyListeners(CommunalSceneInteractor.this, this.$newScene, keyguardState);
                }
                return Unit.INSTANCE;
            }
            CommunalSceneInteractor.this.logger.logSceneChangeRequested((SceneKey) CommunalSceneInteractor.this.getCurrentScene().getValue(), this.$newScene, this.$loggingReason, false);
            CommunalSceneInteractor.access$notifyListeners(CommunalSceneInteractor.this, this.$newScene, this.$keyguardState);
            CommunalSceneInteractor.this.repository.changeScene(this.$newScene, this.$transitionKey);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$showHubFromPowerButton$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12741 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $loggingReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12741(String str, Continuation continuation) {
            super(2, continuation);
            this.$loggingReason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalSceneInteractor.this.new C12741(this.$loggingReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Object value = CommunalSceneInteractor.this.getCurrentScene().getValue();
            SceneKey sceneKey = CommunalScenes.Communal;
            if (Intrinsics.areEqual(value, sceneKey)) {
                return Unit.INSTANCE;
            }
            CommunalSceneInteractor.this.logger.logSceneChangeRequested((SceneKey) CommunalSceneInteractor.this.getCurrentScene().getValue(), sceneKey, this.$loggingReason, true);
            CommunalSceneInteractor.access$notifyListeners(CommunalSceneInteractor.this, sceneKey, null);
            ((CommunalSceneRepositoryImpl) CommunalSceneInteractor.this.repository).showHubFromPowerButton();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$snapToScene$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12751 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ KeyguardState $keyguardState;
        final /* synthetic */ String $loggingReason;
        final /* synthetic */ SceneKey $newScene;
        int label;
        final /* synthetic */ CommunalSceneInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12751(long j, CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, String str, KeyguardState keyguardState, Continuation continuation) {
            super(2, continuation);
            this.$delayMillis = j;
            this.this$0 = communalSceneInteractor;
            this.$newScene = sceneKey;
            this.$loggingReason = str;
            this.$keyguardState = keyguardState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12751(this.$delayMillis, this.this$0, this.$newScene, this.$loggingReason, this.$keyguardState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayMillis;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (Intrinsics.areEqual(this.this$0.getCurrentScene().getValue(), this.$newScene)) {
                return Unit.INSTANCE;
            }
            this.this$0.logger.logSceneChangeRequested((SceneKey) this.this$0.getCurrentScene().getValue(), this.$newScene, this.$loggingReason, true);
            CommunalSceneInteractor.access$notifyListeners(this.this$0, this.$newScene, this.$keyguardState);
            this.this$0.repository.instantlyTransitionTo(this.$newScene, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$transitionProgressToScene$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public CommunalSceneInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CommunalSceneRepository communalSceneRepository, CommunalSceneLogger communalSceneLogger, SceneInteractor sceneInteractor, KeyguardStateController keyguardStateController) {
        this.applicationScope = coroutineScope;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.repository = communalSceneRepository;
        this.logger = communalSceneLogger;
        this.sceneInteractor = sceneInteractor;
        this.keyguardStateController = keyguardStateController;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isLaunchingWidget = MutableStateFlow;
        this.isLaunchingWidget = FlowKt.asStateFlow(MutableStateFlow);
        StateFlow communalContainerOrientation = communalSceneRepository.getCommunalContainerOrientation();
        CommunalSceneInteractor$special$$inlined$map$1 communalSceneInteractor$special$$inlined$map$1 = new CommunalSceneInteractor$special$$inlined$map$1();
        communalSceneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = communalContainerOrientation;
        communalSceneInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.willRotateToPortrait = FlowKt.distinctUntilChanged(communalSceneInteractor$special$$inlined$map$1);
        Flow flowPairwiseBy = com.android.systemui.util.kotlin.FlowKt.pairwiseBy(communalSceneRepository.getCommunalContainerOrientation(), bool, new CommunalSceneInteractor$rotatedToPortrait$1(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.rotatedToPortrait = FlowKt.stateIn(flowPairwiseBy, coroutineScope, companion.getEagerly(), bool);
        this.onSceneAboutToChangeListener = new LinkedHashSet();
        StateFlow stateFlowStateIn = FlowKt.stateIn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(communalSceneRepository.getCurrentScene(), communalSceneRepository.getCurrentScene().getValue(), new CommunalSceneInteractor$currentScene$1(this, null)), coroutineScope, companion.getEagerly(), communalSceneRepository.getCurrentScene().getValue());
        this.currentScene = stateFlowStateIn;
        this.targetSceneChanged = FlowKt.stateIn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(stateFlowStateIn, communalSceneRepository.getCurrentScene().getValue(), new CommunalSceneInteractor$targetSceneChanged$1(3, null)), coroutineScope, companion.getEagerly(), bool);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._editModeState = MutableStateFlow2;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.editModeState = stateFlowAsStateFlow;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.onEach(communalSceneRepository.getTransitionStateFlow(), new CommunalSceneInteractor$transitionStateFlow$1(this, null)), coroutineScope, companion.getEagerly(), communalSceneRepository.getTransitionStateFlow().getValue());
        this.transitionStateFlow = stateFlowStateIn2;
        int i = 0;
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$2 = new CommunalSceneInteractor$special$$inlined$map$2(i);
        communalSceneInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn2;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(communalSceneInteractor$special$$inlined$map$2, coroutineScope, companion.getEagerly(), bool);
        this.isIdleOnCommunal = stateFlowStateIn3;
        Flow flowTransformLatest = FlowKt.transformLatest(stateFlowStateIn2, new CommunalSceneInteractor$special$$inlined$flatMapLatest$1(3, null));
        CommunalSceneInteractor$special$$inlined$map$3 communalSceneInteractor$special$$inlined$map$3 = new CommunalSceneInteractor$special$$inlined$map$3(i);
        communalSceneInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        this.isCommunalCurrentScene = communalSceneInteractor$special$$inlined$map$3;
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$22 = new CommunalSceneInteractor$special$$inlined$map$2(1);
        communalSceneInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowAsStateFlow;
        VarHandle.storeStoreFence();
        this.isIdleOnCommunalNotEditMode = BooleanFlowOperators.allOf(stateFlowStateIn3, communalSceneInteractor$special$$inlined$map$22);
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$23 = new CommunalSceneInteractor$special$$inlined$map$2(2);
        communalSceneInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = stateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.isCommunalVisible = FlowKt.stateIn(communalSceneInteractor$special$$inlined$map$23, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$24 = new CommunalSceneInteractor$special$$inlined$map$2(3);
        communalSceneInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = stateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.isTransitioningToOrIdleOnCommunal = FlowKt.stateIn(communalSceneInteractor$special$$inlined$map$24, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$25 = new CommunalSceneInteractor$special$$inlined$map$2(4);
        communalSceneInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = stateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.isCommunalSceneTransitioning = FlowKt.distinctUntilChanged(communalSceneInteractor$special$$inlined$map$25);
    }

    public static final void access$notifyListeners(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, KeyguardState keyguardState) {
        Iterator<T> it = communalSceneInteractor.onSceneAboutToChangeListener.iterator();
        while (it.hasNext()) {
            ((OnSceneAboutToChangeListener) it.next()).onSceneAboutToChange(sceneKey, keyguardState);
        }
    }

    public static /* synthetic */ void changeScene$default(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, int i) {
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        if ((i & 8) != 0) {
            keyguardState = null;
        }
        communalSceneInteractor.changeScene(sceneKey, str, transitionKey, keyguardState);
    }

    public static /* synthetic */ void snapToScene$default(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, String str, long j, KeyguardState keyguardState, int i) {
        if ((i & 4) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            keyguardState = null;
        }
        communalSceneInteractor.snapToScene(sceneKey, str, j2, keyguardState);
    }

    @Deprecated
    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneInteractor#changeScene", this.mainImmediateDispatcher, null, new AnonymousClass1(sceneKey, str, transitionKey, keyguardState, null), 4);
    }

    public final StateFlow getCurrentScene() {
        return this.currentScene;
    }

    public final StateFlow getEditModeState() {
        return this.editModeState;
    }

    public final StateFlow getRotatedToPortrait() {
        return this.rotatedToPortrait;
    }

    public final StateFlow getTargetSceneChanged() {
        return this.targetSceneChanged;
    }

    public final StateFlow getTransitionStateFlow() {
        return this.transitionStateFlow;
    }

    public final Flow getWillRotateToPortrait() {
        return this.willRotateToPortrait;
    }

    public final Flow isCommunalCurrentScene() {
        return this.isCommunalCurrentScene;
    }

    public final Flow isCommunalSceneTransitioning() {
        return this.isCommunalSceneTransitioning;
    }

    public final StateFlow isCommunalVisible() {
        return this.isCommunalVisible;
    }

    public final StateFlow isIdleOnCommunal() {
        return this.isIdleOnCommunal;
    }

    public final Flow isIdleOnCommunalNotEditMode() {
        return this.isIdleOnCommunalNotEditMode;
    }

    public final StateFlow isLaunchingWidget() {
        return this.isLaunchingWidget;
    }

    public final Flow isTransitioningToOrIdleOnCommunal() {
        return this.isTransitioningToOrIdleOnCommunal;
    }

    public final void registerSceneStateProcessor(OnSceneAboutToChangeListener onSceneAboutToChangeListener) {
        this.onSceneAboutToChangeListener.add(onSceneAboutToChangeListener);
    }

    public final void setCommunalContainerOrientation(int i) {
        this.repository.setCommunalContainerOrientation(i);
    }

    public final void setEditModeState(EditModeState editModeState) {
        this._editModeState.setValue(editModeState);
    }

    public final void setIsLaunchingWidget(boolean z) {
        this._isLaunchingWidget.setValue(Boolean.valueOf(z));
    }

    public final void setTransitionState(Flow flow) {
        this.repository.setTransitionState(flow);
    }

    public final void setWillRotateToPortrait(Flow flow) {
        this.willRotateToPortrait = flow;
    }

    public final void showHubFromPowerButton() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneInteractor#showHubFromPowerButton", this.mainImmediateDispatcher, null, new C12741("showing hub from power button", null), 4);
    }

    @Deprecated
    public final void snapToScene(SceneKey sceneKey, String str, long j, KeyguardState keyguardState) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneInteractor#snapToScene", this.mainImmediateDispatcher, null, new C12751(j, this, sceneKey, str, keyguardState, null), 4);
    }

    public final Flow transitionProgressToScene(SceneKey sceneKey) {
        return FlowKt.onStart(FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.transitionStateFlow, new CommunalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1(sceneKey, null))), new AnonymousClass2(2, null));
    }
}
