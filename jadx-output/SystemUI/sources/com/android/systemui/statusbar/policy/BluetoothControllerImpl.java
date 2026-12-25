package com.android.systemui.statusbar.policy;

import android.annotation.Nullable;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.ArraySet;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.systemui.bluetooth.BluetoothLogger;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepository;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BluetoothControllerImpl implements BluetoothController, BluetoothCallback, CachedBluetoothDevice.Callback, LocalBluetoothProfileManager.ServiceListener {
    public final BluetoothAdapter mAdapter;
    public boolean mAudioProfileOnly;
    public final Executor mBackgroundExecutor;
    public final BluetoothRepository mBluetoothRepository;
    public final int mCurrentUser;
    public boolean mEnabled;
    public final H mHandler;
    public boolean mIsActive;
    public long mLastUpdateTime;
    public final LocalBluetoothManager mLocalBluetoothManager;
    public final BluetoothLogger mLogger;
    public int mState;
    public final UserManager mUserManager;
    public final List mConnectedDevices = new ArrayList();
    public int mConnectionState = 0;
    public final HashMap mBondCachedDevices = new HashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class H extends Handler {
        public final ArrayList mCallbacks;

        public H(Looper looper) {
            super(looper);
            this.mCallbacks = new ArrayList();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            BluetoothControllerImpl bluetoothControllerImpl = BluetoothControllerImpl.this;
            H h = bluetoothControllerImpl.mHandler;
            int i = message.what;
            int i2 = 0;
            if (i == 1) {
                if (SystemClock.uptimeMillis() - bluetoothControllerImpl.mLastUpdateTime < 400) {
                    h.removeMessages(1);
                    h.sendMessageAtTime(h.obtainMessage(1), bluetoothControllerImpl.mLastUpdateTime + 400);
                    return;
                }
                bluetoothControllerImpl.mLastUpdateTime = SystemClock.uptimeMillis();
                ArrayList arrayList = this.mCallbacks;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((BluetoothController.Callback) obj).onBluetoothDevicesChanged();
                }
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    this.mCallbacks.add((BluetoothController.Callback) message.obj);
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    this.mCallbacks.remove((BluetoothController.Callback) message.obj);
                    return;
                }
            }
            ArrayList arrayList2 = this.mCallbacks;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((BluetoothController.Callback) obj2).onBluetoothStateChange(bluetoothControllerImpl.mEnabled);
            }
        }
    }

    public BluetoothControllerImpl(Context context, UserTracker userTracker, DumpManager dumpManager, BluetoothLogger bluetoothLogger, BluetoothRepository bluetoothRepository, Executor executor, Looper looper, @Nullable LocalBluetoothManager localBluetoothManager, @Nullable BluetoothAdapter bluetoothAdapter) {
        this.mLogger = bluetoothLogger;
        this.mBluetoothRepository = bluetoothRepository;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mHandler = new H(looper);
        this.mBackgroundExecutor = executor;
        if (localBluetoothManager != null) {
            localBluetoothManager.getEventManager().registerCallback(this);
            ((CopyOnWriteArrayList) localBluetoothManager.getProfileManager().mServiceListeners).add(this);
            onBluetoothStateChanged(localBluetoothManager.getBluetoothAdapter().getBluetoothState());
        }
        this.mUserManager = (UserManager) context.getSystemService("user");
        this.mCurrentUser = userTracker.getUserId();
        dumpManager.registerDumpable("BluetoothController", this);
        this.mAdapter = bluetoothAdapter;
    }

    public static String connectionStateToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? ActionsConstraints$$ExternalSyntheticOutline0.m(i, "UNKNOWN(", ")") : "DISCONNECTING" : "CONNECTED" : "CONNECTING" : "DISCONNECTED";
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        H h = this.mHandler;
        h.obtainMessage(3, (BluetoothController.Callback) obj).sendToTarget();
        h.sendEmptyMessage(2);
    }

    public final boolean canConfigBluetooth() {
        UserManager userManager = this.mUserManager;
        int i = this.mCurrentUser;
        return (userManager.hasUserRestriction("no_config_bluetooth", UserHandle.of(i)) || this.mUserManager.hasUserRestriction("no_bluetooth", UserHandle.of(i))) ? false : true;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("BluetoothController state:");
        printWriter.print("  mLocalBluetoothManager=");
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        printWriter.println(localBluetoothManager);
        if (localBluetoothManager == null) {
            return;
        }
        printWriter.print("  mEnabled=");
        printWriter.println(this.mEnabled);
        printWriter.print("  mConnectionState=");
        printWriter.println(connectionStateToString(this.mConnectionState));
        printWriter.print("  mAudioProfileOnly=");
        printWriter.println(this.mAudioProfileOnly);
        printWriter.print("  mIsActive=");
        printWriter.println(this.mIsActive);
        printWriter.print("  mConnectedDevices=");
        printWriter.println(getConnectedDevices());
        printWriter.print("  mCallbacks.size=");
        printWriter.println(this.mHandler.mCallbacks.size());
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController
    public int getBluetoothState() {
        return this.mState;
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController
    public String getConnectedDeviceName() {
        CachedBluetoothDevice cachedBluetoothDevice;
        synchronized (this.mConnectedDevices) {
            try {
                cachedBluetoothDevice = ((ArrayList) this.mConnectedDevices).size() == 1 ? (CachedBluetoothDevice) ((ArrayList) this.mConnectedDevices).get(0) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cachedBluetoothDevice != null) {
            return cachedBluetoothDevice.getName();
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController
    public List<CachedBluetoothDevice> getConnectedDevices() {
        ArrayList arrayList;
        synchronized (this.mConnectedDevices) {
            arrayList = new ArrayList(this.mConnectedDevices);
        }
        return arrayList;
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController
    public Collection<CachedBluetoothDevice> getDevices() {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        return localBluetoothManager != null ? localBluetoothManager.getCachedDeviceManager().getCachedDevicesCopy() : Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAclConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        this.mLogger.logAclConnectionStateChanged(LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()), connectionStateToString(i));
        LogUtil.i(LogUtil.TAG_QS, "BluetoothController", "onAclConnectionStateChanged: state=" + i + " address=" + LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()));
        if (!isMainThread()) {
            if (i == 0 || i == 2) {
                updateBondDevice(cachedBluetoothDevice);
            }
            updateConnected();
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda8 bluetoothControllerImpl$$ExternalSyntheticLambda8 = new BluetoothControllerImpl$$ExternalSyntheticLambda8(0);
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$0 = this;
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$1 = cachedBluetoothDevice;
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$2 = i;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda8);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        this.mLogger.logActiveDeviceChanged(LogUtil.getLogSafeMessage(cachedBluetoothDevice == null ? null : cachedBluetoothDevice.getAddress()), i);
        LogUtil.i(LogUtil.TAG_QS, "BluetoothController", "ActiveDeviceChanged and profileId=" + i);
        if (!isMainThread()) {
            updateActive();
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(0);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onBluetoothStateChanged(int i) {
        if (this.mAdapter != null && i == 12) {
            HashMap map = new HashMap();
            Set<BluetoothDevice> bondedDevices = this.mAdapter.getBondedDevices();
            if (bondedDevices != null) {
                Iterator<BluetoothDevice> it = bondedDevices.iterator();
                while (it.hasNext()) {
                    map.put(it.next(), -1);
                }
            }
            synchronized (this.mBondCachedDevices) {
                this.mBondCachedDevices.clear();
                this.mBondCachedDevices.putAll(map);
            }
        }
        if (i == 13 || i == 10) {
            synchronized (this.mBondCachedDevices) {
                this.mBondCachedDevices.clear();
            }
        }
        this.mLogger.logStateChange(BluetoothAdapter.nameForState(i));
        LogUtil.i(LogUtil.TAG_STATUSBAR, "BluetoothController", "onBluetoothStateChanged bluetoothState=" + i);
        this.mEnabled = i == 12 || i == 11;
        this.mState = i;
        if (!isMainThread()) {
            updateConnected();
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(3);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        this.mLogger.logDeviceConnectionStateChanged(LogUtil.getLogSafeMessage(cachedBluetoothDevice == null ? null : cachedBluetoothDevice.getAddress()), connectionStateToString(i));
        if (!isMainThread()) {
            updateConnected();
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(6);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onDeviceAdded(CachedBluetoothDevice cachedBluetoothDevice) {
        this.mLogger.logDeviceAdded(LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()));
        if (!isMainThread()) {
            ((CopyOnWriteArrayList) cachedBluetoothDevice.mCallbacks).add(this);
            cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
            updateConnected();
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda1 bluetoothControllerImpl$$ExternalSyntheticLambda1 = new BluetoothControllerImpl$$ExternalSyntheticLambda1();
        bluetoothControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        bluetoothControllerImpl$$ExternalSyntheticLambda1.f$1 = cachedBluetoothDevice;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        this.mLogger.logDeviceAttributesChanged();
        if (!isMainThread()) {
            updateConnected();
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(2);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void onDeviceBondState(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        HashMap map = this.mBondCachedDevices;
        if (i == 12) {
            synchronized (map) {
                this.mBondCachedDevices.put(cachedBluetoothDevice.getDevice(), 1);
            }
        } else {
            synchronized (map) {
                this.mBondCachedDevices.remove(cachedBluetoothDevice.getDevice());
            }
        }
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onDeviceBondStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        this.mLogger.logBondStateChange(LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()), i);
        if (!isMainThread()) {
            onDeviceBondState(cachedBluetoothDevice, i);
            updateConnected();
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda8 bluetoothControllerImpl$$ExternalSyntheticLambda8 = new BluetoothControllerImpl$$ExternalSyntheticLambda8(2);
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$0 = this;
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$1 = cachedBluetoothDevice;
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$2 = i;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda8);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onDeviceDeleted(CachedBluetoothDevice cachedBluetoothDevice) {
        this.mLogger.logDeviceDeleted(LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()));
        if (!isMainThread()) {
            updateConnected();
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(4);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        this.mLogger.logProfileConnectionStateChanged(LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()), connectionStateToString(i), i2);
        StringBuilder sb = new StringBuilder("onProfileConnectionStateChanged: state=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, " bluetoothProfile=", " address=", sb);
        sb.append(LogUtil.getLogSafeMessage(cachedBluetoothDevice.getAddress()));
        LogUtil.i(LogUtil.TAG_QS, "BluetoothController", sb.toString());
        if (!isMainThread()) {
            if (i == 0 || i == 2) {
                updateBondDevice(cachedBluetoothDevice);
            }
            updateConnected();
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda8 bluetoothControllerImpl$$ExternalSyntheticLambda8 = new BluetoothControllerImpl$$ExternalSyntheticLambda8(1);
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$0 = this;
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$1 = cachedBluetoothDevice;
        bluetoothControllerImpl$$ExternalSyntheticLambda8.f$2 = i;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda8);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        if (!isMainThread()) {
            updateConnected();
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        Executor executor = this.mBackgroundExecutor;
        BluetoothControllerImpl$$ExternalSyntheticLambda0 bluetoothControllerImpl$$ExternalSyntheticLambda0 = new BluetoothControllerImpl$$ExternalSyntheticLambda0(5);
        bluetoothControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bluetoothControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mHandler.obtainMessage(4, (BluetoothController.Callback) obj).sendToTarget();
    }

    @Override // com.android.systemui.statusbar.policy.BluetoothController
    public void setBluetoothEnabled(boolean z) {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager != null) {
            localBluetoothManager.getBluetoothAdapter().setBluetoothEnabled(z);
        }
        this.mLastUpdateTime = 0L;
    }

    public final void updateActive() {
        this.mLogger.logUpdatingActive();
        boolean z = false;
        for (CachedBluetoothDevice cachedBluetoothDevice : getDevices()) {
            boolean z2 = true;
            if (!cachedBluetoothDevice.isActiveDevice(1) && !cachedBluetoothDevice.isActiveDevice(2) && !cachedBluetoothDevice.isActiveDevice(21) && !cachedBluetoothDevice.isActiveDevice(22)) {
                z2 = false;
            }
            z |= z2;
        }
        if (this.mIsActive != z) {
            this.mIsActive = z;
            this.mHandler.sendEmptyMessage(2);
        }
    }

    public final void updateBondDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        synchronized (this.mBondCachedDevices) {
            try {
                if (((Integer) this.mBondCachedDevices.get(cachedBluetoothDevice.getDevice())) != null) {
                    this.mBondCachedDevices.put(cachedBluetoothDevice.getDevice(), -1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateConnected() {
        this.mLogger.logUpdatingConnected();
        ArraySet arraySet = new ArraySet();
        synchronized (this.mBondCachedDevices) {
            try {
                for (Map.Entry entry : this.mBondCachedDevices.entrySet()) {
                    if (((Integer) entry.getValue()).intValue() == -1) {
                        this.mBondCachedDevices.put((BluetoothDevice) entry.getKey(), Integer.valueOf(((BluetoothDevice) entry.getKey()).isConnected() ? 1 : 0));
                    }
                    if (((Integer) entry.getValue()).intValue() == 1) {
                        arraySet.add((BluetoothDevice) entry.getKey());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        BluetoothRepository bluetoothRepository = this.mBluetoothRepository;
        Collection<? extends CachedBluetoothDevice> devices = getDevices();
        BluetoothControllerImpl$$ExternalSyntheticLambda6 bluetoothControllerImpl$$ExternalSyntheticLambda6 = new BluetoothControllerImpl$$ExternalSyntheticLambda6();
        bluetoothControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        bluetoothRepository.fetchConnectionStatusInBackground(devices, arraySet, bluetoothControllerImpl$$ExternalSyntheticLambda6);
    }
}
