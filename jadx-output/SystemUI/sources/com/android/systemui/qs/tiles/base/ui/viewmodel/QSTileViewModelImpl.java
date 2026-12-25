package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.annotation.SuppressLint;
import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.base.ui.analytics.QSTileAnalytics;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelImpl implements QSTileViewModel, Dumpable {
    private static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final QSTileConfig config;
    private final DisabledByPolicyInteractor disabledByPolicyInteractor;
    private final FalsingManager falsingManager;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow forceUpdates;
    private final StateFlow isAvailable;
    private final Function0 mapper;
    private final QSTileAnalytics qsTileAnalytics;
    private final QSTileLogger qsTileLogger;
    private final StateFlow state;
    private final SystemClock systemClock;
    private final SharedFlow tileData;
    private final Function0 tileDataInteractor;
    private final TileDetailsViewModel tileDetailsViewModel;
    private final CoroutineScope tileScope;
    private final Function0 userActionInteractor;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow userInputs;
    private final MutableStateFlow users;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$forceUpdate$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSTileViewModelImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = QSTileViewModelImpl.this.forceUpdates;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$onActionPerformed$1, reason: invalid class name and case insensitive filesystem */
    final class C15151 extends SuspendLambda implements Function2 {
        final /* synthetic */ QSTileUserAction $userAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15151(QSTileUserAction qSTileUserAction, Continuation continuation) {
            super(2, continuation);
            this.$userAction = qSTileUserAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSTileViewModelImpl.this.new C15151(this.$userAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15151) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = QSTileViewModelImpl.this.userInputs;
                QSTileUserAction qSTileUserAction = this.$userAction;
                this.label = 1;
                if (mutableSharedFlow.emit(qSTileUserAction, this) == coroutine_suspended) {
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

    public QSTileViewModelImpl(QSTileConfig qSTileConfig, Function0 function0, Function0 function02, Function0 function03, DisabledByPolicyInteractor disabledByPolicyInteractor, UserRepository userRepository, FalsingManager falsingManager, QSTileAnalytics qSTileAnalytics, QSTileLogger qSTileLogger, SystemClock systemClock, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineScope coroutineScope, TileDetailsViewModel tileDetailsViewModel) {
        this.config = qSTileConfig;
        this.userActionInteractor = function0;
        this.tileDataInteractor = function02;
        this.mapper = function03;
        this.disabledByPolicyInteractor = disabledByPolicyInteractor;
        this.falsingManager = falsingManager;
        this.qsTileAnalytics = qSTileAnalytics;
        this.qsTileLogger = qSTileLogger;
        this.systemClock = systemClock;
        this.backgroundDispatcher = coroutineDispatcher;
        this.tileScope = coroutineScope;
        this.tileDetailsViewModel = tileDetailsViewModel;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(userRepository.getSelectedUserInfo().getUserHandle());
        this.users = MutableStateFlow;
        this.userInputs = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.forceUpdates = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(MutableStateFlow, new QSTileViewModelImpl$createTileDataFlow$1(this, null))), coroutineDispatcher);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.tileData = stateFlowStateIn;
        this.state = FlowKt.stateIn(FlowKt.flowOn(FlowKt.combine(stateFlowStateIn, userRepository.isCurrentUserHeadlessSystemUser(), new QSTileViewModelImpl$state$1(this, null)), coroutineDispatcher2), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.isAvailable = FlowKt.stateIn(FlowKt.flowOn(FlowKt.transformLatest(MutableStateFlow, new QSTileViewModelImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Flow access$userInputFlow(QSTileViewModelImpl qSTileViewModelImpl, UserHandle userHandle) {
        MutableSharedFlow mutableSharedFlow = qSTileViewModelImpl.userInputs;
        QSTileViewModelImpl$filterFalseActions$$inlined$filter$1 qSTileViewModelImpl$filterFalseActions$$inlined$filter$1 = new QSTileViewModelImpl$filterFalseActions$$inlined$filter$1();
        qSTileViewModelImpl$filterFalseActions$$inlined$filter$1.$this_unsafeTransform$inlined = mutableSharedFlow;
        qSTileViewModelImpl$filterFalseActions$$inlined$filter$1.this$0 = qSTileViewModelImpl;
        VarHandle.storeStoreFence();
        QSTilePolicy policy = qSTileViewModelImpl.getConfig().getPolicy();
        if (!(policy instanceof QSTilePolicy.NoRestrictions)) {
            if (!(policy instanceof QSTilePolicy.Restricted)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            QSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1 qSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1 = new QSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1();
            qSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1.$this_unsafeTransform$inlined = qSTileViewModelImpl$filterFalseActions$$inlined$filter$1;
            qSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1.$policy$inlined = (QSTilePolicy.Restricted) policy;
            qSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1.this$0 = qSTileViewModelImpl;
            qSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1.$user$inlined = userHandle;
            VarHandle.storeStoreFence();
            qSTileViewModelImpl$filterFalseActions$$inlined$filter$1 = qSTileViewModelImpl$filterByPolicy$lambda$5$$inlined$filter$1;
        }
        Flow flowThrottle = com.android.systemui.util.kotlin.FlowKt.throttle(qSTileViewModelImpl$filterFalseActions$$inlined$filter$1, 200L, qSTileViewModelImpl.systemClock);
        QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1 qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1 = new QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1();
        qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowThrottle;
        qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.this$0 = qSTileViewModelImpl;
        qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.$user$inlined = userHandle;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.onEach(qSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1, new QSTileViewModelImpl$userInputFlow$2(qSTileViewModelImpl, null)), qSTileViewModelImpl.backgroundDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TileSpec getSpec() {
        return getConfig().getTileSpec();
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: destroy */
    public final void mo6522destroy() {
        CoroutineScopeKt.cancel(this.tileScope, null);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(getConfig().getTileSpec().getSpec() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        printWriter.print("    ");
        printWriter.println(String.valueOf(CollectionsKt___CollectionsKt.lastOrNull(getState().getReplayCache())));
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: forceUpdate */
    public final void mo6523forceUpdate() {
        CoroutineTracingKt.launchTraced$default(this.tileScope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public QSTileConfig getConfig() {
        return this.config;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public int getCurrentTileUser() {
        return ((UserHandle) this.users.getValue()).getIdentifier();
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public StateFlow getState() {
        return this.state;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public TileDetailsViewModel getTileDetailsViewModel() {
        return this.tileDetailsViewModel;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public StateFlow isAvailable() {
        return this.isAvailable;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: onActionPerformed */
    public void mo6524onActionPerformed(QSTileUserAction qSTileUserAction) {
        this.qsTileLogger.logUserAction(qSTileUserAction, getSpec(), !this.tileData.getReplayCache().isEmpty(), !getState().getReplayCache().isEmpty());
        CoroutineTracingKt.launchTraced$default(this.tileScope, null, this.backgroundDispatcher, null, new C15151(qSTileUserAction, null), 5);
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: onUserChanged */
    public void mo6525onUserChanged(UserHandle userHandle) {
        ((StateFlowImpl) this.users).setValue(userHandle);
    }
}
