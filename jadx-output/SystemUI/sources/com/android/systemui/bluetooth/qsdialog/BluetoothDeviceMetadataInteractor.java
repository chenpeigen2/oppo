package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDeviceMetadataInteractor {
    private static final Companion Companion = new Companion();
    private static final String TAG = "BluetoothDeviceMetadataInteractor";
    private final CoroutineDispatcher backgroundDispatcher;
    private final BluetoothAdapter bluetoothAdapter;
    private final Executor executor;
    private final BluetoothTileDialogLogger logger;
    private final Flow metadataUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Set access$getCachedBluetoothDevices(Companion companion, List list) {
            companion.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DeviceItem deviceItem = (DeviceItem) it.next();
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(deviceItem.getCachedBluetoothDevice()), (Iterable) deviceItem.getCachedBluetoothDevice().getMemberDevice()));
            }
            return linkedHashSet;
        }
    }

    public BluetoothDeviceMetadataInteractor(DeviceItemInteractor deviceItemInteractor, BluetoothAdapter bluetoothAdapter, BluetoothTileDialogLogger bluetoothTileDialogLogger, Executor executor, CoroutineDispatcher coroutineDispatcher) {
        this.bluetoothAdapter = bluetoothAdapter;
        this.logger = bluetoothTileDialogLogger;
        this.executor = executor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.metadataUpdate = FlowKt.transformLatest(FlowKt.distinctUntilChangedBy(deviceItemInteractor.getDeviceItemUpdate(), new BluetoothDeviceMetadataInteractor$$ExternalSyntheticLambda0()), new BluetoothDeviceMetadataInteractor$special$$inlined$flatMapLatest$1(null, this));
    }

    public static final Flow access$callbackUpdateForCachedBluetoothDevice(BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor, CachedBluetoothDevice cachedBluetoothDevice) {
        bluetoothDeviceMetadataInteractor.getClass();
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1(cachedBluetoothDevice, bluetoothDeviceMetadataInteractor, null)), bluetoothDeviceMetadataInteractor.backgroundDispatcher);
    }

    public final Flow getMetadataUpdate() {
        return this.metadataUpdate;
    }
}
