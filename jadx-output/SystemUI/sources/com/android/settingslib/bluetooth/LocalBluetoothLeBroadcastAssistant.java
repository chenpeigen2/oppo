package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothLeBroadcastReceiveState;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalBluetoothLeBroadcastAssistant implements LocalBluetoothProfile {
    public static final HashSet UNKNOWN_CHANNEL = new HashSet(List.of(-1));
    public final AnonymousClass2 mAssistantCallback;
    public final Map mCachedCallbackExecutorMap = new ConcurrentHashMap();
    public final CachedBluetoothDeviceManager mDeviceManager;
    public final Executor mExecutor;
    public boolean mIsProfileReady;
    public final LocalBluetoothProfileManager mProfileManager;
    public BluetoothLeBroadcastAssistant mService;
    public final AnonymousClass1 mServiceListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements BluetoothProfile.ServiceListener {
        public /* synthetic */ LocalBluetoothLeBroadcastAssistant this$0;

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            Log.d("LocalBluetoothLeBroadcastAssistant", "Bluetooth service connected");
            BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = (BluetoothLeBroadcastAssistant) bluetoothProfile;
            this.this$0.mService = bluetoothLeBroadcastAssistant;
            List connectedDevices = bluetoothLeBroadcastAssistant.getConnectedDevices();
            while (!connectedDevices.isEmpty()) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) connectedDevices.remove(0);
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                if (cachedBluetoothDeviceFindDevice == null) {
                    Log.d("LocalBluetoothLeBroadcastAssistant", "LocalBluetoothLeBroadcastAssistant found new device: " + bluetoothDevice);
                    cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.addDevice(bluetoothDevice);
                }
                cachedBluetoothDeviceFindDevice.onProfileStateChanged(this.this$0, 2);
                cachedBluetoothDeviceFindDevice.refresh();
            }
            this.this$0.mProfileManager.callServiceConnectedListeners();
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = this.this$0;
            if (localBluetoothLeBroadcastAssistant.mIsProfileReady) {
                return;
            }
            localBluetoothLeBroadcastAssistant.mIsProfileReady = true;
            localBluetoothLeBroadcastAssistant.registerServiceCallBack(localBluetoothLeBroadcastAssistant.mExecutor, localBluetoothLeBroadcastAssistant.mAssistantCallback);
            Log.d("LocalBluetoothLeBroadcastAssistant", "onServiceConnected, register mCachedCallbackExecutorMap = " + this.this$0.mCachedCallbackExecutorMap);
            Map map = this.this$0.mCachedCallbackExecutorMap;
            LocalBluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0 localBluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0 = new LocalBluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0();
            localBluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ConcurrentHashMap) map).forEach(localBluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceDisconnected(int i) {
            if (i != 29) {
                Log.d("LocalBluetoothLeBroadcastAssistant", "The profile is not LE_AUDIO_BROADCAST_ASSISTANT");
                return;
            }
            Log.d("LocalBluetoothLeBroadcastAssistant", "Bluetooth service disconnected");
            this.this$0.mProfileManager.callServiceDisconnectedListeners();
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = this.this$0;
            if (localBluetoothLeBroadcastAssistant.mIsProfileReady) {
                localBluetoothLeBroadcastAssistant.mIsProfileReady = false;
                localBluetoothLeBroadcastAssistant.unregisterServiceCallBack(localBluetoothLeBroadcastAssistant.mAssistantCallback);
                this.this$0.mCachedCallbackExecutorMap.clear();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements BluetoothLeBroadcastAssistant.Callback {
        public final void onReceiveStateChanged(BluetoothDevice bluetoothDevice, int i, BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState) {
        }

        public final void onSearchStartFailed(int i) {
        }

        public final void onSearchStarted(int i) {
        }

        public final void onSearchStopFailed(int i) {
        }

        public final void onSearchStopped(int i) {
        }

        public final void onSourceAddFailed(BluetoothDevice bluetoothDevice, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata, int i) {
        }

        public final void onSourceAdded(BluetoothDevice bluetoothDevice, int i, int i2) {
        }

        public final void onSourceFound(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        }

        public final void onSourceModified(BluetoothDevice bluetoothDevice, int i, int i2) {
        }

        public final void onSourceModifyFailed(BluetoothDevice bluetoothDevice, int i, int i2) {
        }

        public final void onSourceRemoveFailed(BluetoothDevice bluetoothDevice, int i, int i2) {
        }

        public final void onSourceRemoved(BluetoothDevice bluetoothDevice, int i, int i2) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class LocalBluetoothLeBroadcastSourceState {
        public static final /* synthetic */ LocalBluetoothLeBroadcastSourceState[] $VALUES;
        public static final LocalBluetoothLeBroadcastSourceState DECRYPTION_FAILED;
        public static final LocalBluetoothLeBroadcastSourceState PAUSED;
        public static final LocalBluetoothLeBroadcastSourceState PAUSED_BY_RECEIVER;
        public static final LocalBluetoothLeBroadcastSourceState STREAMING;
        public static final LocalBluetoothLeBroadcastSourceState UNKNOWN;

        static {
            LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState = new LocalBluetoothLeBroadcastSourceState("UNKNOWN", 0);
            UNKNOWN = localBluetoothLeBroadcastSourceState;
            LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState2 = new LocalBluetoothLeBroadcastSourceState("STREAMING", 1);
            STREAMING = localBluetoothLeBroadcastSourceState2;
            LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState3 = new LocalBluetoothLeBroadcastSourceState("DECRYPTION_FAILED", 2);
            DECRYPTION_FAILED = localBluetoothLeBroadcastSourceState3;
            LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState4 = new LocalBluetoothLeBroadcastSourceState("PAUSED", 3);
            PAUSED = localBluetoothLeBroadcastSourceState4;
            LocalBluetoothLeBroadcastSourceState localBluetoothLeBroadcastSourceState5 = new LocalBluetoothLeBroadcastSourceState("PAUSED_BY_RECEIVER", 4);
            PAUSED_BY_RECEIVER = localBluetoothLeBroadcastSourceState5;
            $VALUES = new LocalBluetoothLeBroadcastSourceState[]{localBluetoothLeBroadcastSourceState, localBluetoothLeBroadcastSourceState2, localBluetoothLeBroadcastSourceState3, localBluetoothLeBroadcastSourceState4, localBluetoothLeBroadcastSourceState5};
        }

        public static LocalBluetoothLeBroadcastSourceState valueOf(String str) {
            return (LocalBluetoothLeBroadcastSourceState) Enum.valueOf(LocalBluetoothLeBroadcastSourceState.class, str);
        }

        public static LocalBluetoothLeBroadcastSourceState[] values() {
            return (LocalBluetoothLeBroadcastSourceState[]) $VALUES.clone();
        }
    }

    public LocalBluetoothLeBroadcastAssistant(Context context, CachedBluetoothDeviceManager cachedBluetoothDeviceManager, LocalBluetoothProfileManager localBluetoothProfileManager, Handler handler) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mServiceListener = anonymousClass1;
        this.mAssistantCallback = new AnonymousClass2();
        this.mProfileManager = localBluetoothProfileManager;
        this.mDeviceManager = cachedBluetoothDeviceManager;
        this.mExecutor = Executors.newSingleThreadExecutor();
        BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, new BluetoothProfileListenerProxy(anonymousClass1, handler), 29);
        new BluetoothLeBroadcastMetadata.Builder();
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean accessProfileEnabled() {
        return false;
    }

    public final void addSource(BluetoothDevice bluetoothDevice, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        if (bluetoothLeBroadcastAssistant == null) {
            Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
            return;
        }
        try {
            bluetoothLeBroadcastAssistant.addSource(bluetoothDevice, bluetoothLeBroadcastMetadata, false);
        } catch (IllegalStateException e) {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && defaultAdapter.isEnabled()) {
                throw e;
            }
            Log.d("LocalBluetoothLeBroadcastAssistant", "Catch addSource failure when bt is disabled: " + e);
        }
    }

    public final void finalize() {
        Log.d("LocalBluetoothLeBroadcastAssistant", "finalize()");
        if (this.mService != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(29, this.mService);
                this.mService = null;
            } catch (Throwable th) {
                Log.w("LocalBluetoothLeBroadcastAssistant", "Error cleaning up LeAudio proxy", th);
            }
        }
    }

    public List<BluetoothDevice> getAllConnectedDevices() {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        return bluetoothLeBroadcastAssistant == null ? new ArrayList(0) : bluetoothLeBroadcastAssistant.getConnectedDevices();
    }

    public List<BluetoothDevice> getConnectedDevices() {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        return bluetoothLeBroadcastAssistant == null ? new ArrayList(0) : bluetoothLeBroadcastAssistant.getDevicesMatchingConnectionStates(new int[]{2, 1, 3});
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionPolicy(BluetoothDevice bluetoothDevice) {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        if (bluetoothLeBroadcastAssistant == null || bluetoothDevice == null) {
            return 0;
        }
        return bluetoothLeBroadcastAssistant.getConnectionPolicy(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionStatus(BluetoothDevice bluetoothDevice) {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        if (bluetoothLeBroadcastAssistant == null) {
            return 0;
        }
        return bluetoothLeBroadcastAssistant.getConnectionState(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getDrawableResource(BluetoothClass bluetoothClass) {
        return 0;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public int getOrdinal() {
        return 1;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public int getProfileId() {
        return 29;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isEnabled(BluetoothDevice bluetoothDevice) {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        return (bluetoothLeBroadcastAssistant == null || bluetoothDevice == null || bluetoothLeBroadcastAssistant.getConnectionPolicy(bluetoothDevice) <= 0) ? false : true;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isProfileReady() {
        return this.mIsProfileReady;
    }

    public final void registerServiceCallBack(Executor executor, BluetoothLeBroadcastAssistant.Callback callback) {
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        if (bluetoothLeBroadcastAssistant == null) {
            Log.d("LocalBluetoothLeBroadcastAssistant", "registerServiceCallBack failed, the BluetoothLeBroadcastAssistant is null.");
            ((ConcurrentHashMap) this.mCachedCallbackExecutorMap).putIfAbsent(callback, executor);
            return;
        }
        try {
            bluetoothLeBroadcastAssistant.registerCallback(executor, callback);
        } catch (IllegalArgumentException e) {
            Log.w("LocalBluetoothLeBroadcastAssistant", "registerServiceCallBack failed. " + e.getMessage());
        }
    }

    public final String toString() {
        return "LE_AUDIO_BROADCAST_ASSISTANT";
    }

    public final void unregisterServiceCallBack(BluetoothLeBroadcastAssistant.Callback callback) {
        this.mCachedCallbackExecutorMap.remove(callback);
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = this.mService;
        if (bluetoothLeBroadcastAssistant == null) {
            Log.d("LocalBluetoothLeBroadcastAssistant", "unregisterServiceCallBack failed, the BluetoothLeBroadcastAssistant is null.");
            return;
        }
        try {
            bluetoothLeBroadcastAssistant.unregisterCallback(callback);
        } catch (IllegalArgumentException e) {
            Log.w("LocalBluetoothLeBroadcastAssistant", "unregisterServiceCallBack failed. " + e.getMessage());
        }
    }
}
