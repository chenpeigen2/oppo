package com.android.systemui.stylus;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.hardware.BatteryState;
import android.hardware.input.InputManager;
import android.hardware.input.InputSettings;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import android.view.InputDevice;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.shared.hardware.InputManagerKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StylusManager implements InputManager.InputDeviceListener, InputManager.InputDeviceBatteryListener, BluetoothAdapter.OnMetadataChangedListener {
    public static final Companion Companion = new Companion();
    private static final String TAG;
    private final BluetoothAdapter bluetoothAdapter;
    private final Context context;
    private final Executor executor;
    private final FeatureFlags featureFlags;
    private final Handler handler;
    public boolean hasStarted;
    private final InputManager inputManager;
    private final UiEventLogger uiEventLogger;
    private InstanceId usiSessionId;
    private final CopyOnWriteArrayList<StylusCallback> stylusCallbacks = new CopyOnWriteArrayList<>();
    private final Map<Integer, String> inputDeviceAddressMap = new ArrayMap();
    private final Map<Integer, InstanceId> inputDeviceBtSessionIdMap = new ArrayMap();
    private InstanceIdSequence instanceIdSequence = new InstanceIdSequence(8192);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getTAG() {
            return StylusManager.TAG;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StylusCallback {
        default void onStylusAdded(int i) {
        }

        default void onStylusBluetoothChargingStateChanged(int i, BluetoothDevice bluetoothDevice, boolean z) {
        }

        default void onStylusBluetoothConnected(int i, String str) {
        }

        default void onStylusBluetoothDisconnected(int i, String str) {
        }

        default void onStylusFirstUsed() {
        }

        default void onStylusUsiBatteryStateChanged(int i, long j, BatteryState batteryState) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.stylus.StylusManager$onBatteryStateChanged$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ BatteryState $batteryState;
        public /* synthetic */ int $deviceId;
        public /* synthetic */ long $eventTimeMillis;
        public /* synthetic */ StylusManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.hasStarted) {
                boolean z = Build.IS_DEBUGGABLE;
                Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                BatteryState batteryState = this.$batteryState;
                boolean z2 = batteryState.isPresent() && batteryState.getCapacity() > 0.0f;
                StylusManager.access$trackAndLogUsiSession(this.this$0, z2);
                if (z2) {
                    this.this$0.onStylusUsed();
                }
                StylusManager stylusManager = this.this$0;
                int i = this.$deviceId;
                long j = this.$eventTimeMillis;
                BatteryState batteryState2 = this.$batteryState;
                StylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0 stylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0 = new StylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0();
                stylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0.f$0 = i;
                stylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0.f$1 = j;
                stylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0.f$2 = batteryState2;
                VarHandle.storeStoreFence();
                stylusManager.executeStylusCallbacks(stylusManager$onBatteryStateChanged$1$$ExternalSyntheticLambda0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.stylus.StylusManager$onMetadataChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class RunnableC16851 implements Runnable {
        public /* synthetic */ BluetoothDevice $device;
        public /* synthetic */ int $key;
        public /* synthetic */ byte[] $value;
        public /* synthetic */ StylusManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            StylusManager stylusManager = this.this$0;
            if (stylusManager.hasStarted && this.$key == 19 && this.$value != null) {
                Map map = stylusManager.inputDeviceAddressMap;
                BluetoothDevice bluetoothDevice = this.$device;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (Intrinsics.areEqual((String) entry.getValue(), bluetoothDevice.getAddress())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
                if (num != null) {
                    int iIntValue = num.intValue();
                    boolean zEquals = new String(this.$value, Charsets.UTF_8).equals("true");
                    boolean z = Build.IS_DEBUGGABLE;
                    Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                    StylusManager stylusManager2 = this.this$0;
                    BluetoothDevice bluetoothDevice2 = this.$device;
                    StylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0 stylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0 = new StylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0();
                    stylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0.f$0 = iIntValue;
                    stylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0.f$1 = bluetoothDevice2;
                    stylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0.f$2 = zEquals;
                    VarHandle.storeStoreFence();
                    stylusManager2.executeStylusCallbacks(stylusManager$onMetadataChanged$1$$ExternalSyntheticLambda0);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.stylus.StylusManager$startListener$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class RunnableC16861 implements Runnable {
        public /* synthetic */ StylusManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.hasStarted) {
                return;
            }
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            StylusManager stylusManager = this.this$0;
            stylusManager.hasStarted = true;
            InputManager inputManager = stylusManager.inputManager;
            StylusManager$startListener$1$$ExternalSyntheticLambda0 stylusManager$startListener$1$$ExternalSyntheticLambda0 = new StylusManager$startListener$1$$ExternalSyntheticLambda0();
            VarHandle.storeStoreFence();
            InputManagerKt.hasInputDevice(inputManager, stylusManager$startListener$1$$ExternalSyntheticLambda0);
            StylusManager.access$addExistingStylusToMap(this.this$0);
            InputManager inputManager2 = this.this$0.inputManager;
            StylusManager stylusManager2 = this.this$0;
            inputManager2.registerInputDeviceListener(stylusManager2, stylusManager2.handler);
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
    }

    public StylusManager(Context context, InputManager inputManager, BluetoothAdapter bluetoothAdapter, Handler handler, Executor executor, FeatureFlags featureFlags, UiEventLogger uiEventLogger) {
        this.context = context;
        this.inputManager = inputManager;
        this.bluetoothAdapter = bluetoothAdapter;
        this.handler = handler;
        this.executor = executor;
        this.featureFlags = featureFlags;
        this.uiEventLogger = uiEventLogger;
    }

    public static final void access$addExistingStylusToMap(StylusManager stylusManager) {
        for (int i : stylusManager.inputManager.getInputDeviceIds()) {
            InputDevice inputDevice = stylusManager.inputManager.getInputDevice(i);
            if (inputDevice != null && inputDevice.supportsSource(16386)) {
                stylusManager.inputDeviceAddressMap.put(Integer.valueOf(i), inputDevice.getBluetoothAddress());
                if (inputDevice.isExternal()) {
                    String bluetoothAddress = inputDevice.getBluetoothAddress();
                    if (bluetoothAddress != null) {
                        stylusManager.onStylusBluetoothConnected(i, bluetoothAddress);
                    }
                } else {
                    stylusManager.registerBatteryListener(i);
                }
            }
        }
    }

    public static final void access$trackAndLogUsiSession(StylusManager stylusManager, boolean z) {
        int i = !stylusManager.inputDeviceBtSessionIdMap.isEmpty() ? 1 : 0;
        if (z && stylusManager.usiSessionId == null) {
            boolean z2 = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            InstanceId instanceIdNewInstanceId = stylusManager.instanceIdSequence.newInstanceId();
            stylusManager.usiSessionId = instanceIdNewInstanceId;
            stylusManager.uiEventLogger.logWithInstanceIdAndPosition(StylusUiEvent.USI_STYLUS_BATTERY_PRESENCE_FIRST_DETECTED, 0, (String) null, instanceIdNewInstanceId, i);
            return;
        }
        if (z || stylusManager.usiSessionId == null) {
            return;
        }
        boolean z3 = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
        stylusManager.uiEventLogger.logWithInstanceIdAndPosition(StylusUiEvent.USI_STYLUS_BATTERY_PRESENCE_REMOVED, 0, (String) null, stylusManager.usiSessionId, i);
        stylusManager.usiSessionId = null;
    }

    @VisibleForTesting
    public static /* synthetic */ void getInstanceIdSequence$annotations() {
    }

    public final void executeStylusCallbacks(Function1 function1) {
        Iterator<T> it = this.stylusCallbacks.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public final InstanceIdSequence getInstanceIdSequence() {
        return this.instanceIdSequence;
    }

    public void onBatteryStateChanged(int i, long j, BatteryState batteryState) {
        Handler handler = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$batteryState = batteryState;
        anonymousClass1.$deviceId = i;
        anonymousClass1.$eventTimeMillis = j;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        InputDevice inputDevice;
        if (this.hasStarted && (inputDevice = this.inputManager.getInputDevice(i)) != null && inputDevice.supportsSource(16386)) {
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            if (!inputDevice.isExternal()) {
                registerBatteryListener(i);
            }
            String bluetoothAddress = inputDevice.getBluetoothAddress();
            this.inputDeviceAddressMap.put(Integer.valueOf(i), bluetoothAddress);
            Iterator<T> it = this.stylusCallbacks.iterator();
            while (it.hasNext()) {
                ((StylusCallback) it.next()).onStylusAdded(i);
            }
            if (bluetoothAddress != null) {
                onStylusUsed();
                onStylusBluetoothConnected(i, bluetoothAddress);
                Iterator<T> it2 = this.stylusCallbacks.iterator();
                while (it2.hasNext()) {
                    ((StylusCallback) it2.next()).onStylusBluetoothConnected(i, bluetoothAddress);
                }
            }
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        InputDevice inputDevice;
        if (this.hasStarted && (inputDevice = this.inputManager.getInputDevice(i)) != null && inputDevice.supportsSource(16386)) {
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            String bluetoothAddress = inputDevice.getBluetoothAddress();
            String str = this.inputDeviceAddressMap.get(Integer.valueOf(i));
            this.inputDeviceAddressMap.put(Integer.valueOf(i), bluetoothAddress);
            if (str == null && bluetoothAddress != null) {
                onStylusBluetoothConnected(i, bluetoothAddress);
                Iterator<T> it = this.stylusCallbacks.iterator();
                while (it.hasNext()) {
                    ((StylusCallback) it.next()).onStylusBluetoothConnected(i, bluetoothAddress);
                }
            }
            if (str == null || bluetoothAddress != null) {
                return;
            }
            onStylusBluetoothDisconnected(i, str);
            Iterator<T> it2 = this.stylusCallbacks.iterator();
            while (it2.hasNext()) {
                ((StylusCallback) it2.next()).onStylusBluetoothDisconnected(i, str);
            }
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        if (this.hasStarted && this.inputDeviceAddressMap.containsKey(Integer.valueOf(i))) {
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            try {
                this.inputManager.removeInputDeviceBatteryListener(i, this);
            } catch (SecurityException e) {
                Log.e(TAG, e + ": Failed to remove registered battery listener for " + i + ".");
            }
            String str = this.inputDeviceAddressMap.get(Integer.valueOf(i));
            this.inputDeviceAddressMap.remove(Integer.valueOf(i));
            if (str != null) {
                onStylusBluetoothDisconnected(i, str);
                Iterator<T> it = this.stylusCallbacks.iterator();
                while (it.hasNext()) {
                    ((StylusCallback) it.next()).onStylusBluetoothDisconnected(i, str);
                }
            }
            Iterator<T> it2 = this.stylusCallbacks.iterator();
            while (it2.hasNext()) {
                ((StylusCallback) it2.next()).getClass();
            }
        }
    }

    public void onMetadataChanged(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        Handler handler = this.handler;
        RunnableC16851 runnableC16851 = new RunnableC16851();
        runnableC16851.this$0 = this;
        runnableC16851.$key = i;
        runnableC16851.$value = bArr;
        runnableC16851.$device = bluetoothDevice;
        VarHandle.storeStoreFence();
        handler.post(runnableC16851);
    }

    public final void onStylusBluetoothConnected(int i, String str) {
        BluetoothDevice remoteDevice;
        trackAndLogBluetoothSession(i, true);
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (remoteDevice = bluetoothAdapter.getRemoteDevice(str)) == null) {
            return;
        }
        try {
            this.bluetoothAdapter.addOnMetadataChangedListener(remoteDevice, this.executor, this);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, e + ": Metadata listener already registered for device. Ignoring.");
        }
    }

    public final void onStylusBluetoothDisconnected(int i, String str) {
        BluetoothDevice remoteDevice;
        trackAndLogBluetoothSession(i, false);
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (remoteDevice = bluetoothAdapter.getRemoteDevice(str)) == null) {
            return;
        }
        try {
            this.bluetoothAdapter.removeOnMetadataChangedListener(remoteDevice, this);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, e + ": Metadata listener does not exist for device. Ignoring.");
        }
    }

    public final void onStylusUsed() {
        if (this.featureFlags.isEnabled(Flags.TRACK_STYLUS_EVER_USED) && !InputSettings.isStylusEverUsed(this.context)) {
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            InputSettings.setStylusEverUsed(this.context, true);
            Iterator<T> it = this.stylusCallbacks.iterator();
            while (it.hasNext()) {
                ((StylusCallback) it.next()).onStylusFirstUsed();
            }
        }
    }

    public final void registerBatteryListener(int i) {
        try {
            this.inputManager.addInputDeviceBatteryListener(i, this.executor, this);
        } catch (SecurityException e) {
            Log.e(TAG, e + ": Failed to register battery listener for " + i + ".");
        }
    }

    public final void registerCallback(StylusCallback stylusCallback) {
        this.stylusCallbacks.add(stylusCallback);
    }

    public final void setInstanceIdSequence(InstanceIdSequence instanceIdSequence) {
        this.instanceIdSequence = instanceIdSequence;
    }

    public final void startListener() {
        Handler handler = this.handler;
        RunnableC16861 runnableC16861 = new RunnableC16861();
        runnableC16861.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(runnableC16861);
    }

    public final void trackAndLogBluetoothSession(int i, boolean z) {
        boolean z2 = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
        if (z) {
            this.inputDeviceBtSessionIdMap.put(Integer.valueOf(i), this.instanceIdSequence.newInstanceId());
            this.uiEventLogger.logWithInstanceId(StylusUiEvent.BLUETOOTH_STYLUS_CONNECTED, 0, (String) null, this.inputDeviceBtSessionIdMap.get(Integer.valueOf(i)));
        } else {
            this.uiEventLogger.logWithInstanceId(StylusUiEvent.BLUETOOTH_STYLUS_DISCONNECTED, 0, (String) null, this.inputDeviceBtSessionIdMap.get(Integer.valueOf(i)));
            this.inputDeviceBtSessionIdMap.remove(Integer.valueOf(i));
        }
    }

    public final void unregisterCallback(StylusCallback stylusCallback) {
        this.stylusCallbacks.remove(stylusCallback);
    }
}
