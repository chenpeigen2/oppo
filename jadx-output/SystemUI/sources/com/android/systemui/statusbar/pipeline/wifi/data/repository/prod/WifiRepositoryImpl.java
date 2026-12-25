package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.telephony.SubscriptionManager;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wifitrackerlib.HotspotNetworkEntry;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiRepositoryImpl implements RealWifiRepository, LifecycleOwner {
    private static final String RSSI_LEVEL = "rssi_level";
    private static final String TAG = "WifiTrackerLibInputLog";
    private final MutableStateFlow _wifiToggleState;
    private final CoroutineDispatcher bgDispatcher;
    private final ConnectivityRepository connectivityRepository;
    private WifiPickerTrackerInfo current;
    private final LogBuffer inputLogger;
    private final StateFlow isWifiDefault;
    private final StateFlow isWifiEnabled;
    private final LifecycleRegistry lifecycle;
    private final Executor mainExecutor;
    private Job pauseWifiTimeoutJob;
    private Job scanForWifiTimeoutJob;
    private final CoroutineScope scope;
    private final StateFlow secondaryNetworks;
    private final Flow selectedUserContext;
    private final TableLogBuffer tableLogger;
    private final UserRepository userRepository;
    private final StateFlow wifiActivity;
    private final WifiManager wifiManager;
    private final StateFlow wifiNetwork;
    private WifiPickerTracker wifiPickerTracker;
    private final WifiPickerTrackerFactory wifiPickerTrackerFactory;
    private final StateFlow wifiPickerTrackerInfo;
    private final StateFlow wifiScanResults;
    private final StateFlow wifiToggleState;
    public static final Companion Companion = new Companion();
    private static final WifiNetworkModel.Inactive WIFI_NETWORK_DEFAULT = new WifiNetworkModel.Inactive(null);
    private static final DataActivityModel ACTIVITY_DEFAULT = new DataActivityModel(false, false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getWIFI_NETWORK_DEFAULT$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getWIFI_TOGGLE_OPTIMISTIC_PAUSE_TIMEOUT_MS$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getWIFI_TOGGLE_OPTIMISTIC_SCANNING_TIMEOUT_MS$annotations() {
        }

        public final DataActivityModel getACTIVITY_DEFAULT() {
            return WifiRepositoryImpl.ACTIVITY_DEFAULT;
        }

        public final WifiNetworkModel.Inactive getWIFI_NETWORK_DEFAULT() {
            return WifiRepositoryImpl.WIFI_NETWORK_DEFAULT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final Context applicationContext;
        private final CoroutineDispatcher bgDispatcher;
        private final ConnectivityRepository connectivityRepository;
        private final LogBuffer inputLogger;
        private final Executor mainExecutor;
        private final CoroutineScope scope;
        private final TableLogBuffer tableLogger;
        private final UserRepository userRepository;
        private final WifiPickerTrackerFactory wifiPickerTrackerFactory;

        public Factory(Context context, UserRepository userRepository, ConnectivityRepository connectivityRepository, CoroutineScope coroutineScope, Executor executor, CoroutineDispatcher coroutineDispatcher, WifiPickerTrackerFactory wifiPickerTrackerFactory, LogBuffer logBuffer, TableLogBuffer tableLogBuffer) {
            this.applicationContext = context;
            this.userRepository = userRepository;
            this.connectivityRepository = connectivityRepository;
            this.scope = coroutineScope;
            this.mainExecutor = executor;
            this.bgDispatcher = coroutineDispatcher;
            this.wifiPickerTrackerFactory = wifiPickerTrackerFactory;
            this.inputLogger = logBuffer;
            this.tableLogger = tableLogBuffer;
        }

        public final WifiRepositoryImpl create(WifiManager wifiManager) {
            return new WifiRepositoryImpl(this.applicationContext, this.userRepository, this.connectivityRepository, this.scope, this.mainExecutor, this.bgDispatcher, this.wifiPickerTrackerFactory, wifiManager, this.inputLogger, this.tableLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WifiPickerTrackerInfo {
        public final boolean isDefault;
        private final WifiNetworkModel primaryNetwork;
        private final List<WifiNetworkModel> secondaryNetworks;
        public final int state;

        /* JADX WARN: Multi-variable type inference failed */
        public WifiPickerTrackerInfo(int i, boolean z, WifiNetworkModel wifiNetworkModel, List<? extends WifiNetworkModel> list) {
            this.state = i;
            this.isDefault = z;
            this.primaryNetwork = wifiNetworkModel;
            this.secondaryNetworks = list;
        }

        public final WifiNetworkModel component3() {
            return this.primaryNetwork;
        }

        public final List<WifiNetworkModel> component4() {
            return this.secondaryNetworks;
        }

        public final WifiPickerTrackerInfo copy(int i, boolean z, WifiNetworkModel wifiNetworkModel, List<? extends WifiNetworkModel> list) {
            return new WifiPickerTrackerInfo(i, z, wifiNetworkModel, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WifiPickerTrackerInfo)) {
                return false;
            }
            WifiPickerTrackerInfo wifiPickerTrackerInfo = (WifiPickerTrackerInfo) obj;
            return this.state == wifiPickerTrackerInfo.state && this.isDefault == wifiPickerTrackerInfo.isDefault && Intrinsics.areEqual(this.primaryNetwork, wifiPickerTrackerInfo.primaryNetwork) && Intrinsics.areEqual(this.secondaryNetworks, wifiPickerTrackerInfo.secondaryNetworks);
        }

        public final WifiNetworkModel getPrimaryNetwork() {
            return this.primaryNetwork;
        }

        public final List<WifiNetworkModel> getSecondaryNetworks() {
            return this.secondaryNetworks;
        }

        public final int getState() {
            return this.state;
        }

        public final int hashCode() {
            return this.secondaryNetworks.hashCode() + ((this.primaryNetwork.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.state) * 31, 31, this.isDefault)) * 31);
        }

        public String toString() {
            WifiNetworkModel wifiNetworkModel = this.primaryNetwork;
            List<WifiNetworkModel> list = this.secondaryNetworks;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("WifiPickerTrackerInfo(state=", this.state, ", isDefault=", ", primaryNetwork=", this.isDefault);
            sbM.append(wifiNetworkModel);
            sbM.append(", secondaryNetworks=");
            sbM.append(list);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$isWifiEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = WifiRepositoryImpl.this.new AnonymousClass2(continuation);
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
            if (!z) {
                WifiRepositoryImpl.this._wifiToggleState.setValue(WifiToggleState.Normal);
                WifiRepositoryImpl.this.cancelOptimisticToggleTimeoutJobs();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$pauseWifi$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$pauseWifi$1$1, reason: invalid class name and collision with other inner class name */
        final class C05531 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WifiRepositoryImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$pauseWifi$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05541 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ WifiRepositoryImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05541(WifiRepositoryImpl wifiRepositoryImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = wifiRepositoryImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C05541 c05541 = new C05541(this.this$0, continuation);
                    c05541.L$0 = obj;
                    return c05541;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05541) create((DefaultConnectionModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    WifiRepositoryImpl wifiRepositoryImpl = this.this$0;
                    Companion companion = WifiRepositoryImpl.Companion;
                    wifiRepositoryImpl.getClass();
                    return Boxing.boxBoolean(!(defaultConnectionModel.getWifi().isDefault && !defaultConnectionModel.getCarrierMerged().isDefault));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05531(WifiRepositoryImpl wifiRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = wifiRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05531(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                StateFlow defaultConnections = this.this$0.connectivityRepository.getDefaultConnections();
                C05541 c05541 = new C05541(this.this$0, null);
                this.label = 1;
                Object objFirst = FlowKt.first(defaultConnections, c05541, this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiRepositoryImpl.this.new AnonymousClass1(continuation);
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
                C05531 c05531 = new C05531(WifiRepositoryImpl.this, null);
                this.label = 1;
                if (TimeoutKt.withTimeoutOrNull(10000L, c05531, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            WifiRepositoryImpl.this._wifiToggleState.setValue(WifiToggleState.Normal);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$scanForWifi$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16641 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$scanForWifi$1$1, reason: invalid class name and collision with other inner class name */
        final class C05551 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WifiRepositoryImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$scanForWifi$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05561 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ WifiRepositoryImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05561(WifiRepositoryImpl wifiRepositoryImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = wifiRepositoryImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C05561 c05561 = new C05561(this.this$0, continuation);
                    c05561.L$0 = obj;
                    return c05561;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05561) create((DefaultConnectionModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    WifiRepositoryImpl wifiRepositoryImpl = this.this$0;
                    Companion companion = WifiRepositoryImpl.Companion;
                    wifiRepositoryImpl.getClass();
                    return Boxing.boxBoolean(defaultConnectionModel.getWifi().isDefault && !defaultConnectionModel.getCarrierMerged().isDefault);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05551(WifiRepositoryImpl wifiRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = wifiRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05551(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                StateFlow defaultConnections = this.this$0.connectivityRepository.getDefaultConnections();
                C05561 c05561 = new C05561(this.this$0, null);
                this.label = 1;
                Object objFirst = FlowKt.first(defaultConnections, c05561, this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
            }
        }

        public C16641(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiRepositoryImpl.this.new C16641(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16641) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C05551 c05551 = new C05551(WifiRepositoryImpl.this, null);
                this.label = 1;
                if (TimeoutKt.withTimeoutOrNull(10000L, c05551, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            WifiRepositoryImpl.this._wifiToggleState.setValue(WifiToggleState.Normal);
            return Unit.INSTANCE;
        }
    }

    public WifiRepositoryImpl(Context context, UserRepository userRepository, ConnectivityRepository connectivityRepository, CoroutineScope coroutineScope, Executor executor, CoroutineDispatcher coroutineDispatcher, WifiPickerTrackerFactory wifiPickerTrackerFactory, WifiManager wifiManager, LogBuffer logBuffer, TableLogBuffer tableLogBuffer) {
        this.userRepository = userRepository;
        this.connectivityRepository = connectivityRepository;
        this.scope = coroutineScope;
        this.mainExecutor = executor;
        this.bgDispatcher = coroutineDispatcher;
        this.wifiPickerTrackerFactory = wifiPickerTrackerFactory;
        this.wifiManager = wifiManager;
        this.inputLogger = logBuffer;
        this.tableLogger = tableLogBuffer;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        int i = 0;
        WifiRepositoryImpl$lifecycle$1$1 wifiRepositoryImpl$lifecycle$1$1 = new WifiRepositoryImpl$lifecycle$1$1(i);
        wifiRepositoryImpl$lifecycle$1$1.$it = lifecycleRegistry;
        VarHandle.storeStoreFence();
        executor.execute(wifiRepositoryImpl$lifecycle$1$1);
        this.lifecycle = lifecycleRegistry;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(userRepository.selectedUserInfo(), new WifiRepositoryImpl$$ExternalSyntheticLambda0());
        WifiRepositoryImpl$special$$inlined$map$1 wifiRepositoryImpl$special$$inlined$map$1 = new WifiRepositoryImpl$special$$inlined$map$1();
        wifiRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        wifiRepositoryImpl$special$$inlined$map$1.$applicationContext$inlined = context;
        VarHandle.storeStoreFence();
        this.selectedUserContext = wifiRepositoryImpl$special$$inlined$map$1;
        WifiNetworkModel.Inactive inactive = WIFI_NETWORK_DEFAULT;
        this.current = new WifiPickerTrackerInfo(1, false, inactive, CollectionsKt__CollectionsKt.emptyList());
        Flow flowTransformLatest = FlowKt.transformLatest(wifiRepositoryImpl$special$$inlined$map$1, new WifiRepositoryImpl$special$$inlined$flatMapLatest$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowTransformLatest, coroutineScope, companion.getEagerly(), this.current);
        this.wifiPickerTrackerInfo = stateFlowStateIn;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(WifiToggleState.Normal);
        this._wifiToggleState = MutableStateFlow;
        this.wifiToggleState = FlowKt.asStateFlow(MutableStateFlow);
        WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$2 = new WifiRepositoryImpl$special$$inlined$map$2(i);
        wifiRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.onEach(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$2), new AnonymousClass2(null)), tableLogBuffer, "", "isEnabled", false);
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isWifiEnabled = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, eagerly, bool);
        WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$22 = new WifiRepositoryImpl$special$$inlined$map$2(1);
        wifiRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.wifiNetwork = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$22), tableLogBuffer, "", inactive), coroutineScope, companion.getEagerly(), inactive);
        WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$23 = new WifiRepositoryImpl$special$$inlined$map$2(2);
        wifiRepositoryImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.secondaryNetworks = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$23), tableLogBuffer, "", "secondaryNetworks", CollectionsKt__CollectionsKt.emptyList()), coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
        WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$24 = new WifiRepositoryImpl$special$$inlined$map$2(3);
        wifiRepositoryImpl$special$$inlined$map$24.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isWifiDefault = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$24), tableLogBuffer, "", "isDefault", false), coroutineScope, companion.getEagerly(), bool);
        this.wifiActivity = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new WifiRepositoryImpl$wifiActivity$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ACTIVITY_DEFAULT);
        this.wifiScanResults = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new WifiRepositoryImpl$wifiScanResults$1(this, null)), coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
    }

    public static final void access$logActivity(WifiRepositoryImpl wifiRepositoryImpl, int i) {
        LogBuffer logBuffer = wifiRepositoryImpl.inputLogger;
        LogLevel logLevel = LogLevel.DEBUG;
        WifiRepositoryImpl$$ExternalSyntheticLambda2 wifiRepositoryImpl$$ExternalSyntheticLambda2 = new WifiRepositoryImpl$$ExternalSyntheticLambda2(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, wifiRepositoryImpl$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(i != 0 ? i != 1 ? i != 2 ? i != 3 ? "INVALID" : "INOUT" : "OUT" : "IN" : "NONE");
        logBuffer.commit(logMessageObtain);
    }

    public static final void access$logOnWifiEntriesChanged(WifiRepositoryImpl wifiRepositoryImpl, WifiEntry wifiEntry) {
        LogBuffer logBuffer = wifiRepositoryImpl.inputLogger;
        LogLevel logLevel = LogLevel.DEBUG;
        WifiRepositoryImpl$$ExternalSyntheticLambda1 wifiRepositoryImpl$$ExternalSyntheticLambda1 = new WifiRepositoryImpl$$ExternalSyntheticLambda1();
        wifiRepositoryImpl$$ExternalSyntheticLambda1.f$0 = wifiEntry;
        wifiRepositoryImpl$$ExternalSyntheticLambda1.f$1 = wifiRepositoryImpl;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, wifiRepositoryImpl$$ExternalSyntheticLambda1, null);
        logMessageObtain.setStr1(String.valueOf(wifiEntry));
        logBuffer.commit(logMessageObtain);
    }

    public static final void access$logOnWifiStateChanged(WifiRepositoryImpl wifiRepositoryImpl, Integer num) {
        LogBuffer logBuffer = wifiRepositoryImpl.inputLogger;
        LogLevel logLevel = LogLevel.DEBUG;
        WifiRepositoryImpl$$ExternalSyntheticLambda2 wifiRepositoryImpl$$ExternalSyntheticLambda2 = new WifiRepositoryImpl$$ExternalSyntheticLambda2(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, wifiRepositoryImpl$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(num != null ? num.intValue() : -1);
        logBuffer.commit(logMessageObtain);
    }

    public static final void access$logScanResults(WifiRepositoryImpl wifiRepositoryImpl) {
        LogBuffer logBuffer = wifiRepositoryImpl.inputLogger;
        LogLevel logLevel = LogLevel.DEBUG;
        WifiRepositoryImpl$$ExternalSyntheticLambda2 wifiRepositoryImpl$$ExternalSyntheticLambda2 = new WifiRepositoryImpl$$ExternalSyntheticLambda2(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain(TAG, logLevel, wifiRepositoryImpl$$ExternalSyntheticLambda2, null));
    }

    public final void cancelOptimisticToggleTimeoutJobs() {
        Job job = this.scanForWifiTimeoutJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        Job job2 = this.pauseWifiTimeoutJob;
        if (job2 != null) {
            Job.Key key2 = Job.Key;
            job2.cancel(null);
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
        this.wifiManager.setWifiEnabled(true);
        scanForWifi();
    }

    public final WifiPickerTrackerInfo getCurrent() {
        return this.current;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository, com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void pauseWifi() {
        cancelOptimisticToggleTimeoutJobs();
        this.wifiManager.startRestrictingAutoJoinToSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId());
        this.pauseWifiTimeoutJob = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void scanForWifi() {
        cancelOptimisticToggleTimeoutJobs();
        this._wifiToggleState.setValue(WifiToggleState.Scanning);
        this.wifiManager.stopRestrictingAutoJoinToSubscriptionId();
        this.wifiManager.startScan();
        this.scanForWifiTimeoutJob = BuildersKt.launch$default(this.scope, null, null, new C16641(null), 3);
    }

    public final void setCurrent(WifiPickerTrackerInfo wifiPickerTrackerInfo) {
        this.current = wifiPickerTrackerInfo;
    }

    public final WifiNetworkModel toPrimaryWifiNetworkModel(WifiEntry wifiEntry) {
        return !wifiEntry.isPrimaryNetwork() ? WIFI_NETWORK_DEFAULT : toWifiNetworkModel(wifiEntry);
    }

    public final WifiNetworkModel toWifiNetworkModel(WifiEntry wifiEntry) {
        if (wifiEntry instanceof MergedCarrierEntry) {
            MergedCarrierEntry mergedCarrierEntry = (MergedCarrierEntry) wifiEntry;
            return WifiNetworkModel.CarrierMerged.Companion.of(mergedCarrierEntry.getSubscriptionId(), mergedCarrierEntry.getLevel(), this.wifiManager.getMaxSignalLevel() + 1);
        }
        if (wifiEntry.getConnectedState() != 2) {
            return WIFI_NETWORK_DEFAULT;
        }
        return WifiNetworkModel.Active.Companion.of(wifiEntry.shouldShowXLevelIcon(), wifiEntry.getLevel(), wifiEntry.getTitle(), wifiEntry instanceof HotspotNetworkEntry ? WifiNetworkModel.Unavailable.INSTANCE.toHotspotDeviceType(((HotspotNetworkEntry) wifiEntry).getDeviceType()) : WifiNetworkModel.HotspotDeviceType.NONE, 0);
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public LifecycleRegistry getLifecycle() {
        return this.lifecycle;
    }
}
