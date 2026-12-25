package com.android.settingslib.bluetooth;

import android.app.UiModeManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHidHost;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.bluetooth.BluetoothLeBroadcastReceiveState;
import android.bluetooth.BluetoothPbap;
import android.bluetooth.BluetoothUuid;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import android.view.InputDevice;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.util.ArrayUtils;
import com.android.settingslib.Utils;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceStatsLogUtils;
import com.android.settingslib.utils.ThreadUtils;
import com.android.settingslib.widget.AdaptiveIcon;
import com.android.settingslib.widget.AdaptiveOutlineDrawable;
import com.android.systemui.R;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CachedBluetoothDevice implements Comparable {
    public static final ParcelUuid ANDROID_AUTO_UUID = ParcelUuid.fromString("4de17a00-52cb-11e6-bdf4-0800200c9a66");
    public static final ParcelUuid ANDROID_HEADTRACKER_UUID = ParcelUuid.fromString("109b862f-50e3-45cc-8ea1-ac62de4846d1");
    public final CachedBluetoothDevice$$ExternalSyntheticLambda6 mBatteryMetadataListener;
    public ScheduledFuture mBluetoothFailureFuture;
    public final ScheduledExecutorService mBluetoothFailureTimerScheduler;
    public LocalBluetoothManager mBluetoothManager;
    public Timestamp mBondTimestamp;
    public final Context mContext;
    public BluetoothDevice mDevice;
    LruCache<String, BitmapDrawable> mDrawableCache;
    public int mGroupId;
    public final AnonymousClass1 mHandler;
    public HearingAidInfo mHearingAidInfo;
    public InputDevice mInputDevice;
    public boolean mIsDeviceStylus;
    public boolean mJustDiscovered;
    public BluetoothAdapter mLocalAdapter;
    public boolean mLocalNapRoleConnected;
    public final Set mMemberDevices;
    public final LocalBluetoothProfileManager mProfileManager;
    public short mRssi;
    public CachedBluetoothDevice mSubDevice;
    public boolean mUnpairing;
    public final Object mProfileLock = new Object();
    public final Collection mProfiles = new CopyOnWriteArrayList();
    public final Collection mRemovedProfiles = new CopyOnWriteArrayList();
    public final Collection mCallbacks = new CopyOnWriteArrayList();
    public final Map mCallbackExecutorMap = new ConcurrentHashMap();
    public long mConnectAttempted = -1;
    public long mLastManualDisconnectElapsed = -1;
    public long mBondFailureTimeMillis = -1;
    public long mConnectionFailureTimeMillis = -1;
    public boolean mIsAclConnectedBrEdr = false;
    public boolean mIsAclConnectedLe = false;
    public boolean mIsActiveDeviceA2dp = false;
    public boolean mIsActiveDeviceHeadset = false;
    public boolean mIsActiveDeviceHearingAid = false;
    public boolean mIsActiveDeviceLeAudio = false;
    public boolean mIsA2dpProfileConnectedFail = false;
    public boolean mIsHeadsetProfileConnectedFail = false;
    public boolean mIsHearingAidProfileConnectedFail = false;
    public boolean mIsLeAudioProfileConnectedFail = false;
    public boolean mIsListeningBatteryChange = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.CachedBluetoothDevice$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 extends LruCache {
        @Override // android.util.LruCache
        public final int sizeOf(Object obj, Object obj2) {
            return ((BitmapDrawable) obj2).getBitmap().getByteCount() / 1024;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.CachedBluetoothDevice$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass3 implements FutureCallback {
        public /* synthetic */ CachedBluetoothDevice this$0;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            this.this$0.dispatchAttributesChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onDeviceAttributesChanged();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.settingslib.bluetooth.CachedBluetoothDevice$1] */
    public CachedBluetoothDevice(Context context, LocalBluetoothProfileManager localBluetoothProfileManager, BluetoothDevice bluetoothDevice) {
        int i = 0;
        new ConcurrentHashMap();
        this.mMemberDevices = ConcurrentHashMap.newKeySet();
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: com.android.settingslib.bluetooth.CachedBluetoothDevice.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                CachedBluetoothDevice cachedBluetoothDevice = CachedBluetoothDevice.this;
                if (i2 == 1) {
                    cachedBluetoothDevice.mIsHeadsetProfileConnectedFail = true;
                } else if (i2 == 2) {
                    cachedBluetoothDevice.mIsA2dpProfileConnectedFail = true;
                } else if (i2 == 21) {
                    cachedBluetoothDevice.mIsHearingAidProfileConnectedFail = true;
                } else if (i2 != 22) {
                    Log.w("CachedBluetoothDevice", "handleMessage(): unknown message : " + message.what);
                } else {
                    cachedBluetoothDevice.mIsLeAudioProfileConnectedFail = true;
                }
                Log.w("CachedBluetoothDevice", "Connect to profile : " + message.what + " timeout, show error message !");
                cachedBluetoothDevice.refresh();
            }
        };
        CachedBluetoothDevice$$ExternalSyntheticLambda6 cachedBluetoothDevice$$ExternalSyntheticLambda6 = new CachedBluetoothDevice$$ExternalSyntheticLambda6();
        cachedBluetoothDevice$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryMetadataListener = cachedBluetoothDevice$$ExternalSyntheticLambda6;
        this.mBluetoothFailureTimerScheduler = Executors.newSingleThreadScheduledExecutor();
        InputDevice inputDevice = null;
        this.mBluetoothFailureFuture = null;
        this.mContext = context;
        this.mLocalAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mProfileManager = localBluetoothProfileManager;
        this.mDevice = bluetoothDevice;
        updateProfiles();
        fetchActiveDevices();
        dispatchAttributesChanged();
        this.mGroupId = -1;
        this.mDrawableCache = new AnonymousClass2(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8);
        this.mUnpairing = false;
        String address = getAddress();
        List list = BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET;
        InputManager inputManager = (InputManager) context.getSystemService(InputManager.class);
        if (inputManager != null) {
            int[] inputDeviceIds = inputManager.getInputDeviceIds();
            int length = inputDeviceIds.length;
            while (true) {
                if (i < length) {
                    int i2 = inputDeviceIds[i];
                    String inputDeviceBluetoothAddress = inputManager.getInputDeviceBluetoothAddress(i2);
                    if (inputDeviceBluetoothAddress != null && inputDeviceBluetoothAddress.equals(address)) {
                        inputDevice = inputManager.getInputDevice(i2);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        this.mInputDevice = inputDevice;
        this.mIsDeviceStylus = (inputDevice == null || !inputDevice.supportsSource(16386)) ? TextUtils.equals(BluetoothUtils.getStringMetaData(getDevice(), 17), "Stylus") : true;
    }

    private BatteryLevelsInfo getBatteryFromBluetoothService() {
        BatteryLevelsInfo batteryOfLeAudioDeviceComponents;
        BatteryLevelsInfo batteryOfHearingAidDeviceComponents;
        if (isConnectedHearingAidDevice() && (batteryOfHearingAidDeviceComponents = getBatteryOfHearingAidDeviceComponents()) != null) {
            return batteryOfHearingAidDeviceComponents;
        }
        if (isConnectedLeAudioDevice() && (batteryOfLeAudioDeviceComponents = getBatteryOfLeAudioDeviceComponents()) != null) {
            return batteryOfLeAudioDeviceComponents;
        }
        int minBatteryLevelWithMemberDevices = getMinBatteryLevelWithMemberDevices();
        if (minBatteryLevelWithMemberDevices > -1) {
            return new BatteryLevelsInfo(-1, -1, -1, minBatteryLevelWithMemberDevices);
        }
        return null;
    }

    private BatteryLevelsInfo getBatteryFromMetadata() {
        if (!BluetoothUtils.getBooleanMetaData(this.mDevice)) {
            if (this.mInputDevice == null && !this.mIsDeviceStylus) {
                return null;
            }
            int intMetaData = BluetoothUtils.getIntMetaData(this.mDevice, 18);
            BluetoothDevice bluetoothDevice = this.mDevice;
            if (intMetaData <= -1) {
                Log.d("CachedBluetoothDevice", "No battery info from metadata is available for input device " + bluetoothDevice.getAnonymizedAddress());
                return null;
            }
            Log.d("CachedBluetoothDevice", "Acquired battery info from metadata for input device " + bluetoothDevice.getAnonymizedAddress() + " overall battery: " + intMetaData);
            return new BatteryLevelsInfo(-1, -1, -1, intMetaData);
        }
        int intMetaData2 = BluetoothUtils.getIntMetaData(this.mDevice, 10);
        int intMetaData3 = BluetoothUtils.getIntMetaData(this.mDevice, 11);
        int intMetaData4 = BluetoothUtils.getIntMetaData(this.mDevice, 12);
        if (intMetaData2 <= -1 && intMetaData3 <= -1 && intMetaData4 <= -1) {
            Log.d("CachedBluetoothDevice", "No battery info from metadata is available for untethered device " + this.mDevice.getAnonymizedAddress());
            return null;
        }
        int minBatteryLevels = getMinBatteryLevels(Arrays.stream(new int[]{intMetaData2, intMetaData3}));
        if (minBatteryLevels <= -1) {
            minBatteryLevels = intMetaData4;
        }
        StringBuilder sb = new StringBuilder("Acquired battery info from metadata for untethered device ");
        sb.append(this.mDevice.getAnonymizedAddress());
        sb.append(" left earbud battery: ");
        sb.append(intMetaData2);
        sb.append(" right earbud battery: ");
        RectList$$ExternalSyntheticOutline0.m(intMetaData3, intMetaData4, " case battery: ", " overall battery: ", sb);
        sb.append(minBatteryLevels);
        Log.d("CachedBluetoothDevice", sb.toString());
        return new BatteryLevelsInfo(intMetaData2, intMetaData3, intMetaData4, minBatteryLevels);
    }

    private BatteryLevelsInfo getBatteryOfHearingAidDeviceComponents() {
        if (getDeviceSide() == 2) {
            return new BatteryLevelsInfo(-1, -1, -1, this.mDevice.getBatteryLevel());
        }
        int hearingAidSideBattery = getHearingAidSideBattery(0);
        int hearingAidSideBattery2 = getHearingAidSideBattery(1);
        int minBatteryLevels = getMinBatteryLevels(Arrays.stream(new int[]{hearingAidSideBattery, hearingAidSideBattery2}));
        Log.d("CachedBluetoothDevice", "Acquired battery info from Bluetooth service for hearing aid device " + this.mDevice.getAnonymizedAddress() + " left battery: " + hearingAidSideBattery + " right battery: " + hearingAidSideBattery2 + " overall battery: " + minBatteryLevels);
        if (minBatteryLevels > -1) {
            return new BatteryLevelsInfo(hearingAidSideBattery, hearingAidSideBattery2, -1, minBatteryLevels);
        }
        return null;
    }

    private BatteryLevelsInfo getBatteryOfLeAudioDeviceComponents() {
        LeAudioProfile leAudioProfile = this.mProfileManager.getLeAudioProfile();
        if (leAudioProfile == null) {
            return null;
        }
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        for (BluetoothDevice bluetoothDevice : (Set) Stream.concat(this.mMemberDevices.stream().map(new CachedBluetoothDevice$$ExternalSyntheticLambda0(0)), Stream.of(this.mDevice)).collect(Collectors.toSet())) {
            int batteryLevel = bluetoothDevice.getBatteryLevel();
            if (batteryLevel > -1) {
                BluetoothLeAudio bluetoothLeAudio = leAudioProfile.mService;
                int audioLocation = bluetoothLeAudio != null ? bluetoothLeAudio.getAudioLocation(bluetoothDevice) : 0;
                boolean z = (88413265 & audioLocation) != 0;
                boolean z2 = (audioLocation & 176826530) != 0;
                if (z && z2) {
                    i3 = batteryLevel;
                } else if (z) {
                    i = batteryLevel;
                } else if (z2) {
                    i2 = batteryLevel;
                }
            }
        }
        int minBatteryLevels = getMinBatteryLevels(Arrays.stream(new int[]{i, i2}));
        if (minBatteryLevels > -1) {
            i3 = minBatteryLevels;
        }
        Log.d("CachedBluetoothDevice", "Acquired battery info from Bluetooth service for le audio device " + this.mDevice.getAnonymizedAddress() + " left battery: " + i + " right battery: " + i2 + " overall battery: " + i3);
        if (i3 > -1) {
            return new BatteryLevelsInfo(i, i2, -1, i3);
        }
        return null;
    }

    private int getLeftBatteryLevel() {
        int intMetaData = BluetoothUtils.getBooleanMetaData(this.mDevice) ? BluetoothUtils.getIntMetaData(this.mDevice, 10) : -1;
        return intMetaData == -1 ? getHearingAidSideBattery(0) : intMetaData;
    }

    public static int getMinBatteryLevels(IntStream intStream) {
        return intStream.filter(new CachedBluetoothDevice$$ExternalSyntheticLambda5()).min().orElse(-1);
    }

    private int getRightBatteryLevel() {
        int intMetaData = BluetoothUtils.getBooleanMetaData(this.mDevice) ? BluetoothUtils.getIntMetaData(this.mDevice, 11) : -1;
        return intMetaData == -1 ? getHearingAidSideBattery(1) : intMetaData;
    }

    private String getValidMinBatteryLevelWithMemberDevices() {
        int minBatteryLevelWithMemberDevices = getMinBatteryLevelWithMemberDevices();
        if (minBatteryLevelWithMemberDevices > -1) {
            return Utils.formatPercentage(minBatteryLevelWithMemberDevices);
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        int i = (cachedBluetoothDevice.isConnected() ? 1 : 0) - (isConnected() ? 1 : 0);
        if (i != 0) {
            return i;
        }
        int i2 = (cachedBluetoothDevice.getBondState() == 12 ? 1 : 0) - (getBondState() == 12 ? 1 : 0);
        if (i2 != 0) {
            return i2;
        }
        int i3 = (cachedBluetoothDevice.mJustDiscovered ? 1 : 0) - (this.mJustDiscovered ? 1 : 0);
        if (i3 != 0) {
            return i3;
        }
        int i4 = cachedBluetoothDevice.mRssi - this.mRssi;
        return i4 != 0 ? i4 : getName().compareTo(cachedBluetoothDevice.getName());
    }

    public final void connect$1() {
        if (getBondState() == 10) {
            startPairing();
        } else {
            connectDevice();
        }
    }

    public final void connectDevice() {
        synchronized (this.mProfileLock) {
            try {
                if (((CopyOnWriteArrayList) this.mProfiles).isEmpty()) {
                    Log.d("CachedBluetoothDevice", "No profiles. Maybe we will connect later for device " + this.mDevice);
                    return;
                }
                Log.d("CachedBluetoothDevice", "connect " + this);
                this.mDevice.connect();
                if (getGroupId() != -1) {
                    for (CachedBluetoothDevice cachedBluetoothDevice : getMemberDevice()) {
                        Log.d("CachedBluetoothDevice", "connect the member:" + cachedBluetoothDevice);
                        cachedBluetoothDevice.connect$1();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void disconnect() {
        synchronized (this.mProfileLock) {
            try {
                if (getGroupId() != -1) {
                    for (CachedBluetoothDevice cachedBluetoothDevice : getMemberDevice()) {
                        Log.d("CachedBluetoothDevice", "Disconnect the member:" + cachedBluetoothDevice);
                        cachedBluetoothDevice.disconnect();
                    }
                }
                Log.d("CachedBluetoothDevice", "Disconnect " + this);
                removeBroadcastSource(ImmutableSet.of((Object) this.mDevice));
                this.mLastManualDisconnectElapsed = SystemClock.elapsedRealtime();
                this.mDevice.disconnect();
            } catch (Throwable th) {
                throw th;
            }
        }
        PbapServerProfile pbapProfile = this.mProfileManager.getPbapProfile();
        if (pbapProfile == null || !isConnectedProfile(pbapProfile)) {
            return;
        }
        BluetoothDevice bluetoothDevice = this.mDevice;
        BluetoothPbap bluetoothPbap = pbapProfile.mService;
        if (bluetoothPbap == null) {
            return;
        }
        bluetoothPbap.setConnectionPolicy(bluetoothDevice, 0);
    }

    public final void dispatchAttributesChanged() {
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onDeviceAttributesChanged();
        }
        this.mCallbackExecutorMap.forEach(new CachedBluetoothDevice$$ExternalSyntheticLambda4());
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CachedBluetoothDevice)) {
            return false;
        }
        return this.mDevice.equals(((CachedBluetoothDevice) obj).mDevice);
    }

    public final void fetchActiveDevices() {
        LocalBluetoothProfileManager localBluetoothProfileManager = this.mProfileManager;
        if (localBluetoothProfileManager == null) {
            return;
        }
        A2dpProfile a2dpProfile = localBluetoothProfileManager.getA2dpProfile();
        if (a2dpProfile != null) {
            this.mIsActiveDeviceA2dp = this.mDevice.equals(a2dpProfile.getActiveDevice());
        }
        HeadsetProfile headsetProfile = this.mProfileManager.getHeadsetProfile();
        if (headsetProfile != null) {
            this.mIsActiveDeviceHeadset = this.mDevice.equals(headsetProfile.getActiveDevice());
        }
        HearingAidProfile hearingAidProfile = this.mProfileManager.getHearingAidProfile();
        if (hearingAidProfile != null) {
            this.mIsActiveDeviceHearingAid = hearingAidProfile.getActiveDevices().contains(this.mDevice);
        }
        LeAudioProfile leAudioProfile = this.mProfileManager.getLeAudioProfile();
        if (leAudioProfile != null) {
            this.mIsActiveDeviceLeAudio = leAudioProfile.getActiveDevices().contains(this.mDevice);
        }
    }

    public String getAddress() {
        return this.mDevice.getAddress();
    }

    public String getBatteryAllTheTimeInfo(BatteryLevelsInfo batteryLevelsInfo) {
        Log.d("CachedBluetoothDevice", "Battery levels: " + batteryLevelsInfo);
        int leftBatteryLevel = batteryLevelsInfo.getLeftBatteryLevel();
        int caseBatteryLevel = batteryLevelsInfo.getCaseBatteryLevel();
        int rightBatteryLevel = batteryLevelsInfo.getRightBatteryLevel();
        boolean z = leftBatteryLevel > -1;
        boolean z2 = caseBatteryLevel > -1;
        boolean z3 = rightBatteryLevel > -1;
        return (z && z2 && z3) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left_case_right, Utils.formatPercentage(leftBatteryLevel), Utils.formatPercentage(caseBatteryLevel), Utils.formatPercentage(rightBatteryLevel)) : (z && z2) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left_case, Utils.formatPercentage(leftBatteryLevel), Utils.formatPercentage(caseBatteryLevel)) : (z && z3) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left_right, Utils.formatPercentage(leftBatteryLevel), Utils.formatPercentage(rightBatteryLevel)) : (z2 && z3) ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_right_case, Utils.formatPercentage(rightBatteryLevel), Utils.formatPercentage(caseBatteryLevel)) : z ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_left, Utils.formatPercentage(leftBatteryLevel)) : z2 ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_case, Utils.formatPercentage(caseBatteryLevel)) : z3 ? this.mContext.getString(R.string.bluetooth_battery_level_untethered_right, Utils.formatPercentage(rightBatteryLevel)) : "";
    }

    public int getBatteryLevel() {
        return this.mDevice.getBatteryLevel();
    }

    public BatteryLevelsInfo getBatteryLevelsInfo() {
        BatteryLevelsInfo batteryFromMetadata = getBatteryFromMetadata();
        return batteryFromMetadata != null ? batteryFromMetadata : getBatteryFromBluetoothService();
    }

    public long getBondFailureTimeMillis() {
        return this.mBondFailureTimeMillis;
    }

    public int getBondState() {
        return this.mDevice.getBondState();
    }

    public Timestamp getBondTimestamp() {
        return this.mBondTimestamp;
    }

    public BluetoothClass getBtClass() {
        return this.mDevice.getBluetoothClass();
    }

    public String getCarConnectionSummary() throws Resources.NotFoundException {
        synchronized (this.mProfileLock) {
            try {
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                for (LocalBluetoothProfile localBluetoothProfile : getProfiles()) {
                    int profileConnectionState = getProfileConnectionState(localBluetoothProfile);
                    if (profileConnectionState != 0) {
                        if (profileConnectionState != 1) {
                            if (profileConnectionState == 2) {
                                z3 = true;
                            } else if (profileConnectionState != 3) {
                            }
                        }
                        return this.mContext.getString(BluetoothUtils.getConnectionStateSummary(profileConnectionState));
                    }
                    if (localBluetoothProfile.isProfileReady()) {
                        if ((localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof A2dpSinkProfile)) {
                            z4 = true;
                        } else if ((localBluetoothProfile instanceof HeadsetProfile) || (localBluetoothProfile instanceof HfpClientProfile)) {
                            z5 = true;
                        } else if (localBluetoothProfile instanceof HearingAidProfile) {
                            z = true;
                        } else if (localBluetoothProfile instanceof LeAudioProfile) {
                            z2 = true;
                        }
                    }
                }
                int minBatteryLevelWithMemberDevices = getMinBatteryLevelWithMemberDevices();
                String percentage = minBatteryLevelWithMemberDevices > -1 ? Utils.formatPercentage(minBatteryLevelWithMemberDevices) : null;
                String[] stringArray = this.mContext.getResources().getStringArray(R.array.bluetooth_audio_active_device_summaries);
                String str = stringArray[0];
                boolean z6 = this.mIsActiveDeviceA2dp;
                if (z6 && this.mIsActiveDeviceHeadset) {
                    str = stringArray[1];
                } else {
                    if (z6) {
                        str = stringArray[2];
                    }
                    if (this.mIsActiveDeviceHeadset) {
                        str = stringArray[3];
                    }
                }
                if (!z && this.mIsActiveDeviceHearingAid) {
                    return this.mContext.getString(R.string.bluetooth_connected, stringArray[1]);
                }
                if (!z2 && this.mIsActiveDeviceLeAudio) {
                    return this.mContext.getString(R.string.bluetooth_connected, stringArray[1]);
                }
                if (!z3) {
                    int bondState = getBondState();
                    Context context = this.mContext;
                    return bondState == 11 ? context.getString(R.string.bluetooth_pairing) : context.getString(R.string.bluetooth_disconnected);
                }
                if (z4 && z5) {
                    Context context2 = this.mContext;
                    return percentage != null ? context2.getString(R.string.bluetooth_connected_no_headset_no_a2dp_battery_level, percentage, str) : context2.getString(R.string.bluetooth_connected_no_headset_no_a2dp, str);
                }
                Context context3 = this.mContext;
                return z4 ? percentage != null ? context3.getString(R.string.bluetooth_connected_no_a2dp_battery_level, percentage, str) : context3.getString(R.string.bluetooth_connected_no_a2dp, str) : z5 ? percentage != null ? context3.getString(R.string.bluetooth_connected_no_headset_battery_level, percentage, str) : context3.getString(R.string.bluetooth_connected_no_headset, str) : percentage != null ? context3.getString(R.string.bluetooth_connected_battery_level, percentage, str) : context3.getString(R.string.bluetooth_connected, str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Optional getConnectedHearingAidSide(int i) {
        Stream streamFilter = Stream.concat(Stream.of((Object[]) new CachedBluetoothDevice[]{this, this.mSubDevice}), this.mMemberDevices.stream()).filter(new BluetoothUtils$$ExternalSyntheticLambda7(0));
        CachedBluetoothDevice$$ExternalSyntheticLambda10 cachedBluetoothDevice$$ExternalSyntheticLambda10 = new CachedBluetoothDevice$$ExternalSyntheticLambda10();
        cachedBluetoothDevice$$ExternalSyntheticLambda10.f$0 = i;
        VarHandle.storeStoreFence();
        return streamFilter.filter(cachedBluetoothDevice$$ExternalSyntheticLambda10).filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(1)).findAny();
    }

    public long getConnectionFailureTimeMillis() {
        return this.mConnectionFailureTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence getConnectionSummary(boolean r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.CachedBluetoothDevice.getConnectionSummary(boolean):java.lang.CharSequence");
    }

    public BluetoothDevice getDevice() {
        return this.mDevice;
    }

    public int getDeviceMode() {
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        if (hearingAidInfo != null) {
            return hearingAidInfo.getMode();
        }
        return -1;
    }

    public int getDeviceSide() {
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        if (hearingAidInfo != null) {
            return hearingAidInfo.getSide();
        }
        return -1;
    }

    public Pair<Drawable, String> getDrawableWithDescription() throws Resources.NotFoundException {
        String stringMetaData = BluetoothUtils.getStringMetaData(this.mDevice, 5);
        Uri uri = stringMetaData == null ? null : Uri.parse(stringMetaData);
        Pair btClassDrawableWithDescription = BluetoothUtils.getBtClassDrawableWithDescription(this.mContext, this);
        if (BluetoothUtils.isAdvancedDetailsHeader(this.mDevice) && uri != null) {
            BitmapDrawable bitmapDrawable = this.mDrawableCache.get(uri.toString());
            if (bitmapDrawable != null) {
                return new Pair<>(new AdaptiveOutlineDrawable(this.mContext.getResources(), bitmapDrawable.getBitmap()), (String) btClassDrawableWithDescription.second);
            }
            refresh();
        }
        Context context = this.mContext;
        Resources resources = context.getResources();
        Pair btDrawableWithDescription = BluetoothUtils.getBtDrawableWithDescription(context, this);
        if (btDrawableWithDescription.first instanceof BitmapDrawable) {
            return new Pair<>(new AdaptiveOutlineDrawable(resources, ((BitmapDrawable) btDrawableWithDescription.first).getBitmap()), (String) btDrawableWithDescription.second);
        }
        int iHashCode = getGroupId() != -1 ? new Integer(getGroupId()).hashCode() : getAddress().hashCode();
        Drawable drawable = (Drawable) btDrawableWithDescription.first;
        Resources resources2 = context.getResources();
        int[] intArray = resources2.getIntArray(R.array.bt_icon_fg_colors);
        int[] intArray2 = resources2.getIntArray(R.array.bt_icon_bg_colors);
        int iAbs = Math.abs(iHashCode % intArray2.length);
        drawable.setTint(intArray[iAbs]);
        AdaptiveIcon adaptiveIcon = new AdaptiveIcon(context, drawable);
        adaptiveIcon.setBackgroundColor(intArray2[iAbs]);
        return new Pair<>(adaptiveIcon, (String) btDrawableWithDescription.second);
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public HearingAidInfo getHearingAidInfo() {
        return this.mHearingAidInfo;
    }

    public final int getHearingAidSideBattery(int i) {
        Optional connectedHearingAidSide = getConnectedHearingAidSide(i);
        if (connectedHearingAidSide.isPresent()) {
            return ((Integer) connectedHearingAidSide.map(new CachedBluetoothDevice$$ExternalSyntheticLambda0(1)).filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(0)).orElse(-1)).intValue();
        }
        return -1;
    }

    public long getHiSyncId() {
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        if (hearingAidInfo != null) {
            return hearingAidInfo.getHiSyncId();
        }
        return 0L;
    }

    public String getIdentityAddress() {
        String identityAddress = this.mDevice.getIdentityAddress();
        return TextUtils.isEmpty(identityAddress) ? getAddress() : identityAddress;
    }

    public int getMaxConnectionState() {
        int i;
        synchronized (this.mProfileLock) {
            try {
                Iterator<LocalBluetoothProfile> it = getProfiles().iterator();
                i = 0;
                while (it.hasNext()) {
                    int profileConnectionState = getProfileConnectionState(it.next());
                    if (profileConnectionState > i) {
                        i = profileConnectionState;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public Set<CachedBluetoothDevice> getMemberDevice() {
        return this.mMemberDevices;
    }

    public int getMinBatteryLevelWithMemberDevices() {
        return getMinBatteryLevels(Stream.concat(Stream.of(this), this.mMemberDevices.stream()).mapToInt(new CachedBluetoothDevice$$ExternalSyntheticLambda8()));
    }

    public String getName() {
        String alias = this.mDevice.getAlias();
        return TextUtils.isEmpty(alias) ? getAddress() : alias;
    }

    public final int getProfileConnectionState(LocalBluetoothProfile localBluetoothProfile) {
        if (localBluetoothProfile != null) {
            return localBluetoothProfile.getConnectionStatus(this.mDevice);
        }
        return 0;
    }

    public List<LocalBluetoothProfile> getProfiles() {
        return new ArrayList(this.mProfiles);
    }

    public List<LocalBluetoothProfile> getRemovedProfiles() {
        return new ArrayList(this.mRemovedProfiles);
    }

    public CachedBluetoothDevice getSubDevice() {
        return this.mSubDevice;
    }

    public final String getSummaryWithBatteryInfo(String str, int i, int i2, int i3, int i4, int i5) {
        if (i4 >= 0 && i5 >= 0) {
            return this.mContext.getString(i, Utils.formatPercentage(i4), Utils.formatPercentage(i5));
        }
        Context context = this.mContext;
        return str != null ? context.getString(i2, str) : context.getString(i3);
    }

    public CharSequence getTvConnectionSummary() {
        return getConnectionSummary(true);
    }

    public List<LocalBluetoothProfile> getUiAccessibleProfiles() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mProfileLock) {
            try {
                Iterator it = ((CopyOnWriteArrayList) this.mProfiles).iterator();
                while (it.hasNext()) {
                    LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) it.next();
                    if (localBluetoothProfile.accessProfileEnabled()) {
                        arrayList.add(localBluetoothProfile);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public boolean getUnpairing() {
        return this.mUnpairing;
    }

    public final int hashCode() {
        return this.mDevice.getAddress().hashCode();
    }

    public boolean isActiveDevice(int i) {
        if (i == 1) {
            return this.mIsActiveDeviceHeadset;
        }
        if (i == 2) {
            return this.mIsActiveDeviceA2dp;
        }
        if (i == 21) {
            return this.mIsActiveDeviceHearingAid;
        }
        if (i == 22) {
            return this.mIsActiveDeviceLeAudio;
        }
        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "getActiveDevice: unknown profile ", "CachedBluetoothDevice");
        return false;
    }

    public final boolean isAndroidAuto() {
        try {
            if (ArrayUtils.contains(this.mDevice.getUuids(), ANDROID_AUTO_UUID)) {
                return true;
            }
        } catch (RuntimeException unused) {
            Log.w("CachedBluetoothDevice", "Fail to check isAndroidAuto for " + this);
        }
        int activeProjectionTypes = ((UiModeManager) this.mContext.getSystemService(UiModeManager.class)).getActiveProjectionTypes();
        ExifInterface$$ExternalSyntheticOutline1.m(activeProjectionTypes, "Check isAndroidAuto, android auto projection type = ", "CachedBluetoothDevice");
        return activeProjectionTypes == 1;
    }

    public final boolean isBatteryLow(int i, int i2) {
        int intMetaData = BluetoothUtils.getIntMetaData(this.mDevice, i2);
        if (intMetaData <= 0) {
            intMetaData = 20;
        }
        return i <= intMetaData;
    }

    public final boolean isBusy() {
        int profileConnectionState;
        synchronized (this.mProfileLock) {
            try {
                Iterator it = ((CopyOnWriteArrayList) this.mProfiles).iterator();
                do {
                    boolean z = true;
                    if (!it.hasNext()) {
                        if (getBondState() != 11) {
                            z = false;
                        }
                        return z;
                    }
                    profileConnectionState = getProfileConnectionState((LocalBluetoothProfile) it.next());
                    if (profileConnectionState == 1) {
                        break;
                    }
                } while (profileConnectionState != 3);
                return true;
            } finally {
            }
        }
    }

    public final boolean isConnected() {
        synchronized (this.mProfileLock) {
            try {
                Iterator it = ((CopyOnWriteArrayList) this.mProfiles).iterator();
                while (it.hasNext()) {
                    if (getProfileConnectionState((LocalBluetoothProfile) it.next()) == 2) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isConnectedAshaHearingAidDevice() {
        HearingAidProfile hearingAidProfile = this.mProfileManager.getHearingAidProfile();
        return hearingAidProfile != null && hearingAidProfile.getConnectionStatus(this.mDevice) == 2;
    }

    public final boolean isConnectedHearingAidDevice() {
        if (isConnectedAshaHearingAidDevice()) {
            return true;
        }
        HapClientProfile hapClientProfile = this.mProfileManager.getHapClientProfile();
        return hapClientProfile != null && hapClientProfile.getConnectionStatus(this.mDevice) == 2 && isConnectedLeAudioDevice();
    }

    public final boolean isConnectedLeAudioDevice() {
        LeAudioProfile leAudioProfile = this.mProfileManager.getLeAudioProfile();
        return leAudioProfile != null && leAudioProfile.getConnectionStatus(this.mDevice) == 2;
    }

    public final boolean isConnectedProfile(LocalBluetoothProfile localBluetoothProfile) {
        return getProfileConnectionState(localBluetoothProfile) == 2;
    }

    public final boolean isHearingDevice() {
        return getProfiles().stream().anyMatch(new CachedBluetoothDevice$$ExternalSyntheticLambda2(4));
    }

    public final boolean isProfileConnectedFail() {
        SapProfile sapProfile;
        HeadsetProfile headsetProfile;
        LeAudioProfile leAudioProfile;
        HearingAidProfile hearingAidProfile;
        A2dpProfile a2dpProfile;
        StringBuilder sb = new StringBuilder("anonymizedAddress=");
        sb.append(this.mDevice.getAnonymizedAddress());
        sb.append(" mIsA2dpProfileConnectedFail=");
        sb.append(this.mIsA2dpProfileConnectedFail);
        sb.append(" mIsHearingAidProfileConnectedFail=");
        sb.append(this.mIsHearingAidProfileConnectedFail);
        sb.append(" mIsLeAudioProfileConnectedFail=");
        sb.append(this.mIsLeAudioProfileConnectedFail);
        sb.append(" mIsHeadsetProfileConnectedFail=");
        sb.append(this.mIsHeadsetProfileConnectedFail);
        sb.append(" isConnectedSapDevice()=");
        SapProfile sapProfile2 = this.mProfileManager.getSapProfile();
        ChildHelper$$ExternalSyntheticOutline0.m("CachedBluetoothDevice", sb, sapProfile2 != null && sapProfile2.getConnectionStatus(this.mDevice) == 2);
        return (this.mIsA2dpProfileConnectedFail && (a2dpProfile = this.mProfileManager.getA2dpProfile()) != null && a2dpProfile.isEnabled(this.mDevice)) || (this.mIsHearingAidProfileConnectedFail && (hearingAidProfile = this.mProfileManager.getHearingAidProfile()) != null && hearingAidProfile.isEnabled(this.mDevice)) || ((((sapProfile = this.mProfileManager.getSapProfile()) == null || sapProfile.getConnectionStatus(this.mDevice) != 2) && this.mIsHeadsetProfileConnectedFail && (headsetProfile = this.mProfileManager.getHeadsetProfile()) != null && headsetProfile.isEnabled(this.mDevice)) || (this.mIsLeAudioProfileConnectedFail && (leAudioProfile = this.mProfileManager.getLeAudioProfile()) != null && leAudioProfile.isEnabled(this.mDevice)));
    }

    public final void onProfileStateChanged(LocalBluetoothProfile localBluetoothProfile, int i) {
        Log.d("CachedBluetoothDevice", "onProfileStateChanged: profile " + localBluetoothProfile + ", device " + this.mDevice.getAnonymizedAddress() + ", newProfileState " + i);
        if (this.mLocalAdapter.getState() == 13) {
            Log.d("CachedBluetoothDevice", " BT Turninig Off...Profile conn state change ignored...");
            return;
        }
        synchronized (this.mProfileLock) {
            try {
                boolean z = true;
                if ((localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof HeadsetProfile) || (localBluetoothProfile instanceof HearingAidProfile) || (localBluetoothProfile instanceof LeAudioProfile)) {
                    setProfileConnectedStatus(localBluetoothProfile.getProfileId(), false);
                    if (i != 0) {
                        if (i == 1) {
                            sendEmptyMessageDelayed(localBluetoothProfile.getProfileId(), 60000L);
                        } else if (i == 2) {
                            removeMessages(localBluetoothProfile.getProfileId());
                        } else if (i != 3) {
                            Log.w("CachedBluetoothDevice", "onProfileStateChanged(): unknown profile state : " + i);
                        } else if (hasMessages(localBluetoothProfile.getProfileId())) {
                            removeMessages(localBluetoothProfile.getProfileId());
                        }
                    } else if (hasMessages(localBluetoothProfile.getProfileId())) {
                        removeMessages(localBluetoothProfile.getProfileId());
                        if (localBluetoothProfile.getConnectionPolicy(this.mDevice) > 0) {
                            if ((localBluetoothProfile instanceof A2dpProfile) && isAndroidAuto()) {
                                Log.w("CachedBluetoothDevice", "onProfileStateChanged(): Skip setting A2DP connection fail for Android Auto");
                            } else {
                                Log.w("CachedBluetoothDevice", "onProfileStateChanged(): Failed to connect profile");
                                setProfileConnectedStatus(localBluetoothProfile.getProfileId(), true);
                            }
                        }
                    }
                }
                if (i == 2) {
                    if (localBluetoothProfile instanceof MapProfile) {
                        ((MapProfile) localBluetoothProfile).setEnabled(this.mDevice, true);
                    }
                    if (!((CopyOnWriteArrayList) this.mProfiles).contains(localBluetoothProfile)) {
                        ((CopyOnWriteArrayList) this.mRemovedProfiles).remove(localBluetoothProfile);
                        ((CopyOnWriteArrayList) this.mProfiles).add(localBluetoothProfile);
                        if (localBluetoothProfile instanceof PanProfile) {
                            PanProfile panProfile = (PanProfile) localBluetoothProfile;
                            BluetoothDevice bluetoothDevice = this.mDevice;
                            if (panProfile.mDeviceRoleMap.containsKey(bluetoothDevice) && ((Integer) panProfile.mDeviceRoleMap.get(bluetoothDevice)).intValue() == 1) {
                                this.mLocalNapRoleConnected = true;
                            }
                        }
                    }
                    if (localBluetoothProfile instanceof HidProfile) {
                        updatePreferredTransport();
                    }
                } else if ((localBluetoothProfile instanceof MapProfile) && i == 0) {
                    ((MapProfile) localBluetoothProfile).setEnabled(this.mDevice, false);
                } else if (this.mLocalNapRoleConnected && (localBluetoothProfile instanceof PanProfile)) {
                    PanProfile panProfile2 = (PanProfile) localBluetoothProfile;
                    BluetoothDevice bluetoothDevice2 = this.mDevice;
                    if (!panProfile2.mDeviceRoleMap.containsKey(bluetoothDevice2) || ((Integer) panProfile2.mDeviceRoleMap.get(bluetoothDevice2)).intValue() != 1) {
                        z = false;
                    }
                    if (z && i == 0) {
                        Log.d("CachedBluetoothDevice", "Removing PanProfile from device after NAP disconnect");
                        ((CopyOnWriteArrayList) this.mProfiles).remove(localBluetoothProfile);
                        ((CopyOnWriteArrayList) this.mRemovedProfiles).add(localBluetoothProfile);
                        this.mLocalNapRoleConnected = false;
                    }
                }
                if (localBluetoothProfile instanceof LeAudioProfile) {
                    updatePreferredTransport();
                }
                HearingDeviceStatsLogUtils.updateHistoryIfNeeded(this.mContext, this, localBluetoothProfile, i);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!isBusy()) {
            if (isProfileConnectedFail()) {
                this.mConnectionFailureTimeMillis = SystemClock.elapsedRealtime();
                Log.d("CachedBluetoothDevice", "Detect connection failure for device " + getAddress() + " at " + this.mConnectionFailureTimeMillis);
                dispatchAttributesChanged();
                ScheduledFuture scheduledFuture = this.mBluetoothFailureFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledExecutorService scheduledExecutorService = this.mBluetoothFailureTimerScheduler;
                CachedBluetoothDevice$$ExternalSyntheticLambda13 cachedBluetoothDevice$$ExternalSyntheticLambda13 = new CachedBluetoothDevice$$ExternalSyntheticLambda13(0);
                cachedBluetoothDevice$$ExternalSyntheticLambda13.f$0 = this;
                VarHandle.storeStoreFence();
                this.mBluetoothFailureFuture = scheduledExecutorService.schedule(cachedBluetoothDevice$$ExternalSyntheticLambda13, 60000L, TimeUnit.MILLISECONDS);
            } else if (this.mConnectionFailureTimeMillis > -1) {
                Log.d("CachedBluetoothDevice", "Connection failure timestamp cleared for device " + getAddress());
                this.mConnectionFailureTimeMillis = -1L;
                dispatchAttributesChanged();
                ScheduledFuture scheduledFuture2 = this.mBluetoothFailureFuture;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
            }
        }
        fetchActiveDevices();
    }

    public final void refresh() {
        ListeningExecutorService backgroundExecutor = ThreadUtils.getBackgroundExecutor();
        CachedBluetoothDevice$$ExternalSyntheticLambda3 cachedBluetoothDevice$$ExternalSyntheticLambda3 = new CachedBluetoothDevice$$ExternalSyntheticLambda3();
        cachedBluetoothDevice$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        ListenableFuture listenableFutureSubmit = ((MoreExecutors.ListeningDecorator) backgroundExecutor).submit((Callable) cachedBluetoothDevice$$ExternalSyntheticLambda3);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Futures.addCallback(listenableFutureSubmit, anonymousClass3, this.mContext.getMainExecutor());
    }

    public final void registerCallback(Executor executor, Callback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        this.mCallbackExecutorMap.put(callback, executor);
        registerMainDeviceBatteryMetadataListener();
    }

    public final void registerMainDeviceBatteryMetadataListener() {
        if (this.mIsListeningBatteryChange) {
            return;
        }
        try {
            if (this.mLocalAdapter.addOnMetadataChangedListener(this.mDevice, this.mContext.getMainExecutor(), this.mBatteryMetadataListener)) {
                this.mIsListeningBatteryChange = true;
                return;
            }
            Log.e("CachedBluetoothDevice", this.mDevice.getAnonymizedAddress() + ": add battery metadata listener failed");
        } catch (IllegalArgumentException unused) {
            Log.e("CachedBluetoothDevice", "Metadata listener already registered for device " + this.mDevice.getAnonymizedAddress());
        }
    }

    public final void release() {
        removeCallbacksAndMessages(null);
    }

    public final void removeBroadcastSource(Set set) {
        List<BluetoothLeBroadcastReceiveState> allSources;
        if (this.mProfileManager == null || set.isEmpty()) {
            return;
        }
        LocalBluetoothLeBroadcast leAudioBroadcastProfile = this.mProfileManager.getLeAudioBroadcastProfile();
        LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = this.mProfileManager.getLeAudioBroadcastAssistantProfile();
        if (leAudioBroadcastProfile == null || leAudioBroadcastAssistantProfile == null || !leAudioBroadcastProfile.isEnabled(null)) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) it.next();
            Log.d("LocalBluetoothLeBroadcastAssistant", "getAllSources()");
            BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = leAudioBroadcastAssistantProfile.mService;
            if (bluetoothLeBroadcastAssistant == null) {
                Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
                allSources = new ArrayList();
            } else {
                allSources = bluetoothLeBroadcastAssistant.getAllSources(bluetoothDevice);
            }
            for (BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState : allSources) {
                Log.d("CachedBluetoothDevice", "Remove broadcast source " + bluetoothLeBroadcastReceiveState.getBroadcastId() + " from device " + bluetoothDevice.getAnonymizedAddress());
                int sourceId = bluetoothLeBroadcastReceiveState.getSourceId();
                Log.d("LocalBluetoothLeBroadcastAssistant", "removeSource()");
                BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant2 = leAudioBroadcastAssistantProfile.mService;
                if (bluetoothLeBroadcastAssistant2 == null) {
                    Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
                } else {
                    bluetoothLeBroadcastAssistant2.removeSource(bluetoothDevice, sourceId);
                }
            }
        }
    }

    public final void setActive() {
        A2dpProfile a2dpProfile = this.mProfileManager.getA2dpProfile();
        if (a2dpProfile != null && isConnectedProfile(a2dpProfile) && a2dpProfile.setActiveDevice(getDevice())) {
            Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: A2DP active device=" + this);
        }
        HeadsetProfile headsetProfile = this.mProfileManager.getHeadsetProfile();
        if (headsetProfile != null && isConnectedProfile(headsetProfile) && headsetProfile.setActiveDevice(getDevice())) {
            Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: Headset active device=" + this);
        }
        HearingAidProfile hearingAidProfile = this.mProfileManager.getHearingAidProfile();
        if (hearingAidProfile != null && isConnectedProfile(hearingAidProfile) && hearingAidProfile.setActiveDevice(getDevice())) {
            Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: Hearing Aid active device=" + this);
        }
        LeAudioProfile leAudioProfile = this.mProfileManager.getLeAudioProfile();
        if (leAudioProfile == null || !isConnectedProfile(leAudioProfile)) {
            return;
        }
        leAudioProfile.setActiveDevice(getDevice());
    }

    public void setBluetoothAdapter(BluetoothAdapter bluetoothAdapter) {
        this.mLocalAdapter = bluetoothAdapter;
    }

    public void setGroupId(int i) {
        Log.d("CachedBluetoothDevice", getDevice().getAnonymizedAddress() + " set GroupId " + i);
        this.mGroupId = i;
    }

    public void setHearingAidInfo(HearingAidInfo hearingAidInfo) {
        this.mHearingAidInfo = hearingAidInfo;
        dispatchAttributesChanged();
    }

    public void setInputDevice(InputDevice inputDevice) {
        this.mInputDevice = inputDevice;
    }

    public void setIsCoordinatedSetMember(boolean z) {
    }

    public void setIsDeviceStylus(Boolean bool) {
        this.mIsDeviceStylus = bool.booleanValue();
    }

    public void setJustDiscovered(boolean z) {
        if (this.mJustDiscovered != z) {
            this.mJustDiscovered = z;
            dispatchAttributesChanged();
        }
    }

    public void setLocalBluetoothManager(LocalBluetoothManager localBluetoothManager) {
        this.mBluetoothManager = localBluetoothManager;
    }

    public void setName(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, getName())) {
            return;
        }
        this.mDevice.setAlias(str);
        dispatchAttributesChanged();
        Iterator it = ((ConcurrentHashMap.KeySetView) this.mMemberDevices).iterator();
        while (it.hasNext()) {
            ((CachedBluetoothDevice) it.next()).setName(str);
        }
        CachedBluetoothDevice cachedBluetoothDevice = this.mSubDevice;
        if (cachedBluetoothDevice != null) {
            cachedBluetoothDevice.setName(str);
        }
    }

    public void setProfileConnectedStatus(int i, boolean z) {
        if (i == 1) {
            this.mIsHeadsetProfileConnectedFail = z;
            return;
        }
        if (i == 2) {
            this.mIsA2dpProfileConnectedFail = z;
            return;
        }
        if (i == 21) {
            this.mIsHearingAidProfileConnectedFail = z;
        } else if (i != 22) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "setProfileConnectedStatus(): unknown profile id : ", "CachedBluetoothDevice");
        } else {
            this.mIsLeAudioProfileConnectedFail = z;
        }
    }

    public void setRssi(short s) {
        if (this.mRssi != s) {
            this.mRssi = s;
            dispatchAttributesChanged();
        }
    }

    public void setSubDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        this.mSubDevice = cachedBluetoothDevice;
    }

    public final void startPairing() {
        if (this.mLocalAdapter.isDiscovering()) {
            this.mLocalAdapter.cancelDiscovery();
        }
        this.mDevice.createBond();
    }

    public final void switchMemberDeviceContent(CachedBluetoothDevice cachedBluetoothDevice) {
        cachedBluetoothDevice.release();
        ((ConcurrentHashMap.KeySetView) this.mMemberDevices).remove(cachedBluetoothDevice);
        BluetoothDevice bluetoothDevice = this.mDevice;
        short s = this.mRssi;
        boolean z = this.mJustDiscovered;
        HearingAidInfo hearingAidInfo = this.mHearingAidInfo;
        long j = this.mConnectAttempted;
        boolean z2 = this.mIsAclConnectedBrEdr;
        boolean z3 = this.mIsAclConnectedLe;
        release();
        unregisterMainDeviceBatteryMetadataListener();
        this.mDevice = cachedBluetoothDevice.mDevice;
        registerMainDeviceBatteryMetadataListener();
        this.mRssi = cachedBluetoothDevice.mRssi;
        this.mJustDiscovered = cachedBluetoothDevice.mJustDiscovered;
        this.mHearingAidInfo = cachedBluetoothDevice.mHearingAidInfo;
        this.mConnectAttempted = cachedBluetoothDevice.mConnectAttempted;
        this.mIsAclConnectedBrEdr = cachedBluetoothDevice.mIsAclConnectedBrEdr;
        this.mIsAclConnectedLe = cachedBluetoothDevice.mIsAclConnectedLe;
        updateProfiles();
        fetchActiveDevices();
        dispatchAttributesChanged();
        cachedBluetoothDevice.release();
        cachedBluetoothDevice.mDevice = bluetoothDevice;
        cachedBluetoothDevice.mRssi = s;
        cachedBluetoothDevice.mJustDiscovered = z;
        cachedBluetoothDevice.mHearingAidInfo = hearingAidInfo;
        cachedBluetoothDevice.mConnectAttempted = j;
        cachedBluetoothDevice.mIsAclConnectedBrEdr = z2;
        cachedBluetoothDevice.mIsAclConnectedLe = z3;
        cachedBluetoothDevice.updateProfiles();
        cachedBluetoothDevice.fetchActiveDevices();
        cachedBluetoothDevice.dispatchAttributesChanged();
        ((ConcurrentHashMap.KeySetView) this.mMemberDevices).add(cachedBluetoothDevice);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedBluetoothDevice{anonymizedAddress=");
        sb.append(this.mDevice.getAnonymizedAddress());
        sb.append(", name=");
        sb.append(getName());
        sb.append(", groupId=");
        sb.append(this.mGroupId);
        sb.append(", member=");
        sb.append(this.mMemberDevices);
        if (isHearingDevice()) {
            sb.append(", hearingAidInfo=");
            sb.append(this.mHearingAidInfo);
            sb.append(", subDevice=");
            sb.append(this.mSubDevice);
        }
        sb.append("}");
        return sb.toString();
    }

    public final void unpair() {
        BluetoothDevice bluetoothDevice;
        int bondState = getBondState();
        if (bondState == 11) {
            this.mDevice.cancelBondProcess();
        }
        if (bondState == 10 || (bluetoothDevice = this.mDevice) == null) {
            return;
        }
        this.mUnpairing = true;
        HashSet hashSet = new HashSet();
        hashSet.add(bluetoothDevice);
        if (getGroupId() != -1) {
            Iterator<CachedBluetoothDevice> it = getMemberDevice().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getDevice());
            }
        }
        removeBroadcastSource(hashSet);
        if (bluetoothDevice.removeBond()) {
            this.mDrawableCache.evictAll();
            Log.d("CachedBluetoothDevice", "Command sent successfully:REMOVE_BOND ".concat("Address:" + this.mDevice));
        }
    }

    public final void unregisterCallback(Callback callback) {
        ((CopyOnWriteArrayList) this.mCallbacks).remove(callback);
        this.mCallbackExecutorMap.remove(callback);
        if (((CopyOnWriteArrayList) this.mCallbacks).isEmpty() && this.mCallbackExecutorMap.isEmpty()) {
            unregisterMainDeviceBatteryMetadataListener();
        }
    }

    public final void unregisterMainDeviceBatteryMetadataListener() {
        if (this.mIsListeningBatteryChange) {
            try {
                if (this.mLocalAdapter.removeOnMetadataChangedListener(this.mDevice, this.mBatteryMetadataListener)) {
                    this.mIsListeningBatteryChange = false;
                    return;
                }
                Log.e("CachedBluetoothDevice", this.mDevice.getAnonymizedAddress() + ": remove battery metadata listener failed");
            } catch (IllegalArgumentException unused) {
                Log.e("CachedBluetoothDevice", "No metadata listener registered for device " + this.mDevice.getAnonymizedAddress());
            }
        }
    }

    public final void updatePreferredTransport() {
        LeAudioProfile leAudioProfile = (LeAudioProfile) this.mProfiles.stream().filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(2)).findFirst().orElse(null);
        HidProfile hidProfile = (HidProfile) this.mProfiles.stream().filter(new CachedBluetoothDevice$$ExternalSyntheticLambda2(3)).findFirst().orElse(null);
        if (leAudioProfile == null || hidProfile == null) {
            return;
        }
        BluetoothDevice bluetoothDevice = this.mDevice;
        int i = leAudioProfile.isEnabled(bluetoothDevice) ? 2 : 1;
        BluetoothHidHost bluetoothHidHost = hidProfile.mService;
        if (bluetoothHidHost != null ? bluetoothHidHost.setPreferredTransport(bluetoothDevice, i) : false) {
            return;
        }
        Log.w("CachedBluetoothDevice", "Fail to set preferred transport");
    }

    public final void updateProfiles() {
        ParcelUuid[] uuids = this.mDevice.getUuids();
        if (uuids == null) {
            return;
        }
        List uuidsList = this.mLocalAdapter.getUuidsList();
        ParcelUuid[] parcelUuidArr = new ParcelUuid[uuidsList.size()];
        uuidsList.toArray(parcelUuidArr);
        if (this.mDevice.getBondState() == 12 && BluetoothUuid.containsAnyUuid(this.mDevice.getUuids(), PbapServerProfile.PBAB_CLIENT_UUIDS)) {
            this.mDevice.getPhonebookAccessPermission();
        }
        synchronized (this.mProfileLock) {
            this.mProfileManager.updateProfiles(uuids, parcelUuidArr, this.mProfiles, this.mRemovedProfiles, this.mLocalNapRoleConnected, this.mDevice);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getConnectionSummary() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.CachedBluetoothDevice.getConnectionSummary():java.lang.String");
    }
}
