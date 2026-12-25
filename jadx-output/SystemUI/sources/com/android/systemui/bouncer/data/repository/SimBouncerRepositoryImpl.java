package com.android.systemui.bouncer.data.repository;

import android.R;
import android.annotation.SuppressLint;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.UserHandle;
import android.telephony.euicc.EuiccManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.data.model.SimPukInputModel;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxy;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SimBouncerRepositoryImpl implements SimBouncerRepository {
    public static final String ACTION_DISABLE_ESIM = "com.android.keyguard.disable_esim";
    public static final Companion Companion = new Companion();
    private SimPukInputModel _simPukInputModel;

    @SuppressLint({"MissingPermission"})
    private final StateFlow activeSubscriptionInfo;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow disableEsimErrorMessage;
    private final StateFlow errorDialogMessage;

    @SuppressLint({"MissingPermission"})
    private final StateFlow isLockedEsim;
    public final boolean isPukScreenAvailable;
    private final StateFlow isSimPukLocked;
    private final Flow simBouncerModel;
    private final MutableStateFlow simVerificationErrorMessage;
    private final StateFlow subscriptionId;
    private final SubscriptionManagerProxy subscriptionManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public SimBouncerRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Resources resources, KeyguardUpdateMonitor keyguardUpdateMonitor, SubscriptionManagerProxy subscriptionManagerProxy, BroadcastDispatcher broadcastDispatcher, EuiccManager euiccManager) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.subscriptionManager = subscriptionManagerProxy;
        this.isPukScreenAvailable = resources.getBoolean(R.bool.config_localDisplaysMirrorContent);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new SimBouncerRepositoryImpl$simBouncerModel$1(keyguardUpdateMonitor, null));
        SimBouncerRepositoryImpl$special$$inlined$map$1 simBouncerRepositoryImpl$special$$inlined$map$1 = new SimBouncerRepositoryImpl$special$$inlined$map$1();
        simBouncerRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        simBouncerRepositoryImpl$special$$inlined$map$1.this$0 = this;
        simBouncerRepositoryImpl$special$$inlined$map$1.$keyguardUpdateMonitor$inlined = keyguardUpdateMonitor;
        VarHandle.storeStoreFence();
        this.simBouncerModel = simBouncerRepositoryImpl$special$$inlined$map$1;
        int i = 0;
        SimBouncerRepositoryImpl$special$$inlined$map$2 simBouncerRepositoryImpl$special$$inlined$map$2 = new SimBouncerRepositoryImpl$special$$inlined$map$2(i);
        simBouncerRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = simBouncerRepositoryImpl$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.subscriptionId = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), -1);
        StateFlow subscriptionId = getSubscriptionId();
        SimBouncerRepositoryImpl$special$$inlined$map$3 simBouncerRepositoryImpl$special$$inlined$map$3 = new SimBouncerRepositoryImpl$special$$inlined$map$3(i);
        simBouncerRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = subscriptionId;
        simBouncerRepositoryImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeSubscriptionInfo = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$3, coroutineScope, companion.getEagerly(), null);
        StateFlow activeSubscriptionInfo = getActiveSubscriptionInfo();
        int i2 = 1;
        SimBouncerRepositoryImpl$special$$inlined$map$3 simBouncerRepositoryImpl$special$$inlined$map$32 = new SimBouncerRepositoryImpl$special$$inlined$map$3(i2);
        simBouncerRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = activeSubscriptionInfo;
        simBouncerRepositoryImpl$special$$inlined$map$32.this$0 = euiccManager;
        VarHandle.storeStoreFence();
        this.isLockedEsim = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$32, coroutineScope, companion.getEagerly(), null);
        SimBouncerRepositoryImpl$special$$inlined$map$2 simBouncerRepositoryImpl$special$$inlined$map$22 = new SimBouncerRepositoryImpl$special$$inlined$map$2(i2);
        simBouncerRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = simBouncerRepositoryImpl$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.isSimPukLocked = FlowKt.stateIn(simBouncerRepositoryImpl$special$$inlined$map$22, coroutineScope, companion.getEagerly(), Boolean.FALSE);
        IntentFilter intentFilter = new IntentFilter("com.android.keyguard.disable_esim");
        SimBouncerRepositoryImpl$$ExternalSyntheticLambda0 simBouncerRepositoryImpl$$ExternalSyntheticLambda0 = new SimBouncerRepositoryImpl$$ExternalSyntheticLambda0();
        simBouncerRepositoryImpl$$ExternalSyntheticLambda0.f$0 = resources;
        VarHandle.storeStoreFence();
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, (UserHandle) null, 0, simBouncerRepositoryImpl$$ExternalSyntheticLambda0, 14);
        this.disableEsimErrorMessage = flowBroadcastFlow$default;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.simVerificationErrorMessage = MutableStateFlow;
        this.errorDialogMessage = FlowKt.stateIn(FlowKt.merge(flowBroadcastFlow$default, MutableStateFlow), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this._simPukInputModel = new SimPukInputModel(null, null);
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public StateFlow getActiveSubscriptionInfo() {
        return this.activeSubscriptionInfo;
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public StateFlow getErrorDialogMessage() {
        return this.errorDialogMessage;
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public SimPukInputModel getSimPukInputModel() {
        return this._simPukInputModel;
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public StateFlow getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public StateFlow isLockedEsim() {
        return this.isLockedEsim;
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public StateFlow isSimPukLocked() {
        return this.isSimPukLocked;
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public void setSimPukUserInput(String str, String str2) {
        this._simPukInputModel = new SimPukInputModel(str, str2);
    }

    @Override // com.android.systemui.bouncer.data.repository.SimBouncerRepository
    public void setSimVerificationErrorMessage(String str) {
        this.simVerificationErrorMessage.setValue(str);
    }
}
