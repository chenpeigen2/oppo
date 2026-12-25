package com.android.systemui.communal.domain.interactor;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.data.model.CommunalMediaModel;
import com.android.systemui.communal.data.model.CommunalSmartspaceTimer;
import com.android.systemui.communal.data.repository.CommunalMediaRepository;
import com.android.systemui.communal.data.repository.CommunalSmartspaceRepository;
import com.android.systemui.communal.data.repository.CommunalWidgetRepository;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import com.android.systemui.communal.widgets.EditWidgetsActivityStarter;
import com.android.systemui.communal.widgets.EditWidgetsActivityStarterImpl;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CommunalInteractor {
    public static final Companion Companion = new Companion();
    public static final long DISCLAIMER_RESET_MILLIS;
    public static final String TAG = "CommunalInteractor";
    private final MutableStateFlow _editActivityShowing;
    private final MutableStateFlow _editModeOpen;
    public int _firstVisibleItemIndex;
    public int _firstVisibleItemOffset;
    private final MutableStateFlow _isDisclaimerDismissed;
    private final MutableStateFlow _selectedKey;
    private final MutableSharedFlow _userActivity;
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope bgScope;
    private final CommunalPrefsInteractor communalPrefsInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final Flow communalWidgets;
    private final Lazy ctaTileContent$delegate;
    private final Flow desiredScene;
    private final Flow dreamFromOccluded;
    private final StateFlow editActivityShowing;
    private final StateFlow editModeOpen;
    private final EditWidgetsActivityStarter editWidgetsActivityStarter;
    private final Flow isCommunalAvailable;
    private final StateFlow isCommunalBlurring;
    private final StateFlow isCommunalEnabled;
    private final Flow isCommunalShowing;
    private final Flow isCommunalVisible;
    private final Flow isDisclaimerDismissed;
    private final StateFlow isIdleOnCommunal;
    private final Logger logger;
    private final ManagedProfileController managedProfileController;
    private final CommunalMediaRepository mediaRepository;
    private final StateFlow selectedKey;
    private final Lazy showCommunalFromOccluded$delegate;
    private final CommunalSmartspaceRepository smartspaceRepository;
    private final StateFlow transitionState;
    private final List<CommunalContentModel.Tutorial> tutorialContent;
    private final Flow updateOnWorkProfileBroadcastReceived;
    private final Flow userActivity;
    private final UserManager userManager;
    private final UserTracker userTracker;
    private final StateFlow widgetContent;
    private final CommunalWidgetRepository widgetRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getDISCLAIMER_RESET_MILLIS-UwyO8pc, reason: not valid java name */
        public final long m5583getDISCLAIMER_RESET_MILLISUwyO8pc() {
            return CommunalInteractor.DISCLAIMER_RESET_MILLIS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$isCommunalAvailable$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CommunalInteractor.this.new AnonymousClass1(continuation);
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
            Logger logger = CommunalInteractor.this.logger;
            CommunalInteractor$$ExternalSyntheticLambda2 communalInteractor$$ExternalSyntheticLambda2 = new CommunalInteractor$$ExternalSyntheticLambda2(2);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalInteractor$$ExternalSyntheticLambda2, null);
            logMessageObtain.setBool1(z);
            logger.getBuffer().commit(logMessageObtain);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$isCommunalBlurring$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C12691 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12691 c12691 = new C12691(3, (Continuation) obj3);
            c12691.Z$0 = zBooleanValue;
            c12691.L$0 = (CommunalBackgroundType) obj2;
            return c12691.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CommunalBackgroundType communalBackgroundType = (CommunalBackgroundType) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && communalBackgroundType == CommunalBackgroundType.BLUR);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$isCommunalShowing$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C12701 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12701 c12701 = new C12701(2, continuation);
            c12701.L$0 = obj;
            return c12701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12701) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$isCommunalShowing$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = CommunalInteractor.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            Logger logger = CommunalInteractor.this.logger;
            CommunalInteractor$$ExternalSyntheticLambda2 communalInteractor$$ExternalSyntheticLambda2 = new CommunalInteractor$$ExternalSyntheticLambda2(3);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalInteractor$$ExternalSyntheticLambda2, null);
            logMessageObtain.setBool1(z);
            logger.getBuffer().commit(logMessageObtain);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$ongoingContent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12711 extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $isMediaHostVisible;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ CommunalInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12711(boolean z, CommunalInteractor communalInteractor, Continuation continuation) {
            super(3, continuation);
            this.$isMediaHostVisible = z;
            this.this$0 = communalInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C12711 c12711 = new C12711(this.$isMediaHostVisible, this.this$0, (Continuation) obj3);
            c12711.L$0 = (List) obj;
            c12711.L$1 = (CommunalMediaModel) obj2;
            return c12711.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            CommunalMediaModel communalMediaModel = (CommunalMediaModel) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            List<CommunalSmartspaceTimer> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (CommunalSmartspaceTimer communalSmartspaceTimer : list2) {
                arrayList2.add(new CommunalContentModel.Smartspace(communalSmartspaceTimer.getSmartspaceTargetId(), communalSmartspaceTimer.getRemoteViews(), communalSmartspaceTimer.getCreatedTimestampMillis(), CommunalContentSize.Responsive.m5599boximpl(1)));
            }
            arrayList.addAll(arrayList2);
            if (this.$isMediaHostVisible && communalMediaModel.getHasAnyMedia()) {
                arrayList.add(new CommunalContentModel.Umo(communalMediaModel.getCreatedTimestampMillis(), CommunalContentSize.Responsive.m5599boximpl(1), CommunalContentSize.Responsive.m5599boximpl(1)));
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new CommunalInteractor$ongoingContent$1$invokeSuspend$$inlined$sortByDescending$1());
            }
            return arrayList;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$setDisclaimerDismissed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12721 extends SuspendLambda implements Function2 {
        int label;

        public C12721(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalInteractor.this.new C12721(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12721) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunalInteractor.this._isDisclaimerDismissed.setValue(Boxing.boxBoolean(true));
                long jM5583getDISCLAIMER_RESET_MILLISUwyO8pc = CommunalInteractor.Companion.m5583getDISCLAIMER_RESET_MILLISUwyO8pc();
                this.label = 1;
                if (DelayKt.m11125delayVtjQ1oo(jM5583getDISCLAIMER_RESET_MILLISUwyO8pc, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CommunalInteractor.this._isDisclaimerDismissed.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    public static StateFlow $r8$lambda$S4GTM9eMMJ3PxUnXBF1ZZUxGzzQ(KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor) {
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        int i = 1;
        CommunalInteractor$isCommunalShowing$lambda$7$$inlined$map$1 communalInteractor$isCommunalShowing$lambda$7$$inlined$map$1 = new CommunalInteractor$isCommunalShowing$lambda$7$$inlined$map$1(i);
        communalInteractor$isCommunalShowing$lambda$7$$inlined$map$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        Flow flowFlowCombine = FlowKt.flowCombine(communalInteractor$isCommunalShowing$lambda$7$$inlined$map$1, communalInteractor.isCommunalAvailable, CommunalInteractor$showCommunalFromOccluded$2$4.INSTANCE);
        CommunalInteractor$special$$inlined$map$2 communalInteractor$special$$inlined$map$2 = new CommunalInteractor$special$$inlined$map$2(i);
        communalInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowFlowCombine;
        communalInteractor$special$$inlined$map$2.this$0 = communalSettingsInteractor;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(communalInteractor$special$$inlined$map$2, communalInteractor.bgDispatcher), communalInteractor.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }

    public static Flow $r8$lambda$iRjpqWQbkOGQPkiOSmCHCVa0YKw(CommunalSettingsInteractor communalSettingsInteractor, CommunalInteractor communalInteractor) {
        if (communalSettingsInteractor.isV2FlagEnabled()) {
            return FlowKt.flowOf(CollectionsKt__CollectionsKt.emptyList());
        }
        Flow flowIsCtaDismissed = communalInteractor.communalPrefsInteractor.isCtaDismissed();
        CommunalInteractor$special$$inlined$map$1 communalInteractor$special$$inlined$map$1 = new CommunalInteractor$special$$inlined$map$1(1);
        communalInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsCtaDismissed;
        VarHandle.storeStoreFence();
        return communalInteractor$special$$inlined$map$1;
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DISCLAIMER_RESET_MILLIS = DurationKt.toDuration(30, DurationUnit.MINUTES);
    }

    public CommunalInteractor(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, CommunalWidgetRepository communalWidgetRepository, CommunalPrefsInteractor communalPrefsInteractor, CommunalMediaRepository communalMediaRepository, CommunalSmartspaceRepository communalSmartspaceRepository, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalSettingsInteractor communalSettingsInteractor, EditWidgetsActivityStarter editWidgetsActivityStarter, UserTracker userTracker, ActivityStarter activityStarter, UserManager userManager, CommunalSceneInteractor communalSceneInteractor, SceneInteractor sceneInteractor, LogBuffer logBuffer, TableLogBuffer tableLogBuffer, ManagedProfileController managedProfileController) {
        this.applicationScope = coroutineScope;
        this.bgScope = coroutineScope2;
        this.bgDispatcher = coroutineDispatcher;
        this.widgetRepository = communalWidgetRepository;
        this.communalPrefsInteractor = communalPrefsInteractor;
        this.mediaRepository = communalMediaRepository;
        this.smartspaceRepository = communalSmartspaceRepository;
        this.editWidgetsActivityStarter = editWidgetsActivityStarter;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.userManager = userManager;
        this.communalSceneInteractor = communalSceneInteractor;
        this.managedProfileController = managedProfileController;
        this.logger = new Logger(logBuffer, TAG);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._editModeOpen = MutableStateFlow;
        this.editModeOpen = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._editActivityShowing = MutableStateFlow2;
        this.editActivityShowing = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._selectedKey = MutableStateFlow3;
        this.selectedKey = FlowKt.asStateFlow(MutableStateFlow3);
        this.isCommunalEnabled = communalSettingsInteractor.isCommunalEnabled();
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.onEach(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(communalSettingsInteractor.isCommunalEnabled(), keyguardInteractor.isKeyguardShowing())), new AnonymousClass1(null)), tableLogBuffer, "", "isCommunalAvailable", false);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(flowLogDiffsForTable, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 1);
        this.isCommunalAvailable = sharedFlowShareIn;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isDisclaimerDismissed = MutableStateFlow4;
        this.isDisclaimerDismissed = FlowKt.asStateFlow(MutableStateFlow4);
        CommunalInteractor$$ExternalSyntheticLambda0 communalInteractor$$ExternalSyntheticLambda0 = new CommunalInteractor$$ExternalSyntheticLambda0();
        communalInteractor$$ExternalSyntheticLambda0.f$0 = keyguardTransitionInteractor;
        communalInteractor$$ExternalSyntheticLambda0.f$1 = this;
        communalInteractor$$ExternalSyntheticLambda0.f$2 = communalSettingsInteractor;
        VarHandle.storeStoreFence();
        this.showCommunalFromOccluded$delegate = LazyKt__LazyJVMKt.lazy(communalInteractor$$ExternalSyntheticLambda0);
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.OCCLUDED, 1));
        CommunalInteractor$special$$inlined$map$1 communalInteractor$special$$inlined$map$1 = new CommunalInteractor$special$$inlined$map$1(0);
        communalInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.dreamFromOccluded = FlowKt.stateIn(communalInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.desiredScene = communalSceneInteractor.getCurrentScene();
        this.transitionState = communalSceneInteractor.getTransitionStateFlow();
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1);
        this._userActivity = mutableSharedFlowMutableSharedFlow$default;
        this.userActivity = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.isCommunalShowing = FlowKt.shareIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.flow(new C12701(2, null)), new CommunalInteractor$special$$inlined$flatMapLatest$1(null, sceneInteractor, this))), new AnonymousClass3(null)), tableLogBuffer, "", "isCommunalShowing", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 1);
        this.isCommunalBlurring = FlowKt.stateIn(FlowKt.flowCombine(communalSceneInteractor.isCommunalVisible(), communalSettingsInteractor.getCommunalBackground(), new C12691(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isIdleOnCommunal = communalSceneInteractor.isIdleOnCommunal();
        this.isCommunalVisible = communalSceneInteractor.isCommunalVisible();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        Flow flowOnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, (UserHandle) null, 0, (String) null, 14), new CommunalInteractor$special$$inlined$emitOnStart$1(2, null));
        this.updateOnWorkProfileBroadcastReceived = flowOnStart;
        this.communalWidgets = FlowKt.transformLatest(sharedFlowShareIn, new CommunalInteractor$special$$inlined$flatMapLatest$2(this, null));
        Flow communalWidgets = communalWidgetRepository.getCommunalWidgets();
        CommunalInteractor$special$$inlined$map$2 communalInteractor$special$$inlined$map$2 = new CommunalInteractor$special$$inlined$map$2(0);
        communalInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = communalWidgets;
        communalInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.widgetContent = FlowKt.stateIn(FlowKt.combine(FlowKt.flowCombine(communalInteractor$special$$inlined$map$2, communalSettingsInteractor.getWorkProfileUserDisallowedByDevicePolicy(), new CommunalInteractor$widgetContent$2(this, null)), flowOnStart, new CommunalInteractor$widgetContent$3(this, null)), coroutineScope2, companion.getLazily(), CollectionsKt__CollectionsKt.emptyList());
        CommunalInteractor$$ExternalSyntheticLambda1 communalInteractor$$ExternalSyntheticLambda1 = new CommunalInteractor$$ExternalSyntheticLambda1();
        communalInteractor$$ExternalSyntheticLambda1.f$0 = communalSettingsInteractor;
        communalInteractor$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        this.ctaTileContent$delegate = LazyKt__LazyJVMKt.lazy(communalInteractor$$ExternalSyntheticLambda1);
        CommunalContentModel.Tutorial tutorial = new CommunalContentModel.Tutorial(0, CommunalContentSize.FixedSize.FULL);
        CommunalContentSize.FixedSize fixedSize = CommunalContentSize.FixedSize.THIRD;
        CommunalContentModel.Tutorial tutorial2 = new CommunalContentModel.Tutorial(1, fixedSize);
        CommunalContentModel.Tutorial tutorial3 = new CommunalContentModel.Tutorial(2, fixedSize);
        CommunalContentModel.Tutorial tutorial4 = new CommunalContentModel.Tutorial(3, fixedSize);
        CommunalContentSize.FixedSize fixedSize2 = CommunalContentSize.FixedSize.HALF;
        this.tutorialContent = CollectionsKt__CollectionsKt.listOf((Object[]) new CommunalContentModel.Tutorial[]{tutorial, tutorial2, tutorial3, tutorial4, new CommunalContentModel.Tutorial(4, fixedSize2), new CommunalContentModel.Tutorial(5, fixedSize2), new CommunalContentModel.Tutorial(6, fixedSize2), new CommunalContentModel.Tutorial(7, fixedSize2)});
    }

    public static final List access$filterWidgetsByExistingUsers(CommunalInteractor communalInteractor, List list) {
        boolean zContains;
        List<UserInfo> userProfiles = communalInteractor.userTracker.getUserProfiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
        Iterator<T> it = userProfiles.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            CommunalWidgetContentModel communalWidgetContentModel = (CommunalWidgetContentModel) obj;
            if (communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) {
                Set set2 = set;
                UserHandle profile = ((CommunalWidgetContentModel.Available) communalWidgetContentModel).getProviderInfo().getProfile();
                zContains = CollectionsKt___CollectionsKt.contains(set2, profile != null ? Integer.valueOf(profile.getIdentifier()) : null);
            } else {
                if (!(communalWidgetContentModel instanceof CommunalWidgetContentModel.Pending)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                zContains = true;
            }
            if (zContains) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final boolean access$isQuietModeEnabled(CommunalInteractor communalInteractor, UserHandle userHandle) {
        return communalInteractor.userManager.isManagedProfile(userHandle.getIdentifier()) && communalInteractor.userManager.isQuietModeEnabled(userHandle);
    }

    @Deprecated
    public static /* synthetic */ void getDesiredScene$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getShowCommunalFromOccluded$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTransitionState$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setScrollPosition$lambda$18(LogMessage logMessage) {
        String str1 = logMessage.getStr1();
        int int1 = logMessage.getInt1();
        int int2 = logMessage.getInt2();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "On persist scroll position (", str1, ") - index=", " offset=");
        sbM4621m.append(int2);
        return sbM4621m.toString();
    }

    public final void abortRestoreWidgets() {
        this.widgetRepository.abortRestoreWidgets();
    }

    public final void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        this.widgetRepository.addWidget(componentName, userHandle, num, widgetConfigurator);
    }

    @Deprecated
    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey) {
        CommunalSceneInteractor.changeScene$default(this.communalSceneInteractor, sceneKey, str, transitionKey, null, 8);
    }

    public final void clearScrollPosition(String str) {
        Logger logger = this.logger;
        CommunalInteractor$$ExternalSyntheticLambda2 communalInteractor$$ExternalSyntheticLambda2 = new CommunalInteractor$$ExternalSyntheticLambda2(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, communalInteractor$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        this._firstVisibleItemIndex = 0;
        this._firstVisibleItemOffset = 0;
    }

    public final void deleteWidget(int i) {
        this.widgetRepository.deleteWidget(i);
    }

    public final Object dismissCtaTile(Continuation continuation) {
        CommunalPrefsInteractor communalPrefsInteractor = this.communalPrefsInteractor;
        Object ctaDismissed = communalPrefsInteractor.setCtaDismissed(communalPrefsInteractor.userTracker.getUserInfo(), continuation);
        return ctaDismissed == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? ctaDismissed : Unit.INSTANCE;
    }

    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public final Flow getCommunalWidgets() {
        return this.communalWidgets;
    }

    public final Flow getCtaTileContent() {
        return (Flow) this.ctaTileContent$delegate.getValue();
    }

    public final Flow getDesiredScene() {
        return this.desiredScene;
    }

    public final Flow getDreamFromOccluded() {
        return this.dreamFromOccluded;
    }

    public final StateFlow getEditActivityShowing() {
        return this.editActivityShowing;
    }

    public final StateFlow getEditModeOpen() {
        return this.editModeOpen;
    }

    public final int getFirstVisibleItemIndex() {
        return this._firstVisibleItemIndex;
    }

    public final int getFirstVisibleItemOffset() {
        return this._firstVisibleItemOffset;
    }

    public final StateFlow getSelectedKey() {
        return this.selectedKey;
    }

    public final Flow getShowCommunalFromOccluded() {
        return (Flow) this.showCommunalFromOccluded$delegate.getValue();
    }

    public final StateFlow getTransitionState() {
        return this.transitionState;
    }

    public final List<CommunalContentModel.Tutorial> getTutorialContent() {
        return this.tutorialContent;
    }

    public final Flow getUserActivity() {
        return this.userActivity;
    }

    public final StateFlow getWidgetContent() {
        return this.widgetContent;
    }

    public final Flow isCommunalAvailable() {
        return this.isCommunalAvailable;
    }

    public final StateFlow isCommunalBlurring() {
        return this.isCommunalBlurring;
    }

    public final StateFlow isCommunalEnabled() {
        return this.isCommunalEnabled;
    }

    public final Flow isCommunalShowing() {
        return this.isCommunalShowing;
    }

    public final Flow isCommunalVisible() {
        return this.isCommunalVisible;
    }

    public final Flow isDisclaimerDismissed() {
        return this.isDisclaimerDismissed;
    }

    public final StateFlow isIdleOnCommunal() {
        return this.isIdleOnCommunal;
    }

    public final void navigateToCommunalWidgetSettings() {
        this.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.COMMUNAL_SETTINGS").addFlags(335544320), 0);
    }

    public final Flow ongoingContent(boolean z) {
        return FlowKt.flowOn(FlowKt.combine(this.smartspaceRepository.getTimers(), this.mediaRepository.getMediaModel(), new C12711(z, this, null)), this.bgDispatcher);
    }

    public final void resizeWidget(int i, int i2, Map<Integer, Integer> map) {
        this.widgetRepository.resizeWidget(i, i2, map);
    }

    public final void restoreWidgets(Map<Integer, Integer> map) {
        this.widgetRepository.restoreWidgets(map);
    }

    public final void setDisclaimerDismissed() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, "CommunalInteractor#setDisclaimerDismissed", null, null, new C12721(null), 6);
    }

    public final void setEditActivityShowing(boolean z) {
        this._editActivityShowing.setValue(Boolean.valueOf(z));
    }

    public final void setEditModeOpen(boolean z) {
        this._editModeOpen.setValue(Boolean.valueOf(z));
    }

    public final void setScrollPosition(int i, int i2, String str) {
        Logger logger = this.logger;
        CommunalInteractor$$ExternalSyntheticLambda2 communalInteractor$$ExternalSyntheticLambda2 = new CommunalInteractor$$ExternalSyntheticLambda2(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, communalInteractor$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        this._firstVisibleItemIndex = i;
        this._firstVisibleItemOffset = i2;
    }

    public final void setSelectedKey(String str) {
        this._selectedKey.setValue(str);
    }

    @Deprecated
    public final void setTransitionState(Flow flow) {
        this.communalSceneInteractor.setTransitionState(flow);
    }

    public final void showWidgetEditor(boolean z) {
        ((EditWidgetsActivityStarterImpl) this.editWidgetsActivityStarter).startActivity(z);
    }

    public final void signalUserInteraction() {
        this._userActivity.tryEmit(Unit.INSTANCE);
    }

    @Deprecated
    public final Flow transitionProgressToScene(SceneKey sceneKey) {
        return this.communalSceneInteractor.transitionProgressToScene(sceneKey);
    }

    public final void unpauseWorkProfile() {
        this.managedProfileController.setWorkModeEnabled(true);
    }

    public final void updateWidgetOrder(Map<Integer, Integer> map) {
        this.widgetRepository.updateWidgetOrder(map);
    }
}
