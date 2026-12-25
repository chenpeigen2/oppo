package com.android.systemui.communal.ui.viewmodel;

import android.content.ComponentName;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.domain.interactor.CommunalTutorialInteractor;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.log.CommunalMetricsLogger;
import com.android.systemui.communal.shared.log.CommunalSceneLogger;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.viewmodel.PopupType;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.DaggerKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalViewModel extends BaseCommunalViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final MutableStateFlow _currentPopup;
    private final MutableStateFlow _isEnableWidgetDialogShowing;
    private final MutableStateFlow _isEnableWorkProfileDialogShowing;
    private final CoroutineScope bgScope;
    public final float blurRadiusPx;
    private final Flow communalBackground;
    private final Flow communalContent;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneLogger communalSceneLogger;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Flow currentPopup;
    private Job delayedHideCurrentPopupJob;
    private final FalsingInteractor falsingInteractor;
    private List<? extends CommunalContentModel> frozenCommunalContent;
    private final Flow isCommunalContentFlowFrozen;
    private final Flow isCommunalContentVisible;
    private final Flow isEmptyState;
    private final Flow isEnableWidgetDialogShowing;
    private final Flow isEnableWorkProfileDialogShowing;
    private final Flow isFocusable;
    private final Flow isMediaHostVisible;
    private final StateFlow isUiBlurred;
    private final Flow isUiBlurredByBouncer;
    private final Flow isUiBlurredByShade;
    private final KeyguardIndicationController keyguardIndicationController;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Flow latestCommunalContent;
    private final Logger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final Lazy mediaCarouselInteractor$delegate;
    private final CommunalMetricsLogger metricsLogger;
    private final Flow ongoingContent;
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    private final Flow shouldShowEditModeLayout;
    private final Flow showBackgroundForEditModeTransition;
    private final Flow swipeFromHubInLandscape;
    public final boolean swipeToHub;
    private final kotlin.Lazy swipeToHubEnabled$delegate;
    private final StateFlow touchesAllowed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$isCommunalContentFlowFrozen$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CommunalViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Logger.d$default(CommunalViewModel.this.logger, KeyguardLogger$$ExternalSyntheticOutline0.m("isCommunalContentFlowFrozen: ", z), null, 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$isEmptyState$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = CommunalViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Logger.d$default(CommunalViewModel.this.logger, KeyguardLogger$$ExternalSyntheticOutline0.m("isEmptyState: ", z), null, 2, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$isFocusable$1, reason: invalid class name and case insensitive filesystem */
    final class C12851 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C12851 c12851 = new C12851(4, (Continuation) obj4);
            c12851.Z$0 = zBooleanValue;
            c12851.Z$1 = zBooleanValue2;
            c12851.Z$2 = zBooleanValue3;
            return c12851.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2 && !z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$onDismissCtaTile$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12861 extends SuspendLambda implements Function2 {
        int label;

        public C12861(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalViewModel.this.new C12861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12861) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunalInteractor communalInteractor = CommunalViewModel.this.communalInteractor;
                this.label = 1;
                if (communalInteractor.dismissCtaTile(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CommunalViewModel.this.setCurrentPopupType(PopupType.CtaTile.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$setCurrentPopupType$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12871 extends SuspendLambda implements Function2 {
        int label;

        public C12871(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalViewModel.this.new C12871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(12000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CommunalViewModel.this.setCurrentPopupType(null);
            return Unit.INSTANCE;
        }
    }

    public static Flow $r8$lambda$wk06zJwN0KsRuVpstuT18EWUNfs(CommunalViewModel communalViewModel) {
        StateFlow manualOpenEnabled = communalViewModel.communalSettingsInteractor.isV2FlagEnabled() ? communalViewModel.communalSettingsInteractor.getManualOpenEnabled() : StateFlowKt.MutableStateFlow(Boolean.valueOf(communalViewModel.swipeToHub));
        if (!communalViewModel.communalSettingsInteractor.isV2FlagEnabled()) {
            return manualOpenEnabled;
        }
        StateFlow startedKeyguardTransitionStep = communalViewModel.keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$1 = new CommunalViewModel$special$$inlined$map$1(4);
        communalViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        return BooleanFlowOperators.allOf(manualOpenEnabled, communalViewModel$special$$inlined$map$1, BooleanFlowOperators.not(communalViewModel.shadeInteractor.isAnyFullyExpanded()));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommunalViewModel.class, "mediaCarouselInteractor", "getMediaCarouselInteractor()Lcom/android/systemui/media/controls/domain/pipeline/interactor/MediaCarouselInteractor;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public CommunalViewModel(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, KeyguardIndicationController keyguardIndicationController, CommunalSceneInteractor communalSceneInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalTutorialInteractor communalTutorialInteractor, ShadeInteractor shadeInteractor, MediaHost mediaHost, LogBuffer logBuffer, CommunalMetricsLogger communalMetricsLogger, MediaCarouselController mediaCarouselController, BlurConfig blurConfig, boolean z, CommunalSceneLogger communalSceneLogger, FalsingInteractor falsingInteractor, MediaViewModel.Factory factory, Lazy lazy) {
        super(communalSceneInteractor, communalInteractor, mediaHost, mediaCarouselController, factory, lazy);
        this.mainDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.bgScope = coroutineScope2;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.keyguardIndicationController = keyguardIndicationController;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.shadeInteractor = shadeInteractor;
        this.metricsLogger = communalMetricsLogger;
        this.swipeToHub = z;
        this.communalSceneLogger = communalSceneLogger;
        this.falsingInteractor = falsingInteractor;
        this.logger = new Logger(logBuffer, "CommunalViewModel");
        this.mediaCarouselInteractor$delegate = lazy;
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new CommunalViewModel$isMediaHostVisible$2(mediaHost, null)), new CommunalViewModel$isMediaHostVisible$3(mediaHost, null))), new CommunalViewModel$isMediaHostVisible$4(this, null)), coroutineDispatcher);
        this.isMediaHostVisible = flowFlowOn;
        this.ongoingContent = FlowKt.transformLatest(flowFlowOn, new CommunalViewModel$special$$inlined$flatMapLatest$1(null, this, mediaHost));
        this.latestCommunalContent = FlowKt.onEach(FlowKt.transformLatest(communalTutorialInteractor.isTutorialAvailable(), new CommunalViewModel$special$$inlined$flatMapLatest$2(this, null)), new CommunalViewModel$latestCommunalContent$2(this, null));
        this.isCommunalContentVisible = FlowKt.flowOf(Boolean.TRUE);
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.GLANCEABLE_HUB;
        this.isCommunalContentFlowFrozen = FlowKt.onEach(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), keyguardInteractor.isKeyguardOccluded(), BooleanFlowOperators.not(keyguardInteractor.isDreamingNotDozing()))), new AnonymousClass1(null));
        this.communalContent = FlowKt.onEach(LatestConflatedKt.flatMapLatestConflated(isCommunalContentFlowFrozen(), new CommunalViewModel$communalContent$1(this, null)), new CommunalViewModel$communalContent$2(this, null));
        StateFlow widgetContent = communalInteractor.getWidgetContent();
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$1 = new CommunalViewModel$special$$inlined$map$1(0);
        communalViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = widgetContent;
        VarHandle.storeStoreFence();
        this.isEmptyState = FlowKt.onEach(FlowKt.distinctUntilChanged(communalViewModel$special$$inlined$map$1), new AnonymousClass2(null));
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._currentPopup = MutableStateFlow;
        this.currentPopup = FlowKt.asStateFlow(MutableStateFlow);
        this.isFocusable = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), communalInteractor.isIdleOnCommunal(), shadeInteractor.isAnyFullyExpanded(), new C12851(4, null)));
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isEnableWidgetDialogShowing = MutableStateFlow2;
        this.isEnableWidgetDialogShowing = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isEnableWorkProfileDialogShowing = MutableStateFlow3;
        this.isEnableWorkProfileDialogShowing = FlowKt.asStateFlow(MutableStateFlow3);
        StateFlow editModeState = communalSceneInteractor.getEditModeState();
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$12 = new CommunalViewModel$special$$inlined$map$1(1);
        communalViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = editModeState;
        VarHandle.storeStoreFence();
        this.shouldShowEditModeLayout = communalViewModel$special$$inlined$map$12;
        StateFlow stateFlow = keyguardInteractor.primaryBouncerShowing;
        this.isUiBlurredByBouncer = stateFlow;
        StateFlow anyExpansion = shadeInteractor.getAnyExpansion();
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$13 = new CommunalViewModel$special$$inlined$map$1(2);
        communalViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(communalViewModel$special$$inlined$map$13);
        this.isUiBlurredByShade = flowDistinctUntilChanged;
        Flow[] flowArr = {stateFlow, flowDistinctUntilChanged};
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$14 = new CommunalViewModel$special$$inlined$map$1(5);
        communalViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isUiBlurred = FlowKt.stateIn(communalViewModel$special$$inlined$map$14, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.blurRadiusPx = blurConfig.getMaxBlurRadiusPx();
        this.touchesAllowed = FlowKt.stateIn(BooleanFlowOperators.not(shadeInteractor.isAnyFullyExpanded()), coroutineScope2, companion.getEagerly(), bool);
        this.communalBackground = communalSettingsInteractor.getCommunalBackground();
        StateFlow editModeState2 = communalSceneInteractor.getEditModeState();
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$15 = new CommunalViewModel$special$$inlined$map$1(3);
        communalViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = editModeState2;
        VarHandle.storeStoreFence();
        this.showBackgroundForEditModeTransition = communalViewModel$special$$inlined$map$15;
        CommunalViewModel$$ExternalSyntheticLambda0 communalViewModel$$ExternalSyntheticLambda0 = new CommunalViewModel$$ExternalSyntheticLambda0();
        communalViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.swipeToHubEnabled$delegate = LazyKt__LazyJVMKt.lazy(communalViewModel$$ExternalSyntheticLambda0);
        this.swipeFromHubInLandscape = communalSceneInteractor.getWillRotateToPortrait();
    }

    private final MediaCarouselInteractor getMediaCarouselInteractor() {
        return (MediaCarouselInteractor) DaggerKt.getValue(this.mediaCarouselInteractor$delegate, this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentPopupType(PopupType popupType) {
        this._currentPopup.setValue(popupType);
        Job job = this.delayedHideCurrentPopupJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        if (popupType != null) {
            this.delayedHideCurrentPopupJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C12871(null), 7);
        } else {
            this.delayedHideCurrentPopupJob = null;
        }
    }

    private final void setIsEnableWidgetDialogShowing(boolean z) {
        this._isEnableWidgetDialogShowing.setValue(Boolean.valueOf(z));
    }

    private final void setIsEnableWorkProfileDialogShowing(boolean z) {
        this._isEnableWorkProfileDialogShowing.setValue(Boolean.valueOf(z));
    }

    public final boolean canChangeScene(SceneKey sceneKey) {
        if (((Boolean) this.shadeInteractor.isAnyFullyExpanded().getValue()).booleanValue()) {
            this.communalSceneLogger.logSceneChangeRejection((ContentKey) getCurrentScene().getValue(), sceneKey, "user interaction", "shade is open");
            return false;
        }
        if (this.communalSettingsInteractor.isV2FlagEnabled()) {
            boolean z = !Intrinsics.areEqual(sceneKey, CommunalScenes.Communal) ? true : !this.falsingInteractor.isFalseTouch(20);
            CommunalSceneLogger communalSceneLogger = this.communalSceneLogger;
            if (z) {
                communalSceneLogger.logSceneChangeRequested((SceneKey) getCurrentScene().getValue(), sceneKey, "user interaction", false);
            } else {
                communalSceneLogger.logSceneChangeRejection((ContentKey) getCurrentScene().getValue(), sceneKey, null, "false touch detected");
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final float getBlurRadiusPx() {
        return this.blurRadiusPx;
    }

    public final Flow getCommunalBackground() {
        return this.communalBackground;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow getCommunalContent() {
        return this.communalContent;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow getCurrentPopup() {
        return this.currentPopup;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        return this.mainDispatcher;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow getShouldShowEditModeLayout() {
        return this.shouldShowEditModeLayout;
    }

    public final Flow getShowBackgroundForEditModeTransition() {
        return this.showBackgroundForEditModeTransition;
    }

    public final Flow getSwipeFromHubInLandscape() {
        return this.swipeFromHubInLandscape;
    }

    public final Flow getSwipeToHubEnabled() {
        return (Flow) this.swipeToHubEnabled$delegate.getValue();
    }

    public final StateFlow getTouchesAllowed() {
        return this.touchesAllowed;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow isCommunalContentFlowFrozen() {
        return this.isCommunalContentFlowFrozen;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow isCommunalContentVisible() {
        return this.isCommunalContentVisible;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow isEmptyState() {
        return this.isEmptyState;
    }

    public final Flow isEnableWidgetDialogShowing() {
        return this.isEnableWidgetDialogShowing;
    }

    public final Flow isEnableWorkProfileDialogShowing() {
        return this.isEnableWorkProfileDialogShowing;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public Flow isFocusable() {
        return this.isFocusable;
    }

    public final StateFlow isUiBlurred() {
        return this.isUiBlurred;
    }

    public final void onClick() {
        this.keyguardIndicationController.showActionToUnlock();
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onDismissCtaTile() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C12861(null), 7);
    }

    public final void onEnableWidgetDialogCancel() {
        setIsEnableWidgetDialogShowing(false);
    }

    public final void onEnableWidgetDialogConfirm() {
        this.communalInteractor.navigateToCommunalWidgetSettings();
        setIsEnableWidgetDialogShowing(false);
    }

    public final void onEnableWorkProfileDialogCancel() {
        setIsEnableWorkProfileDialogShowing(false);
    }

    public final void onEnableWorkProfileDialogConfirm() {
        this.communalInteractor.unpauseWorkProfile();
        setIsEnableWorkProfileDialogShowing(false);
    }

    public final void onHidePopup() {
        setCurrentPopupType(null);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onLongClick() {
        onOpenWidgetEditor(false);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onOpenEnableWidgetDialog() {
        setIsEnableWidgetDialogShowing(true);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onOpenEnableWorkProfileDialog() {
        setIsEnableWorkProfileDialogShowing(true);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onOpenWidgetEditor(boolean z) {
        persistScrollPosition("open widget editor");
        this.communalInteractor.showWidgetEditor(z);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onShowNextMedia() {
        getMediaCarouselController().getMediaCarouselScrollHandler().scrollByStep(1);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onShowPreviousMedia() {
        getMediaCarouselController().getMediaCarouselScrollHandler().scrollByStep(-1);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public void onTapWidget(ComponentName componentName, int i) {
        this.metricsLogger.logTapWidget(componentName.flattenToString(), i);
    }

    public final boolean v2FlagEnabled() {
        return this.communalSettingsInteractor.isV2FlagEnabled();
    }
}
