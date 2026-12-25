package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.homecontrols.dagger.HomeControlsRemoteServiceComponent;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.service.ObservableServiceConnection;
import com.android.systemui.util.service.PersistentConnectionManager;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteHomeControlsDataSourceDelegator extends FlowDumperImpl implements HomeControlsDataSource {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "HomeControlsRemoteDataSourceDelegator";
    private final ObservableServiceConnection.Callback callback;
    private final Flow componentInfo;
    private final Lazy connectionManager$delegate;
    private final DreamLogger logger;
    private final MutableStateFlow proxyState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RemoteHomeControlsDataSourceDelegator(CoroutineScope coroutineScope, HomeControlsRemoteServiceComponent.Factory factory, LogBuffer logBuffer, DumpManager dumpManager) {
        super(dumpManager, null);
        this.logger = new DreamLogger(logBuffer, TAG);
        RemoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0 remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0 = new RemoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0();
        remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0.f$0 = factory;
        remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.connectionManager$delegate = LazyKt__LazyJVMKt.lazy(remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        StateFlow subscriptionCount = MutableStateFlow.getSubscriptionCount();
        RemoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1 remoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1 = new RemoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1();
        remoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.dropWhile(remoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1, new RemoteHomeControlsDataSourceDelegator$proxyState$1$2(2, null))), new RemoteHomeControlsDataSourceDelegator$proxyState$1$3(this, null)), coroutineScope);
        MutableStateFlow mutableStateFlow = (MutableStateFlow) dumpValue(MutableStateFlow, "proxyState");
        this.proxyState = mutableStateFlow;
        RemoteHomeControlsDataSourceDelegator$callback$1 remoteHomeControlsDataSourceDelegator$callback$1 = new RemoteHomeControlsDataSourceDelegator$callback$1();
        remoteHomeControlsDataSourceDelegator$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = remoteHomeControlsDataSourceDelegator$callback$1;
        this.componentInfo = dumpWhileCollecting(FlowKt.transformLatest(FlowKt.filterNotNull(mutableStateFlow), new RemoteHomeControlsDataSourceDelegator$special$$inlined$flatMapLatest$1(3, null)), "componentInfo");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PersistentConnectionManager getConnectionManager() {
        return (PersistentConnectionManager) this.connectionManager$delegate.getValue();
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource
    public Flow getComponentInfo() {
        return this.componentInfo;
    }
}
