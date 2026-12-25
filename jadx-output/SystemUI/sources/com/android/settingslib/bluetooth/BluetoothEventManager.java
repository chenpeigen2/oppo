package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothUuid;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.ParcelUuid;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArraySet;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.util.ArrayUtils;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceStatsLogUtils;
import com.android.systemui.R;
import com.android.systemui.keyboard.KeyboardUI;
import java.lang.invoke.VarHandle;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BluetoothEventManager {
    public static final boolean DEBUG = Log.isLoggable("BluetoothEventManager", 3);
    public IntentFilter mAdapterIntentFilter;
    public BluetoothBroadcastReceiver mBroadcastReceiver;
    public LocalBluetoothManager mBtManager;
    public Collection mCallbacks;
    public Context mContext;
    public CachedBluetoothDeviceManager mDeviceManager;
    public BluetoothBroadcastReceiver mFoundBroadcastReceiver;
    public Map mHandlerMap;
    public boolean mIsInterceptBluetoothConnect;
    public boolean mIsWorkProfile;
    public LocalBluetoothAdapter mLocalAdapter;
    public BluetoothBroadcastReceiver mProfileBroadcastReceiver;
    public IntentFilter mProfileIntentFilter;
    public android.os.Handler mReceiverHandler;
    public UserHandle mUserHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BluetoothBroadcastReceiver extends BroadcastReceiver {
        public BluetoothBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.ASSOCIATE_DEVICE");
            if (bluetoothDevice == null) {
                bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            }
            Handler handler = (Handler) BluetoothEventManager.this.mHandlerMap.get(action);
            if (handler != null) {
                handler.onReceive(context, intent, bluetoothDevice);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Handler {
        void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScanningStateChangedHandler implements Handler {
        public final boolean mStarted;

        public ScanningStateChangedHandler(boolean z) {
            this.mStarted = z;
        }

        @Override // com.android.settingslib.bluetooth.BluetoothEventManager.Handler
        public final void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            Iterator it = ((CopyOnWriteArrayList) BluetoothEventManager.this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((BluetoothCallback) it.next()).getClass();
            }
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = BluetoothEventManager.this.mDeviceManager;
            boolean z = this.mStarted;
            synchronized (cachedBluetoothDeviceManager) {
                if (z) {
                    for (int size = cachedBluetoothDeviceManager.mCachedDevices.size() - 1; size >= 0; size--) {
                        CachedBluetoothDevice cachedBluetoothDevice = cachedBluetoothDeviceManager.mCachedDevices.get(size);
                        cachedBluetoothDevice.setJustDiscovered(false);
                        Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice.getMemberDevice();
                        if (!memberDevice.isEmpty()) {
                            Iterator<CachedBluetoothDevice> it2 = memberDevice.iterator();
                            while (it2.hasNext()) {
                                it2.next().setJustDiscovered(false);
                            }
                            return;
                        } else {
                            CachedBluetoothDevice subDevice = cachedBluetoothDevice.getSubDevice();
                            if (subDevice != null) {
                                subDevice.setJustDiscovered(false);
                            }
                        }
                    }
                }
            }
        }
    }

    public void addHandler(String str, Handler handler) {
        this.mHandlerMap.put(str, handler);
        this.mAdapterIntentFilter.addAction(str);
    }

    public void addProfileHandler(String str, Handler handler) {
        this.mHandlerMap.put(str, handler);
        this.mProfileIntentFilter.addAction(str);
    }

    public void dispatchActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        CachedBluetoothDevice cachedBluetoothDevice2 = cachedBluetoothDevice;
        for (CachedBluetoothDevice cachedBluetoothDevice3 : this.mDeviceManager.getCachedDevicesCopy()) {
            CachedBluetoothDevice subDevice = cachedBluetoothDevice3.getSubDevice();
            Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice3.getMemberDevice();
            ArraySet arraySet = new ArraySet(0);
            arraySet.add(cachedBluetoothDevice3);
            if (!memberDevice.isEmpty()) {
                arraySet.addAll(memberDevice);
            } else if (subDevice != null) {
                arraySet.add(subDevice);
            }
            if (cachedBluetoothDevice != null) {
                Stream stream = arraySet.stream();
                BluetoothEventManager$$ExternalSyntheticLambda0 bluetoothEventManager$$ExternalSyntheticLambda0 = new BluetoothEventManager$$ExternalSyntheticLambda0();
                bluetoothEventManager$$ExternalSyntheticLambda0.f$0 = cachedBluetoothDevice;
                VarHandle.storeStoreFence();
                if (stream.anyMatch(bluetoothEventManager$$ExternalSyntheticLambda0)) {
                    Log.d("BluetoothEventManager", "The active device is in the set, report main device as active device:" + cachedBluetoothDevice3.getDevice() + ", active device:" + cachedBluetoothDevice.getDevice());
                    cachedBluetoothDevice2 = cachedBluetoothDevice3;
                }
            }
            boolean zEquals = cachedBluetoothDevice3.equals(cachedBluetoothDevice2);
            BluetoothEventManager$$ExternalSyntheticLambda1 bluetoothEventManager$$ExternalSyntheticLambda1 = new BluetoothEventManager$$ExternalSyntheticLambda1();
            bluetoothEventManager$$ExternalSyntheticLambda1.f$0 = zEquals;
            bluetoothEventManager$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            arraySet.forEach(bluetoothEventManager$$ExternalSyntheticLambda1);
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.mDeviceManager;
            synchronized (cachedBluetoothDeviceManager) {
                if (cachedBluetoothDevice3.isHearingDevice()) {
                    cachedBluetoothDeviceManager.mHearingAidDeviceManager.onActiveDeviceChanged(cachedBluetoothDevice3);
                    cachedBluetoothDeviceManager.mHearingAidDeviceManager.notifyDevicesConnectionStatusChanged();
                }
            }
        }
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((BluetoothCallback) it.next()).onActiveDeviceChanged(cachedBluetoothDevice2, i);
        }
    }

    public final void dispatchDeviceAdded(CachedBluetoothDevice cachedBluetoothDevice) {
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((BluetoothCallback) it.next()).onDeviceAdded(cachedBluetoothDevice);
        }
    }

    public final void dispatchDeviceRemoved(CachedBluetoothDevice cachedBluetoothDevice) {
        Iterator it = ((CopyOnWriteArrayList) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((BluetoothCallback) it.next()).onDeviceDeleted(cachedBluetoothDevice);
        }
    }

    public final void readPairedDevices() {
        Set<BluetoothDevice> bondedDevices;
        CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.mDeviceManager;
        try {
            bondedDevices = this.mLocalAdapter.getBondedDevices();
        } catch (SecurityException e) {
            Log.e("BluetoothEventManager", "Fail to get bonded devices, " + e);
            bondedDevices = null;
        }
        if (bondedDevices == null) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (cachedBluetoothDeviceManager.findDevice(bluetoothDevice) == null) {
                cachedBluetoothDeviceManager.addDevice(bluetoothDevice);
            }
        }
    }

    public void registerAdapterIntentReceiver() {
        BluetoothBroadcastReceiver bluetoothBroadcastReceiver = this.mBroadcastReceiver;
        IntentFilter intentFilter = this.mAdapterIntentFilter;
        android.os.Handler handler = this.mReceiverHandler;
        UserHandle userHandle = this.mUserHandle;
        Context context = this.mContext;
        if (userHandle == null) {
            context.registerReceiver(bluetoothBroadcastReceiver, intentFilter, null, handler, 2);
        } else {
            context.registerReceiverAsUser(bluetoothBroadcastReceiver, userHandle, intentFilter, null, handler, 2);
        }
    }

    public final void registerCallback(BluetoothCallback bluetoothCallback) {
        ((CopyOnWriteArrayList) this.mCallbacks).add(bluetoothCallback);
    }

    public void registerProfileIntentReceiver() {
        BluetoothBroadcastReceiver bluetoothBroadcastReceiver = this.mProfileBroadcastReceiver;
        IntentFilter intentFilter = this.mProfileIntentFilter;
        android.os.Handler handler = this.mReceiverHandler;
        UserHandle userHandle = this.mUserHandle;
        Context context = this.mContext;
        if (userHandle == null) {
            context.registerReceiver(bluetoothBroadcastReceiver, intentFilter, null, handler, 2);
        } else {
            context.registerReceiverAsUser(bluetoothBroadcastReceiver, userHandle, intentFilter, null, handler, 2);
        }
    }

    public void setInterceptConnectBluetoothState(boolean z) {
        this.mIsInterceptBluetoothConnect = z;
    }

    public final void unregisterCallback(BluetoothCallback bluetoothCallback) {
        ((CopyOnWriteArrayList) this.mCallbacks).remove(bluetoothCallback);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeviceFoundHandler implements Handler {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BluetoothEventManager this$0;

        public /* synthetic */ DeviceFoundHandler(BluetoothEventManager bluetoothEventManager, int i) {
            this.$r8$classId = i;
            this.this$0 = bluetoothEventManager;
        }

        private final void onReceive$com$android$settingslib$bluetooth$BluetoothEventManager$BondStateChangedHandler(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            int i;
            if (bluetoothDevice == null) {
                Log.e("BluetoothEventManager", "ACTION_BOND_STATE_CHANGED with no EXTRA_DEVICE");
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", Integer.MIN_VALUE);
            BluetoothEventManager bluetoothEventManager = this.this$0;
            if (!bluetoothEventManager.mIsInterceptBluetoothConnect) {
                synchronized (bluetoothEventManager.mDeviceManager) {
                }
            }
            CachedBluetoothDevice cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
            if (cachedBluetoothDeviceFindDevice == null) {
                Log.w("BluetoothEventManager", "Got bonding state changed for " + bluetoothDevice + ", but we have no record of that device.");
                cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.addDevice(bluetoothDevice);
                if (cachedBluetoothDeviceFindDevice == null) {
                    return;
                }
            }
            if (intExtra == 12) {
                CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.this$0.mDeviceManager;
                synchronized (cachedBluetoothDeviceManager) {
                    String identityAddress = bluetoothDevice.getIdentityAddress();
                    if (identityAddress != null && !identityAddress.equals(bluetoothDevice.getAddress())) {
                        List<CachedBluetoothDevice> list = cachedBluetoothDeviceManager.mCachedDevices;
                        CachedBluetoothDeviceManager$$ExternalSyntheticLambda3 cachedBluetoothDeviceManager$$ExternalSyntheticLambda3 = new CachedBluetoothDeviceManager$$ExternalSyntheticLambda3();
                        cachedBluetoothDeviceManager$$ExternalSyntheticLambda3.f$0 = identityAddress;
                        VarHandle.storeStoreFence();
                        list.removeIf(cachedBluetoothDeviceManager$$ExternalSyntheticLambda3);
                    }
                }
            }
            Iterator it = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
            while (it.hasNext()) {
                ((BluetoothCallback) it.next()).onDeviceBondStateChanged(cachedBluetoothDeviceFindDevice, intExtra);
            }
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", Integer.MIN_VALUE);
            int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_CONTEXT", Integer.MIN_VALUE);
            boolean z = true;
            if (this.this$0.mIsInterceptBluetoothConnect) {
                Log.e("BluetoothEventManager", "intercept onBondingStateChanged");
            } else {
                if (intExtra == 10) {
                    synchronized (cachedBluetoothDeviceFindDevice.mProfileLock) {
                        ((CopyOnWriteArrayList) cachedBluetoothDeviceFindDevice.mProfiles).clear();
                    }
                    cachedBluetoothDeviceFindDevice.mDevice.setPhonebookAccessPermission(0);
                    cachedBluetoothDeviceFindDevice.mDevice.setMessageAccessPermission(0);
                    cachedBluetoothDeviceFindDevice.mDevice.setSimAccessPermission(0);
                    cachedBluetoothDeviceFindDevice.mBondTimestamp = null;
                    if (intExtra2 == 11 && intExtra3 != 2) {
                        cachedBluetoothDeviceFindDevice.mBondFailureTimeMillis = SystemClock.elapsedRealtime();
                        Log.d("CachedBluetoothDevice", "Detect bonding failure for device " + cachedBluetoothDeviceFindDevice.getAddress() + " at " + cachedBluetoothDeviceFindDevice.mBondFailureTimeMillis);
                        ScheduledFuture scheduledFuture = cachedBluetoothDeviceFindDevice.mBluetoothFailureFuture;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledExecutorService scheduledExecutorService = cachedBluetoothDeviceFindDevice.mBluetoothFailureTimerScheduler;
                        CachedBluetoothDevice$$ExternalSyntheticLambda13 cachedBluetoothDevice$$ExternalSyntheticLambda13 = new CachedBluetoothDevice$$ExternalSyntheticLambda13(1);
                        cachedBluetoothDevice$$ExternalSyntheticLambda13.f$0 = cachedBluetoothDeviceFindDevice;
                        VarHandle.storeStoreFence();
                        cachedBluetoothDeviceFindDevice.mBluetoothFailureFuture = scheduledExecutorService.schedule(cachedBluetoothDevice$$ExternalSyntheticLambda13, 60000L, TimeUnit.MILLISECONDS);
                    }
                }
                if (intExtra == 12) {
                    cachedBluetoothDeviceFindDevice.mBondTimestamp = new Timestamp(System.currentTimeMillis());
                    boolean zIsBondingInitiatedLocally = cachedBluetoothDeviceFindDevice.mDevice.isBondingInitiatedLocally();
                    BluetoothUtils$$ExternalSyntheticOutline0.m("onBondingStateChanged isBondingInitiated = ", "CachedBluetoothDevice", zIsBondingInitiatedLocally);
                    if (zIsBondingInitiatedLocally) {
                        cachedBluetoothDeviceFindDevice.mConnectAttempted = SystemClock.elapsedRealtime();
                        cachedBluetoothDeviceFindDevice.connect$1();
                    }
                    HearingDeviceStatsLogUtils.sJustBondedDeviceAddressSet.add(cachedBluetoothDeviceFindDevice.getAddress());
                    cachedBluetoothDeviceFindDevice.mBondFailureTimeMillis = -1L;
                    Log.d("CachedBluetoothDevice", "Bond success for device " + cachedBluetoothDeviceFindDevice.getAddress());
                    ScheduledFuture scheduledFuture2 = cachedBluetoothDeviceFindDevice.mBluetoothFailureFuture;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                }
                cachedBluetoothDeviceFindDevice.refresh();
            }
            if (intExtra == 10) {
                if (BluetoothEventManager.DEBUG) {
                    Log.d("BluetoothEventManager", "BondStateChangedHandler: cachedDevice.getGroupId() = " + cachedBluetoothDeviceFindDevice.getGroupId() + ", cachedDevice.getHiSyncId()= " + cachedBluetoothDeviceFindDevice.getHiSyncId());
                }
                if (cachedBluetoothDeviceFindDevice.getGroupId() != -1 || cachedBluetoothDeviceFindDevice.getHiSyncId() != 0) {
                    Log.d("BluetoothEventManager", "BondStateChangedHandler: Start onDeviceUnpaired");
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager2 = this.this$0.mDeviceManager;
                    synchronized (cachedBluetoothDeviceManager2) {
                        try {
                            cachedBluetoothDeviceManager2.mHearingAidDeviceManager.clearLocalDataIfNeeded(cachedBluetoothDeviceFindDevice);
                            cachedBluetoothDeviceFindDevice.setGroupId(-1);
                            CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice = cachedBluetoothDeviceManager2.mCsipDeviceManager.findMainDevice(cachedBluetoothDeviceFindDevice);
                            HashSet hashSet = new HashSet(cachedBluetoothDeviceFindDevice.getMemberDevice());
                            if (!hashSet.isEmpty()) {
                                Iterator it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) it2.next();
                                    cachedBluetoothDevice.unpair();
                                    cachedBluetoothDevice.setGroupId(-1);
                                    cachedBluetoothDevice.release();
                                    ((ConcurrentHashMap.KeySetView) cachedBluetoothDeviceFindDevice.mMemberDevices).remove(cachedBluetoothDevice);
                                }
                            } else if (cachedBluetoothDeviceFindMainDevice != null) {
                                cachedBluetoothDeviceFindMainDevice.unpair();
                            }
                            CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice2 = cachedBluetoothDeviceManager2.mHearingAidDeviceManager.findMainDevice(cachedBluetoothDeviceFindDevice);
                            CachedBluetoothDevice subDevice = cachedBluetoothDeviceFindDevice.getSubDevice();
                            if (subDevice != null) {
                                subDevice.unpair();
                                cachedBluetoothDeviceFindDevice.setSubDevice(null);
                            } else if (cachedBluetoothDeviceFindMainDevice2 != null) {
                                cachedBluetoothDeviceFindMainDevice2.unpair();
                                cachedBluetoothDeviceFindMainDevice2.setSubDevice(null);
                            }
                            if (cachedBluetoothDeviceFindDevice.mHearingAidInfo == null) {
                                z = false;
                            }
                            if (z) {
                                cachedBluetoothDeviceManager2.mHearingAidDeviceManager.notifyDevicesConnectionStatusChanged();
                            }
                        } finally {
                        }
                    }
                }
                List list2 = BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET;
                if (Settings.Secure.getInt(context.getContentResolver(), "cs_bt_diagnostics_enabled", -1) > 0) {
                    return;
                }
                int intExtra4 = intent.getIntExtra("android.bluetooth.device.extra.REASON", Integer.MIN_VALUE);
                String name = cachedBluetoothDeviceFindDevice.getName();
                if (BluetoothEventManager.DEBUG) {
                    Log.d("BluetoothEventManager", "showUnbondMessage() name : " + name + ", reason : " + intExtra4);
                }
                switch (intExtra4) {
                    case 1:
                        i = R.string.bluetooth_pairing_pin_error_message;
                        break;
                    case 2:
                        i = R.string.bluetooth_pairing_rejected_error_message;
                        break;
                    case 3:
                    default:
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(intExtra4, "showUnbondMessage: Not displaying any message for reason: ", "BluetoothEventManager");
                        return;
                    case 4:
                        i = R.string.bluetooth_pairing_device_down_error_message;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        i = R.string.bluetooth_pairing_error_message;
                        break;
                }
                BluetoothUtils.ErrorListener errorListener = BluetoothUtils.sErrorListener;
                if (errorListener != null) {
                    ((KeyboardUI.BluetoothErrorListener) errorListener).this$0.mHandler.obtainMessage(11, i, 0, new Pair(context, name)).sendToTarget();
                }
            }
        }

        @Override // com.android.settingslib.bluetooth.BluetoothEventManager.Handler
        public final void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            int i;
            int i2 = 2;
            switch (this.$r8$classId) {
                case 0:
                    short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", Short.MIN_VALUE);
                    intent.getStringExtra("android.bluetooth.device.extra.NAME");
                    boolean booleanExtra = intent.getBooleanExtra("android.bluetooth.extra.IS_COORDINATED_SET_MEMBER", false);
                    BluetoothEventManager bluetoothEventManager = this.this$0;
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager = bluetoothEventManager.mDeviceManager;
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice == null) {
                        cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.addDevice(bluetoothDevice);
                        if (cachedBluetoothDeviceFindDevice == null) {
                            return;
                        }
                        Log.d("BluetoothEventManager", "DeviceFoundHandler created new CachedBluetoothDevice " + cachedBluetoothDeviceFindDevice.getDevice().getAnonymizedAddress());
                    } else {
                        try {
                            if (cachedBluetoothDeviceFindDevice.getBondState() == 12 && !cachedBluetoothDeviceFindDevice.getDevice().isConnected()) {
                                bluetoothEventManager.dispatchDeviceAdded(cachedBluetoothDeviceFindDevice);
                            }
                        } catch (SecurityException e) {
                            Log.e("BluetoothEventManager", "SecurityException accessing bond state " + e);
                        }
                    }
                    cachedBluetoothDeviceFindDevice.setRssi(shortExtra);
                    cachedBluetoothDeviceFindDevice.setJustDiscovered(true);
                    cachedBluetoothDeviceFindDevice.setIsCoordinatedSetMember(booleanExtra);
                    return;
                case 1:
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                    this.this$0.mLocalAdapter.setBluetoothStateInt(intExtra);
                    Iterator it = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
                    while (it.hasNext()) {
                        ((BluetoothCallback) it.next()).onBluetoothStateChanged(intExtra);
                    }
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager2 = this.this$0.mDeviceManager;
                    synchronized (cachedBluetoothDeviceManager2) {
                        if (intExtra == 13) {
                            try {
                                for (int size = cachedBluetoothDeviceManager2.mCachedDevices.size() - 1; size >= 0; size--) {
                                    CachedBluetoothDevice cachedBluetoothDevice = cachedBluetoothDeviceManager2.mCachedDevices.get(size);
                                    HashSet hashSet = new HashSet(cachedBluetoothDevice.getMemberDevice());
                                    if (hashSet.isEmpty()) {
                                        CachedBluetoothDevice subDevice = cachedBluetoothDevice.getSubDevice();
                                        if (subDevice != null && subDevice.getBondState() != 12) {
                                            cachedBluetoothDevice.setSubDevice(null);
                                        }
                                    } else {
                                        hashSet.removeIf(new CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(i2));
                                    }
                                    if (cachedBluetoothDevice.getBondState() != 12) {
                                        cachedBluetoothDevice.setJustDiscovered(false);
                                        cachedBluetoothDevice.release();
                                        cachedBluetoothDeviceManager2.mCachedDevices.remove(size);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                case 2:
                    onReceive$com$android$settingslib$bluetooth$BluetoothEventManager$BondStateChangedHandler(context, intent, bluetoothDevice);
                    return;
                case 3:
                    BluetoothEventManager bluetoothEventManager2 = this.this$0;
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager3 = bluetoothEventManager2.mDeviceManager;
                    if (bluetoothDevice == null) {
                        Log.w("BluetoothEventManager", "AclStateChangedHandler: device is null");
                        return;
                    }
                    String action = intent.getAction();
                    if (action == null) {
                        Log.w("BluetoothEventManager", "AclStateChangedHandler: action is null");
                        return;
                    }
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice2 = cachedBluetoothDeviceManager3.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice2 == null) {
                        cachedBluetoothDeviceFindDevice2 = cachedBluetoothDeviceManager3.addDevice(bluetoothDevice);
                        if (cachedBluetoothDeviceFindDevice2 == null) {
                            Log.w("BluetoothEventManager", "AclStateChangedHandler: addDevice returned null");
                            return;
                        }
                        Log.d("BluetoothEventManager", "AclStateChangedHandler created new CachedBluetoothDevice " + bluetoothDevice.getAnonymizedAddress());
                    }
                    if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                        i = 2;
                    } else {
                        if (!action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                            Log.w("BluetoothEventManager", "ActiveDeviceChangedHandler: unknown action ".concat(action));
                            return;
                        }
                        i = 0;
                    }
                    int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.TRANSPORT", 1);
                    StringBuilder sb = new StringBuilder("onAclStateChanged: device ");
                    sb.append(cachedBluetoothDeviceFindDevice2.mDevice.getAnonymizedAddress());
                    sb.append(", state ");
                    sb.append(i);
                    sb.append(", transport ");
                    Fragment$5$$ExternalSyntheticOutline0.m(intExtra2, "CachedBluetoothDevice", sb);
                    boolean z = i == 2;
                    if (z) {
                        cachedBluetoothDeviceFindDevice2.mLastManualDisconnectElapsed = -1L;
                    }
                    boolean zIsBondingInitiatedLocally = cachedBluetoothDeviceFindDevice2.mDevice.isBondingInitiatedLocally();
                    if (z && zIsBondingInitiatedLocally && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr) {
                        cachedBluetoothDeviceFindDevice2.mConnectAttempted = SystemClock.elapsedRealtime();
                        StringBuilder sb2 = new StringBuilder("onAclStateChanged: device ");
                        sb2.append(cachedBluetoothDeviceFindDevice2.mDevice.getAnonymizedAddress());
                        sb2.append(", connect time is updated: ");
                        sb2.append(cachedBluetoothDeviceFindDevice2.mConnectAttempted);
                        sb2.append(", le connection status: ");
                        sb2.append(cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe);
                        sb2.append(", br/edr connection status: ");
                        ChildHelper$$ExternalSyntheticOutline0.m("CachedBluetoothDevice", sb2, cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr);
                    }
                    if (intExtra2 == 2) {
                        cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe = z;
                    } else {
                        cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr = z;
                    }
                    if (!z && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedLe && !cachedBluetoothDeviceFindDevice2.mIsAclConnectedBrEdr) {
                        cachedBluetoothDeviceFindDevice2.mConnectAttempted = -1L;
                        Log.d("CachedBluetoothDevice", "onAclStateChanged: device " + cachedBluetoothDeviceFindDevice2.mDevice.getAnonymizedAddress() + ", connect time is reset");
                    }
                    Iterator it2 = ((CopyOnWriteArrayList) bluetoothEventManager2.mCallbacks).iterator();
                    while (it2.hasNext()) {
                        ((BluetoothCallback) it2.next()).onAclConnectionStateChanged(cachedBluetoothDeviceFindDevice2, i);
                    }
                    return;
                case 4:
                    BluetoothEventManager bluetoothEventManager3 = this.this$0;
                    String action2 = intent.getAction();
                    if (action2 == null) {
                        Log.w("BluetoothEventManager", "ActiveDeviceChangedHandler: action is null");
                        return;
                    }
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice3 = bluetoothEventManager3.mDeviceManager.findDevice(bluetoothDevice);
                    if (!action2.equals("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED")) {
                        if (action2.equals("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED")) {
                            i2 = 1;
                        } else if (action2.equals("android.bluetooth.hearingaid.profile.action.ACTIVE_DEVICE_CHANGED")) {
                            i2 = 21;
                        } else {
                            if (!action2.equals("android.bluetooth.action.LE_AUDIO_ACTIVE_DEVICE_CHANGED")) {
                                Log.w("BluetoothEventManager", "ActiveDeviceChangedHandler: unknown action ".concat(action2));
                                return;
                            }
                            i2 = 22;
                        }
                    }
                    bluetoothEventManager3.dispatchActiveDeviceChanged(cachedBluetoothDeviceFindDevice3, i2);
                    return;
                case 5:
                    if (intent.getAction() == null) {
                        Log.w("BluetoothEventManager", "AudioModeChangedHandler() action is null");
                        return;
                    }
                    BluetoothEventManager bluetoothEventManager4 = this.this$0;
                    Iterator<CachedBluetoothDevice> it3 = bluetoothEventManager4.mDeviceManager.getCachedDevicesCopy().iterator();
                    while (it3.hasNext()) {
                        it3.next().dispatchAttributesChanged();
                    }
                    Iterator it4 = ((CopyOnWriteArrayList) bluetoothEventManager4.mCallbacks).iterator();
                    while (it4.hasNext()) {
                        ((BluetoothCallback) it4.next()).onAudioModeChanged();
                    }
                    return;
                case 6:
                    if (intent.getAction() == null) {
                        Log.w("BluetoothEventManager", "AutoOnStateChangedHandler() action is null");
                        return;
                    }
                    int intExtra3 = intent.getIntExtra("android.bluetooth.extra.AUTO_ON_STATE", Integer.MIN_VALUE);
                    Iterator it5 = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
                    while (it5.hasNext()) {
                        ((BluetoothCallback) it5.next()).onAutoOnStateChanged(intExtra3);
                    }
                    return;
                case 7:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice4 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice4 != null) {
                        cachedBluetoothDeviceFindDevice4.refresh();
                        return;
                    }
                    return;
                case 8:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice5 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice5 != null) {
                        cachedBluetoothDeviceFindDevice5.refresh();
                        return;
                    }
                    return;
                case 9:
                    BluetoothEventManager bluetoothEventManager5 = this.this$0;
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice6 = bluetoothEventManager5.mDeviceManager.findDevice(bluetoothDevice);
                    int intExtra4 = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", Integer.MIN_VALUE);
                    Iterator it6 = ((CopyOnWriteArrayList) bluetoothEventManager5.mCallbacks).iterator();
                    while (it6.hasNext()) {
                        ((BluetoothCallback) it6.next()).onConnectionStateChanged(cachedBluetoothDeviceFindDevice6, intExtra4);
                    }
                    return;
                case 10:
                    BluetoothEventManager bluetoothEventManager6 = this.this$0;
                    CachedBluetoothDeviceManager cachedBluetoothDeviceManager4 = bluetoothEventManager6.mDeviceManager;
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice7 = cachedBluetoothDeviceManager4.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice7 != null) {
                        cachedBluetoothDeviceManager4.getClass();
                        Log.d("CachedBluetoothDevice", "Device name: " + cachedBluetoothDeviceFindDevice7.getName());
                        cachedBluetoothDeviceFindDevice7.dispatchAttributesChanged();
                        Iterator it7 = ((CopyOnWriteArrayList) bluetoothEventManager6.mCallbacks).iterator();
                        while (it7.hasNext()) {
                            ((BluetoothCallback) it7.next()).getClass();
                        }
                        return;
                    }
                    return;
                default:
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice8 = this.this$0.mDeviceManager.findDevice(bluetoothDevice);
                    if (cachedBluetoothDeviceFindDevice8 != null) {
                        cachedBluetoothDeviceFindDevice8.updateProfiles();
                        ParcelUuid[] uuids = cachedBluetoothDeviceFindDevice8.mDevice.getUuids();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        long j = 60000;
                        if (!ArrayUtils.contains(uuids, BluetoothUuid.HOGP) && !ArrayUtils.contains(uuids, CachedBluetoothDevice.ANDROID_HEADTRACKER_UUID)) {
                            if (ArrayUtils.contains(uuids, BluetoothUuid.HEARING_AID)) {
                                j = 45000;
                            } else if (!ArrayUtils.contains(uuids, BluetoothUuid.LE_AUDIO)) {
                                j = 35000;
                            }
                        }
                        long j2 = cachedBluetoothDeviceFindDevice8.mConnectAttempted;
                        if (j2 == -1) {
                            j2 = 0;
                        }
                        Log.d("CachedBluetoothDevice", "onUuidChanged: Time since last connect/manual disconnect=" + (jElapsedRealtime - j2) + ", last connect attempt: " + cachedBluetoothDeviceFindDevice8.mConnectAttempted + ", device: " + cachedBluetoothDeviceFindDevice8.mDevice.getAnonymizedAddress());
                        long j3 = cachedBluetoothDeviceFindDevice8.mLastManualDisconnectElapsed;
                        if (j3 == -1 || jElapsedRealtime - j3 >= 10000) {
                            long j4 = cachedBluetoothDeviceFindDevice8.mConnectAttempted;
                            if (j4 != -1 && j4 + j > jElapsedRealtime) {
                                Log.d("CachedBluetoothDevice", "onUuidChanged: triggering connectDevice");
                                cachedBluetoothDeviceFindDevice8.connectDevice();
                            }
                        } else {
                            Log.d("CachedBluetoothDevice", "onUuidChanged: skip auto connect due to manual disconnect cooldown, elapsed=" + (jElapsedRealtime - cachedBluetoothDeviceFindDevice8.mLastManualDisconnectElapsed));
                        }
                        cachedBluetoothDeviceFindDevice8.dispatchAttributesChanged();
                        return;
                    }
                    return;
            }
        }

        public /* synthetic */ DeviceFoundHandler(int i) {
            this.$r8$classId = i;
        }
    }
}
