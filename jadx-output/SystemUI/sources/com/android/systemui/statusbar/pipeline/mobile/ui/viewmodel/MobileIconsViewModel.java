package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MobileIconsViewModel {
    private static final String COL_ICONS_VISIBLE = "iconsAreAllVisible";
    private static final String COL_IS_STACKABLE = "isStackable";
    public static final Companion Companion = new Companion();
    private static final String LOGGING_PREFIX = "VM";
    private final StateFlow activeMobileDataSubscriptionId;
    private final AirplaneModeInteractor airplaneModeInteractor;
    private final ConnectivityConstants constants;
    private final Flow iconsAreAllVisible;
    private final MobileIconsInteractor interactor;
    private final StateFlow isStackable;
    private final MobileViewLogger logger;
    private final StateFlow mobileSubViewModels;
    private final ConcurrentHashMap<Integer, Pair<MobileIconViewModel, CoroutineScope>> reuseCache = new ConcurrentHashMap<>();
    private final CoroutineScope scope;
    private final StateFlow subscriptionIdsFlow;
    private final TableLogBuffer tableLogger;
    private final VerboseMobileViewLogger verboseLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05251 implements FlowCollector {
            public /* synthetic */ MobileIconsViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                MobileIconsViewModel.access$invalidateCaches(this.this$0, (List) obj);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileIconsViewModel.this.new AnonymousClass1(continuation);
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
                StateFlow subscriptionIdsFlow = MobileIconsViewModel.this.getSubscriptionIdsFlow();
                MobileIconsViewModel mobileIconsViewModel = MobileIconsViewModel.this;
                C05251 c05251 = new C05251();
                c05251.this$0 = mobileIconsViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (subscriptionIdsFlow.collect(c05251, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel$isStackable$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16581 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C16581 c16581 = new C16581(3, (Continuation) obj3);
            c16581.Z$0 = zBooleanValue;
            c16581.Z$1 = zBooleanValue2;
            return c16581.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public MobileIconsViewModel(MobileViewLogger mobileViewLogger, VerboseMobileViewLogger verboseMobileViewLogger, MobileIconsInteractor mobileIconsInteractor, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants, TableLogBuffer tableLogBuffer, CoroutineScope coroutineScope) {
        this.logger = mobileViewLogger;
        this.verboseLogger = verboseMobileViewLogger;
        this.interactor = mobileIconsInteractor;
        this.airplaneModeInteractor = airplaneModeInteractor;
        this.constants = connectivityConstants;
        this.tableLogger = tableLogBuffer;
        this.scope = coroutineScope;
        StateFlow activeMobileDataSubscriptionId = mobileIconsInteractor.getActiveMobileDataSubscriptionId();
        this.activeMobileDataSubscriptionId = activeMobileDataSubscriptionId;
        Flow filteredSubscriptions = mobileIconsInteractor.getFilteredSubscriptions();
        MobileIconsViewModel$$ExternalSyntheticLambda0 mobileIconsViewModel$$ExternalSyntheticLambda0 = new MobileIconsViewModel$$ExternalSyntheticLambda0();
        Flow flowConflate = FlowKt.conflate(filteredSubscriptions);
        MobileIconsViewModel$special$$inlined$map$1 mobileIconsViewModel$special$$inlined$map$1 = new MobileIconsViewModel$special$$inlined$map$1(1);
        mobileIconsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflate;
        mobileIconsViewModel$special$$inlined$map$1.this$0 = mobileIconsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(mobileIconsViewModel$special$$inlined$map$1);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.subscriptionIdsFlow = stateFlowStateIn;
        MobileIconsViewModel$special$$inlined$map$1 mobileIconsViewModel$special$$inlined$map$12 = new MobileIconsViewModel$special$$inlined$map$1(0);
        mobileIconsViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        mobileIconsViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(mobileIconsViewModel$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.mobileSubViewModels = stateFlowStateIn2;
        getViewModelEx().bind(stateFlowStateIn2, activeMobileDataSubscriptionId, mobileIconsInteractor.getIcons());
        this.iconsAreAllVisible = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(stateFlowStateIn2, new MobileIconsViewModel$special$$inlined$flatMapLatest$1(3, null))), tableLogBuffer, LOGGING_PREFIX, COL_ICONS_VISIBLE, false);
        Flow flowIsStackedIconsEnable = getViewModelEx().isStackedIconsEnable();
        Flow flowIsStackableMode = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileIconsInteractorEx().isStackableMode();
        this.isStackable = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(flowIsStackedIconsEnable, flowIsStackableMode == null ? FlowKt.flowOf(Boolean.TRUE) : flowIsStackableMode, new C16581(3, null))), tableLogBuffer, LOGGING_PREFIX, COL_IS_STACKABLE, false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public static final void access$invalidateCaches(MobileIconsViewModel mobileIconsViewModel, List list) {
        CoroutineScope second;
        Set<Integer> setKeySet = mobileIconsViewModel.reuseCache.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!list.contains((Integer) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Pair<MobileIconViewModel, CoroutineScope> pairRemove = mobileIconsViewModel.reuseCache.remove((Integer) obj2);
            if (pairRemove != null && (second = pairRemove.getSecond()) != null) {
                CoroutineScopeKt.cancel(second, null);
            }
        }
    }

    public static /* synthetic */ void getReuseCache$annotations() {
    }

    private final OplusMobileIconsViewModelEx getViewModelEx() {
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileIconsViewModelEx();
    }

    public final MobileIconViewModelCommon commonViewModelForSub(int i) {
        ConcurrentHashMap<Integer, Pair<MobileIconViewModel, CoroutineScope>> concurrentHashMap = this.reuseCache;
        Integer numValueOf = Integer.valueOf(i);
        Pair<MobileIconViewModel, CoroutineScope> pair = concurrentHashMap.get(numValueOf);
        if (pair == null) {
            CoroutineScope coroutineScope = this.scope;
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineScope.getCoroutineContext().plus(JobKt.Job((Job) coroutineScope.getCoroutineContext().get(Job.Key))).plus(TracingKt.newTracingContext("MobileIconViewModel")));
            Pair<MobileIconViewModel, CoroutineScope> pair2 = new Pair<>(new MobileIconViewModel(i, this.interactor.getMobileConnectionInteractorForSubId(i), this.airplaneModeInteractor, this.constants, CoroutineScope), CoroutineScope);
            Pair<MobileIconViewModel, CoroutineScope> pairPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, pair2);
            pair = pairPutIfAbsent == null ? pair2 : pairPutIfAbsent;
        }
        return pair.getFirst();
    }

    public final StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    public final MobileViewLogger getLogger() {
        return this.logger;
    }

    public final StateFlow getMobileSubViewModels() {
        return this.mobileSubViewModels;
    }

    public final ConcurrentHashMap<Integer, Pair<MobileIconViewModel, CoroutineScope>> getReuseCache() {
        return this.reuseCache;
    }

    public final StateFlow getSidecarSubscriptionIds() {
        return getViewModelEx().getSidecarSubscriptionIds();
    }

    public final StateFlow getStackedMobileSubViewModels() {
        return getViewModelEx().getStackedMobileSubViewModels();
    }

    public final StateFlow getStackedSubscriptionIds() {
        return getViewModelEx().getStackedSubscriptionIds();
    }

    public final StateFlow getSubscriptionIdsFlow() {
        return this.subscriptionIdsFlow;
    }

    public final StateFlow isStackable() {
        return this.isStackable;
    }

    public final LocationBasedMobileViewModel viewModelForSub(int i, StatusBarLocation statusBarLocation) {
        return LocationBasedMobileViewModel.Companion.viewModelForLocation(commonViewModelForSub(i), this.interactor.getMobileConnectionInteractorForSubId(i), this.verboseLogger, statusBarLocation, this.scope);
    }
}
