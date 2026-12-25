package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class BluetoothRepositoryImpl$fetchConnectionStatus$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Set<BluetoothDevice> $connectedBtDevices;
    final /* synthetic */ Collection<CachedBluetoothDevice> $currentDevices;
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$fetchConnectionStatus$2(BluetoothRepositoryImpl bluetoothRepositoryImpl, Collection collection, Set set, Continuation continuation) {
        super(2, continuation);
        this.$connectedBtDevices = set;
        this.$currentDevices = collection;
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Set<BluetoothDevice> set = this.$connectedBtDevices;
        return new BluetoothRepositoryImpl$fetchConnectionStatus$2(this.this$0, this.$currentDevices, set, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothRepositoryImpl$fetchConnectionStatus$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalBluetoothAdapter bluetoothAdapter;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int i = 2;
        if (this.$connectedBtDevices.isEmpty()) {
            LocalBluetoothManager localBluetoothManager = this.this$0.localBluetoothManager;
            int connectionState = (localBluetoothManager == null || (bluetoothAdapter = localBluetoothManager.getBluetoothAdapter()) == null) ? 0 : bluetoothAdapter.getConnectionState();
            if (!this.$currentDevices.isEmpty()) {
                Collection<CachedBluetoothDevice> collection = this.$currentDevices;
                BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
                Iterator<T> it = collection.iterator();
                if (!it.hasNext()) {
                    Regex$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                int iAccess$maxConnectionStateIncludeMemberDevice = BluetoothRepositoryImpl.access$maxConnectionStateIncludeMemberDevice(bluetoothRepositoryImpl, (CachedBluetoothDevice) it.next());
                while (it.hasNext()) {
                    int iAccess$maxConnectionStateIncludeMemberDevice2 = BluetoothRepositoryImpl.access$maxConnectionStateIncludeMemberDevice(bluetoothRepositoryImpl, (CachedBluetoothDevice) it.next());
                    if (iAccess$maxConnectionStateIncludeMemberDevice < iAccess$maxConnectionStateIncludeMemberDevice2) {
                        iAccess$maxConnectionStateIncludeMemberDevice = iAccess$maxConnectionStateIncludeMemberDevice2;
                    }
                }
                if (iAccess$maxConnectionStateIncludeMemberDevice >= connectionState) {
                    connectionState = iAccess$maxConnectionStateIncludeMemberDevice;
                }
            }
            Collection<CachedBluetoothDevice> collection2 = this.$currentDevices;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection2) {
                if (((CachedBluetoothDevice) obj2).isConnected()) {
                    arrayList.add(obj2);
                }
            }
            return new ConnectionStatusModel((arrayList.isEmpty() && connectionState == 2) ? 0 : connectionState, arrayList);
        }
        Collection<CachedBluetoothDevice> collection3 = this.$currentDevices;
        Set<BluetoothDevice> set = this.$connectedBtDevices;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collection3) {
            if (set.contains(((CachedBluetoothDevice) obj3).getDevice())) {
                arrayList2.add(obj3);
            }
        }
        if (arrayList2.isEmpty()) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "BluetoothRepositoryImpl", "onBluetoothStateChanged connectedBtDevices.size=" + this.$connectedBtDevices.size() + ";connectedBtDevices:" + CollectionsKt___CollectionsKt.toList(this.$connectedBtDevices) + "; currentDevices.size=" + this.$currentDevices.size() + ";currentDevices:" + CollectionsKt___CollectionsKt.toList(this.$currentDevices), null, 8);
            i = 0;
        }
        return new ConnectionStatusModel(i, arrayList2);
    }
}
