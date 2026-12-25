package com.android.systemui.keyguard.data.quickaffordance;

import android.os.UserHandle;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardQuickAffordanceRemoteUserSelectionManager implements KeyguardQuickAffordanceSelectionManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardQuickAffordanceMultiUserSelectionManager";
    private final StateFlow _selections;
    private final KeyguardQuickAffordanceProviderClientFactory clientFactory;
    private final StateFlow clientOrNull;
    private final CoroutineScope scope;
    private final Flow selections;
    private final UserHandle userHandle;
    private final Flow userId;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardQuickAffordanceRemoteUserSelectionManager(CoroutineScope coroutineScope, UserTracker userTracker, KeyguardQuickAffordanceProviderClientFactory keyguardQuickAffordanceProviderClientFactory, UserHandle userHandle) {
        this.scope = coroutineScope;
        this.userTracker = userTracker;
        this.clientFactory = keyguardQuickAffordanceProviderClientFactory;
        this.userHandle = userHandle;
        Flow flowTracedConflatedCallbackFlow = FlowTracing.INSTANCE.tracedConflatedCallbackFlow("userId", new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1(this, null));
        this.userId = flowTracedConflatedCallbackFlow;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flowTracedConflatedCallbackFlow);
        KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1 keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1();
        keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1, coroutineScope, companion.getEagerly(), null);
        this.clientOrNull = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, companion.getEagerly(), MapsKt__MapsKt.emptyMap());
        this._selections = stateFlowStateIn2;
        this.selections = stateFlowStateIn2;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public final void clearSelections() {
        CustomizationProviderClient customizationProviderClient = (CustomizationProviderClient) this.clientOrNull.getValue();
        if (customizationProviderClient != null) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new KeyguardQuickAffordanceRemoteUserSelectionManager$clearSelections$1$1(customizationProviderClient, null), 7);
        }
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public Map<String, List<String>> getSelections() {
        return (Map) this._selections.getValue();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public void setSelections(String str, List<String> list) {
        CustomizationProviderClient customizationProviderClient = (CustomizationProviderClient) this.clientOrNull.getValue();
        if (customizationProviderClient != null) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1(customizationProviderClient, str, list, null), 7);
        }
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    /* renamed from: getSelections */
    public Flow mo5956getSelections() {
        return this.selections;
    }
}
