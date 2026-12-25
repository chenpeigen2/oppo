package com.android.systemui.keyboard;

import android.R;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.DialogInterface;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.Toast;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDeviceManager;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.settings.SecureSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class KeyboardUI implements CoreStartable, InputManager.OnTabletModeChangedListener {
    public final BluetoothDialogDelegate mBluetoothDialogDelegate;
    public final Provider mBluetoothManagerProvider;
    public boolean mBootCompleted;
    public long mBootCompletedTime;
    public CachedBluetoothDeviceManager mCachedDeviceManager;
    public volatile Context mContext;
    public SystemUIDialog mDialog;
    public boolean mEnabled;
    public volatile KeyboardHandler mHandler;
    public String mKeyboardName;
    public LocalBluetoothAdapter mLocalBluetoothAdapter;
    public KeyboardScanCallback mScanCallback;
    public final SecureSettings mSecureSettings;
    public int mState;
    public volatile KeyboardHandler mUIHandler;
    public int mInTabletMode = -1;
    public int mScanAttempt = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BluetoothCallbackHandler implements BluetoothCallback {
        public /* synthetic */ KeyboardUI this$0;

        @Override // com.android.settingslib.bluetooth.BluetoothCallback
        public final void onBluetoothStateChanged(int i) {
            this.this$0.mHandler.obtainMessage(4, i, 0).sendToTarget();
        }

        @Override // com.android.settingslib.bluetooth.BluetoothCallback
        public final void onDeviceBondStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
            this.this$0.mHandler.obtainMessage(5, i, 0, cachedBluetoothDevice).sendToTarget();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BluetoothDialogClickListener implements DialogInterface.OnClickListener {
        public /* synthetic */ KeyboardUI this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            this.this$0.mHandler.obtainMessage(3, -1 == i ? 1 : 0, 0).sendToTarget();
            this.this$0.mDialog = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BluetoothDialogDismissListener implements DialogInterface.OnDismissListener {
        public /* synthetic */ KeyboardUI this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.mDialog = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class BluetoothErrorListener implements BluetoothUtils.ErrorListener {
        public /* synthetic */ KeyboardUI this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class KeyboardScanCallback extends ScanCallback {
        public KeyboardScanCallback() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public final void onBatchScanResults(List list) {
            Iterator it = list.iterator();
            BluetoothDevice device = null;
            int rssi = Integer.MIN_VALUE;
            while (it.hasNext()) {
                ScanResult scanResult = (ScanResult) it.next();
                if ((scanResult.getScanRecord().getAdvertiseFlags() & 3) != 0 && scanResult.getRssi() > rssi) {
                    device = scanResult.getDevice();
                    rssi = scanResult.getRssi();
                }
            }
            if (device != null) {
                KeyboardUI.this.mHandler.obtainMessage(6, device).sendToTarget();
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public final void onScanFailed(int i) {
            KeyboardUI.this.mHandler.obtainMessage(7).sendToTarget();
        }

        @Override // android.bluetooth.le.ScanCallback
        public final void onScanResult(int i, ScanResult scanResult) {
            if ((scanResult.getScanRecord().getAdvertiseFlags() & 3) != 0) {
                KeyboardUI.this.mHandler.obtainMessage(6, scanResult.getDevice()).sendToTarget();
            }
        }
    }

    public KeyboardUI(Context context, Provider provider, SecureSettings secureSettings, BluetoothDialogDelegate bluetoothDialogDelegate) {
        this.mContext = context;
        this.mBluetoothManagerProvider = provider;
        this.mSecureSettings = secureSettings;
        this.mBluetoothDialogDelegate = bluetoothDialogDelegate;
    }

    private CachedBluetoothDevice getDiscoveredKeyboard() {
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDeviceManager.getCachedDevicesCopy()) {
            if (cachedBluetoothDevice.getName().equals(this.mKeyboardName)) {
                return cachedBluetoothDevice;
            }
        }
        return null;
    }

    private CachedBluetoothDevice getPairedKeyboard() {
        for (BluetoothDevice bluetoothDevice : this.mLocalBluetoothAdapter.getBondedDevices()) {
            if (this.mKeyboardName.equals(bluetoothDevice.getName())) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = this.mCachedDeviceManager.findDevice(bluetoothDevice);
                return cachedBluetoothDeviceFindDevice == null ? this.mCachedDeviceManager.addDevice(bluetoothDevice) : cachedBluetoothDeviceFindDevice;
            }
        }
        return null;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String strM;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("KeyboardUI:", "  mEnabled=", printWriter), this.mEnabled, printWriter, "  mBootCompleted="), this.mEnabled, printWriter, "  mBootCompletedTime=");
        sbM.append(this.mBootCompletedTime);
        printWriter.println(sbM.toString());
        printWriter.println("  mKeyboardName=" + this.mKeyboardName);
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mInTabletMode="), this.mInTabletMode, printWriter);
        int i = this.mState;
        switch (i) {
            case -1:
                strM = "STATE_NOT_ENABLED";
                break;
            case 0:
            default:
                strM = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "STATE_UNKNOWN (", ")");
                break;
            case 1:
                strM = "STATE_WAITING_FOR_BOOT_COMPLETED";
                break;
            case 2:
                strM = "STATE_WAITING_FOR_TABLET_MODE_EXIT";
                break;
            case 3:
                strM = "STATE_WAITING_FOR_DEVICE_DISCOVERY";
                break;
            case 4:
                strM = "STATE_WAITING_FOR_BLUETOOTH";
                break;
            case 5:
                strM = "STATE_PAIRING";
                break;
            case 6:
                strM = "STATE_PAIRED";
                break;
            case 7:
                strM = "STATE_PAIRING_FAILED";
                break;
            case 8:
                strM = "STATE_USER_CANCELLED";
                break;
            case 9:
                strM = "STATE_DEVICE_NOT_FOUND";
                break;
        }
        printWriter.println("  mState=".concat(strM));
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        this.mHandler.sendEmptyMessage(1);
    }

    public final void onTabletModeChanged(long j, boolean z) {
        if ((!z || this.mInTabletMode == 1) && (z || this.mInTabletMode == 0)) {
            return;
        }
        this.mInTabletMode = z ? 1 : 0;
        processKeyboardState();
    }

    public final void processKeyboardState() {
        this.mHandler.removeMessages(2);
        if (!this.mEnabled) {
            this.mState = -1;
            return;
        }
        if (!this.mBootCompleted) {
            this.mState = 1;
            return;
        }
        if (this.mInTabletMode != 0) {
            int i = this.mState;
            if (i == 3) {
                stopScanning();
            } else if (i == 4) {
                this.mUIHandler.sendEmptyMessage(9);
            }
            this.mState = 2;
            return;
        }
        int state = this.mLocalBluetoothAdapter.getState();
        if ((state == 11 || state == 12) && this.mState == 4) {
            this.mUIHandler.sendEmptyMessage(9);
        }
        if (state == 11) {
            this.mState = 4;
            return;
        }
        if (state != 12) {
            this.mState = 4;
            if (this.mSecureSettings.getIntForUser("user_setup_complete", 0, -2) == 0) {
                this.mLocalBluetoothAdapter.mAdapter.enable();
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.mBootCompletedTime + 10000;
            if (j < jUptimeMillis) {
                this.mUIHandler.sendEmptyMessage(8);
                return;
            } else {
                this.mHandler.sendEmptyMessageAtTime(2, j);
                return;
            }
        }
        CachedBluetoothDevice pairedKeyboard = getPairedKeyboard();
        int i2 = this.mState;
        if (i2 == 2 || i2 == 4) {
            if (pairedKeyboard != null) {
                this.mState = 6;
                pairedKeyboard.connect$1();
                return;
            }
            this.mCachedDeviceManager.clearNonBondedDevices();
        }
        CachedBluetoothDevice discoveredKeyboard = getDiscoveredKeyboard();
        if (discoveredKeyboard != null) {
            this.mState = 5;
            discoveredKeyboard.startPairing();
            return;
        }
        this.mState = 3;
        BluetoothLeScanner bluetoothLeScanner = this.mLocalBluetoothAdapter.getBluetoothLeScanner();
        ScanFilter scanFilterBuild = new ScanFilter.Builder().setDeviceName(this.mKeyboardName).build();
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setCallbackType(1).setNumOfMatches(1).setScanMode(2).setReportDelay(0L).build();
        this.mScanCallback = new KeyboardScanCallback();
        bluetoothLeScanner.startScan(Arrays.asList(scanFilterBuild), scanSettingsBuild, this.mScanCallback);
        KeyboardHandler keyboardHandler = this.mHandler;
        int i3 = this.mScanAttempt + 1;
        this.mScanAttempt = i3;
        this.mHandler.sendMessageDelayed(keyboardHandler.obtainMessage(10, i3, 0), 30000L);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        HandlerThread handlerThread = new HandlerThread("Keyboard", 10);
        handlerThread.start();
        this.mHandler = new KeyboardHandler(handlerThread.getLooper());
        this.mHandler.sendEmptyMessage(0);
    }

    public final void stopScanning() {
        if (this.mScanCallback != null) {
            BluetoothLeScanner bluetoothLeScanner = this.mLocalBluetoothAdapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.mScanCallback);
            }
            this.mScanCallback = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyboardHandler extends Handler {
        public final /* synthetic */ int $r8$classId = 1;

        public KeyboardHandler() {
            super(Looper.getMainLooper(), null, true);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            LocalBluetoothManager localBluetoothManager;
            SystemUIDialog systemUIDialog;
            switch (this.$r8$classId) {
                case 0:
                    switch (message.what) {
                        case 0:
                            KeyboardUI keyboardUI = KeyboardUI.this;
                            Context context = keyboardUI.mContext;
                            String string = context.getString(R.string.date_picker_mode);
                            keyboardUI.mKeyboardName = string;
                            if (!TextUtils.isEmpty(string) && (localBluetoothManager = (LocalBluetoothManager) keyboardUI.mBluetoothManagerProvider.get()) != null) {
                                keyboardUI.mEnabled = true;
                                keyboardUI.mCachedDeviceManager = localBluetoothManager.getCachedDeviceManager();
                                keyboardUI.mLocalBluetoothAdapter = localBluetoothManager.getBluetoothAdapter();
                                localBluetoothManager.getProfileManager();
                                BluetoothEventManager eventManager = localBluetoothManager.getEventManager();
                                BluetoothCallbackHandler bluetoothCallbackHandler = new BluetoothCallbackHandler();
                                bluetoothCallbackHandler.this$0 = keyboardUI;
                                VarHandle.storeStoreFence();
                                eventManager.registerCallback(bluetoothCallbackHandler);
                                BluetoothErrorListener bluetoothErrorListener = new BluetoothErrorListener();
                                bluetoothErrorListener.this$0 = keyboardUI;
                                VarHandle.storeStoreFence();
                                BluetoothUtils.setErrorListener(bluetoothErrorListener);
                                InputManager inputManager = (InputManager) context.getSystemService(InputManager.class);
                                inputManager.registerOnTabletModeChangedListener(keyboardUI, keyboardUI.mHandler);
                                keyboardUI.mInTabletMode = inputManager.isInTabletMode();
                                keyboardUI.processKeyboardState();
                                keyboardUI.mUIHandler = keyboardUI.new KeyboardHandler();
                                break;
                            }
                            break;
                        case 1:
                            KeyboardUI keyboardUI2 = KeyboardUI.this;
                            keyboardUI2.mBootCompleted = true;
                            keyboardUI2.mBootCompletedTime = SystemClock.uptimeMillis();
                            if (keyboardUI2.mState == 1) {
                                keyboardUI2.processKeyboardState();
                                break;
                            }
                            break;
                        case 2:
                            KeyboardUI.this.processKeyboardState();
                            break;
                        case 3:
                            int i = message.arg1;
                            KeyboardUI keyboardUI3 = KeyboardUI.this;
                            if (i != 1) {
                                keyboardUI3.mState = 8;
                                break;
                            } else {
                                keyboardUI3.mLocalBluetoothAdapter.mAdapter.enable();
                                break;
                            }
                        case 4:
                            int i2 = message.arg1;
                            KeyboardUI keyboardUI4 = KeyboardUI.this;
                            if (i2 == 12 && keyboardUI4.mState == 4) {
                                keyboardUI4.processKeyboardState();
                                break;
                            }
                            break;
                        case 5:
                            CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) message.obj;
                            int i3 = message.arg1;
                            KeyboardUI keyboardUI5 = KeyboardUI.this;
                            if (keyboardUI5.mState == 5 && cachedBluetoothDevice.getName().equals(keyboardUI5.mKeyboardName)) {
                                if (i3 != 12) {
                                    if (i3 == 10) {
                                        keyboardUI5.mState = 7;
                                        break;
                                    }
                                } else {
                                    keyboardUI5.mState = 6;
                                    break;
                                }
                            }
                            break;
                        case 6:
                            BluetoothDevice bluetoothDevice = (BluetoothDevice) message.obj;
                            KeyboardUI keyboardUI6 = KeyboardUI.this;
                            CachedBluetoothDevice cachedBluetoothDeviceFindDevice = keyboardUI6.mCachedDeviceManager.findDevice(bluetoothDevice);
                            if (cachedBluetoothDeviceFindDevice == null) {
                                cachedBluetoothDeviceFindDevice = keyboardUI6.mCachedDeviceManager.addDevice(bluetoothDevice);
                            }
                            KeyboardUI keyboardUI7 = KeyboardUI.this;
                            if (keyboardUI7.mState == 3 && cachedBluetoothDeviceFindDevice.getName().equals(keyboardUI7.mKeyboardName)) {
                                keyboardUI7.stopScanning();
                                cachedBluetoothDeviceFindDevice.startPairing();
                                keyboardUI7.mState = 5;
                                break;
                            }
                            break;
                        case 7:
                            KeyboardUI keyboardUI8 = KeyboardUI.this;
                            keyboardUI8.mScanCallback = null;
                            if (keyboardUI8.mState == 3) {
                                keyboardUI8.mState = 9;
                                break;
                            }
                            break;
                        case 10:
                            int i4 = message.arg1;
                            KeyboardUI keyboardUI9 = KeyboardUI.this;
                            if (keyboardUI9.mState == 3 && i4 == keyboardUI9.mScanAttempt) {
                                keyboardUI9.stopScanning();
                                keyboardUI9.mState = 9;
                                break;
                            }
                            break;
                        case 11:
                            Pair pair = (Pair) message.obj;
                            KeyboardUI keyboardUI10 = KeyboardUI.this;
                            Context context2 = (Context) pair.first;
                            String str = (String) pair.second;
                            int i5 = message.arg1;
                            int i6 = keyboardUI10.mState;
                            if ((i6 == 5 || i6 == 7) && keyboardUI10.mKeyboardName.equals(str)) {
                                Toast.makeText(context2, context2.getString(i5, str), 0).show();
                                break;
                            }
                            break;
                    }
                default:
                    KeyboardUI keyboardUI11 = KeyboardUI.this;
                    int i7 = message.what;
                    if (i7 == 8) {
                        if (keyboardUI11.mDialog == null) {
                            BluetoothDialogClickListener bluetoothDialogClickListener = new BluetoothDialogClickListener();
                            bluetoothDialogClickListener.this$0 = keyboardUI11;
                            VarHandle.storeStoreFence();
                            BluetoothDialogDismissListener bluetoothDialogDismissListener = new BluetoothDialogDismissListener();
                            bluetoothDialogDismissListener.this$0 = keyboardUI11;
                            VarHandle.storeStoreFence();
                            SystemUIDialog systemUIDialogCreateDialog = keyboardUI11.mBluetoothDialogDelegate.createDialog();
                            keyboardUI11.mDialog = systemUIDialogCreateDialog;
                            systemUIDialogCreateDialog.setTitle(com.android.systemui.R.string.enable_bluetooth_title);
                            keyboardUI11.mDialog.setMessage(com.android.systemui.R.string.enable_bluetooth_message);
                            keyboardUI11.mDialog.setPositiveButton(com.android.systemui.R.string.enable_bluetooth_confirmation_ok, bluetoothDialogClickListener);
                            keyboardUI11.mDialog.setNegativeButton(R.string.cancel, bluetoothDialogClickListener, true);
                            keyboardUI11.mDialog.setOnDismissListener(bluetoothDialogDismissListener);
                            keyboardUI11.mDialog.show();
                            break;
                        }
                    } else if (i7 == 9 && (systemUIDialog = keyboardUI11.mDialog) != null) {
                        systemUIDialog.dismiss();
                        break;
                    }
                    break;
            }
        }

        public KeyboardHandler(Looper looper) {
            super(looper, null, true);
        }
    }
}
