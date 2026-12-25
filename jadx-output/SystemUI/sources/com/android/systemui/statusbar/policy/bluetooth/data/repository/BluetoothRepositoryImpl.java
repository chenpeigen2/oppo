package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import android.bluetooth.BluetoothDevice;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl$$ExternalSyntheticLambda6;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BluetoothRepositoryImpl implements BluetoothRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BluetoothRepositoryImpl";
    private final CoroutineDispatcher bgDispatcher;
    private final StateFlow connectedDevices;
    private final LocalBluetoothManager localBluetoothManager;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl$fetchConnectionStatusInBackground$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConnectionStatusFetchedCallback $callback;
        final /* synthetic */ Set<BluetoothDevice> $connectedBtDevices;
        final /* synthetic */ Collection<CachedBluetoothDevice> $currentDevices;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Collection collection, Set set, ConnectionStatusFetchedCallback connectionStatusFetchedCallback, Continuation continuation) {
            super(2, continuation);
            this.$currentDevices = collection;
            this.$connectedBtDevices = set;
            this.$callback = connectionStatusFetchedCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothRepositoryImpl.this.new AnonymousClass1(this.$currentDevices, this.$connectedBtDevices, this.$callback, continuation);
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
                BluetoothRepositoryImpl bluetoothRepositoryImpl = BluetoothRepositoryImpl.this;
                Collection<CachedBluetoothDevice> collection = this.$currentDevices;
                Set<BluetoothDevice> set = this.$connectedBtDevices;
                this.label = 1;
                obj = BluetoothRepositoryImpl.access$fetchConnectionStatus(bluetoothRepositoryImpl, collection, set, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ((BluetoothControllerImpl$$ExternalSyntheticLambda6) this.$callback).onConnectionStatusFetched((ConnectionStatusModel) obj);
            return Unit.INSTANCE;
        }
    }

    public BluetoothRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, LocalBluetoothManager localBluetoothManager) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.localBluetoothManager = localBluetoothManager;
        this.connectedDevices = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new BluetoothRepositoryImpl$connectedDevices$1(this, null)), new BluetoothRepositoryImpl$connectedDevices$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public static final Object access$fetchConnectionStatus(BluetoothRepositoryImpl bluetoothRepositoryImpl, Collection collection, Set set, Continuation continuation) {
        return BuildersKt.withContext(bluetoothRepositoryImpl.bgDispatcher, new BluetoothRepositoryImpl$fetchConnectionStatus$2(bluetoothRepositoryImpl, collection, set, null), continuation);
    }

    public static final int access$maxConnectionStateIncludeMemberDevice(BluetoothRepositoryImpl bluetoothRepositoryImpl, CachedBluetoothDevice cachedBluetoothDevice) {
        Integer num;
        bluetoothRepositoryImpl.getClass();
        Iterator<T> it = cachedBluetoothDevice.getMemberDevice().iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((CachedBluetoothDevice) it.next()).getMaxConnectionState());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((CachedBluetoothDevice) it.next()).getMaxConnectionState());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : cachedBluetoothDevice.getMaxConnectionState();
        int maxConnectionState = cachedBluetoothDevice.getMaxConnectionState();
        return iIntValue < maxConnectionState ? maxConnectionState : iIntValue;
    }

    @Override // com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepository
    public void fetchConnectionStatusInBackground(Collection<? extends CachedBluetoothDevice> collection, Set<BluetoothDevice> set, ConnectionStatusFetchedCallback connectionStatusFetchedCallback) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(collection, set, connectionStatusFetchedCallback, null), 7);
    }

    @Override // com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepository
    public StateFlow getConnectedDevices() {
        return this.connectedDevices;
    }
}
