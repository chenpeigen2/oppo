package com.android.systemui.accessibility.hearingaid;

import android.app.NotificationManager;
import android.content.Context;
import android.util.Log;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepository;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HearingDeviceNotification implements CoreStartable, CachedBluetoothDevice.Callback {
    private static final String ACTION_BLUETOOTH_DEVICE_DETAILS = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    private static final String ACTION_DISMISS_NOTIFICATION = "com.android.systemui.accessibility.hearingaid.DISMISS_NOTIFICATION";
    private static final String CHANNEL_ID = "hearing_device_status";
    public static final Companion Companion = new Companion();
    private static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private static final String KEY_BLUETOOTH_ADDRESS = "device_address";
    private static final String TAG = "HearingDeviceNotification";
    private final CoroutineScope applicationScope;
    private final BluetoothRepository bluetoothRepository;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final HearingDeviceNotificationDismissController dismissController;
    private final Executor mainExecutor;
    private final NotificationManager notificationManager;
    private final Set<CachedBluetoothDevice> trackedDevices = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HearingDeviceNotification(Context context, BluetoothRepository bluetoothRepository, BroadcastDispatcher broadcastDispatcher, NotificationManager notificationManager, HearingDeviceNotificationDismissController hearingDeviceNotificationDismissController, Executor executor, CoroutineScope coroutineScope) {
        this.context = context;
        this.bluetoothRepository = bluetoothRepository;
        this.broadcastDispatcher = broadcastDispatcher;
        this.notificationManager = notificationManager;
        this.dismissController = hearingDeviceNotificationDismissController;
        this.mainExecutor = executor;
        this.applicationScope = coroutineScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x016c  */
    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDeviceAttributesChanged() {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.hearingaid.HearingDeviceNotification.onDeviceAttributesChanged():void");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Log.d(TAG, "Hearing device status notification flag is disabled, not starting.");
    }
}
