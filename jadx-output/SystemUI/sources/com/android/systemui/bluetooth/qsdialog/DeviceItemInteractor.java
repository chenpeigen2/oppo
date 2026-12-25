package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItemInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DeviceItemInteractor";
    private final AudioModeInteractor audioModeInteractor;
    private final AudioSharingInteractor audioSharingInteractor;
    private final CoroutineDispatcher backgroundDispatcher;
    private final BluetoothAdapter bluetoothAdapter;
    private final BluetoothTileDialogRepository bluetoothTileDialogRepository;
    private final CoroutineScope coroutineScope;
    private final List<DeviceItemType> deviceItemDisplayPriority;
    private final List<DeviceItemFactory> deviceItemFactoryList;
    private final SharedFlow deviceItemUpdateRequest;
    private final LocalBluetoothManager localBluetoothManager;
    private final BluetoothTileDialogLogger logger;
    private final MutableSharedFlow mutableDeviceItemUpdate = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
    private final MutableStateFlow mutableShowSeeAllUpdate = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceItemInteractor(BluetoothTileDialogRepository bluetoothTileDialogRepository, AudioSharingInteractor audioSharingInteractor, BluetoothAdapter bluetoothAdapter, LocalBluetoothManager localBluetoothManager, SystemClock systemClock, BluetoothTileDialogLogger bluetoothTileDialogLogger, List<DeviceItemFactory> list, List<DeviceItemType> list2, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, AudioModeInteractor audioModeInteractor) {
        this.bluetoothTileDialogRepository = bluetoothTileDialogRepository;
        this.audioSharingInteractor = audioSharingInteractor;
        this.bluetoothAdapter = bluetoothAdapter;
        this.localBluetoothManager = localBluetoothManager;
        this.systemClock = systemClock;
        this.logger = bluetoothTileDialogLogger;
        this.deviceItemFactoryList = list;
        this.deviceItemDisplayPriority = list2;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.audioModeInteractor = audioModeInteractor;
        this.deviceItemUpdateRequest = FlowKt.shareIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceItemInteractor$deviceItemUpdateRequest$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 1), 0);
    }

    public final SharedFlow getDeviceItemUpdate() {
        return FlowKt.asSharedFlow(this.mutableDeviceItemUpdate);
    }

    public final SharedFlow getDeviceItemUpdateRequest() {
        return this.deviceItemUpdateRequest;
    }

    public final StateFlow getShowSeeAllUpdate$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return FlowKt.asStateFlow(this.mutableShowSeeAllUpdate);
    }

    public final Object updateDeviceItems$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(Context context, DeviceFetchTrigger deviceFetchTrigger, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new DeviceItemInteractor$updateDeviceItems$2(this, deviceFetchTrigger, context, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
