package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothCsipSetCoordinator;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapClient;
import android.bluetooth.BluetoothHearingAid;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothPbap;
import android.bluetooth.BluetoothUuid;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.ParcelUuid;
import android.util.Log;
import com.android.internal.util.ArrayUtils;
import com.android.internal.util.CollectionUtils;
import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.A2dpSinkProfile;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.CsipSetCoordinatorProfile;
import com.android.settingslib.bluetooth.HeadsetProfile;
import com.android.settingslib.bluetooth.HearingAidInfo;
import com.android.settingslib.bluetooth.HearingAidProfile;
import com.android.settingslib.bluetooth.HfpClientProfile;
import com.android.settingslib.bluetooth.HidDeviceProfile;
import com.android.settingslib.bluetooth.HidProfile;
import com.android.settingslib.bluetooth.MapClientProfile;
import com.android.settingslib.bluetooth.MapProfile;
import com.android.settingslib.bluetooth.PanProfile;
import com.android.settingslib.bluetooth.PbapClientProfile;
import com.android.settingslib.bluetooth.PbapServerProfile;
import com.android.settingslib.bluetooth.SapProfile;
import com.android.settingslib.bluetooth.VolumeControlProfile;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceStatsLogUtils;
import com.android.settingslib.utils.ThreadUtils;
import com.oplus.content.OplusFeatureConfigManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalBluetoothProfileManager {
    public static final ParcelUuid ANDROID_HEADTRACKER_UUID = ParcelUuid.fromString("109b862f-50e3-45cc-8ea1-ac62de4846d1");
    public A2dpProfile mA2dpProfile;
    public A2dpSinkProfile mA2dpSinkProfile;
    public Context mContext;
    public CsipSetCoordinatorProfile mCsipSetCoordinatorProfile;
    public CachedBluetoothDeviceManager mDeviceManager;
    public BluetoothEventManager mEventManager;
    public HapClientProfile mHapClientProfile;
    public HeadsetProfile mHeadsetProfile;
    public HearingAidProfile mHearingAidProfile;
    public HfpClientProfile mHfpClientProfile;
    public HidDeviceProfile mHidDeviceProfile;
    public HidProfile mHidProfile;
    public LocalBluetoothLeBroadcast mLeAudioBroadcast;
    public LocalBluetoothLeBroadcastAssistant mLeAudioBroadcastAssistant;
    public LeAudioProfile mLeAudioProfile;
    public MapClientProfile mMapClientProfile;
    public MapProfile mMapProfile;
    public OppProfile mOppProfile;
    public PanProfile mPanProfile;
    public PbapClientProfile mPbapClientProfile;
    public PbapServerProfile mPbapProfile;
    public Handler mProfileHandler;
    public Map mProfileNameMap;
    public SapProfile mSapProfile;
    public Collection mServiceListeners;
    public VolumeControlProfile mVolumeControlProfile;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class HeadsetStateChangeHandler extends StateChangedHandler {
        public String mAudioChangeAction;
        public int mAudioDisconnectedState;

        @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.StateChangedHandler
        public final void onReceiveInternal(Intent intent, CachedBluetoothDevice cachedBluetoothDevice) {
            if (!this.mAudioChangeAction.equals(intent.getAction())) {
                super.onReceiveInternal(intent, cachedBluetoothDevice);
                return;
            }
            if (intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0) != this.mAudioDisconnectedState) {
                cachedBluetoothDevice.onProfileStateChanged(this.mProfile, 2);
            }
            cachedBluetoothDevice.refresh();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class PanStateChangedHandler extends StateChangedHandler {
        @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.StateChangedHandler, com.android.settingslib.bluetooth.BluetoothEventManager.Handler
        public final void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            ((PanProfile) this.mProfile).mDeviceRoleMap.put(bluetoothDevice, Integer.valueOf(intent.getIntExtra("android.bluetooth.pan.extra.LOCAL_ROLE", 0)));
            super.onReceive(context, intent, bluetoothDevice);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ServiceListener {
        void onServiceConnected();

        void onServiceDisconnected();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public class StateChangedHandler implements BluetoothEventManager.Handler {
        public final LocalBluetoothProfile mProfile;

        public StateChangedHandler(LocalBluetoothProfile localBluetoothProfile) {
            this.mProfile = localBluetoothProfile;
        }

        @Override // com.android.settingslib.bluetooth.BluetoothEventManager.Handler
        public void onReceive(Context context, Intent intent, BluetoothDevice bluetoothDevice) {
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = LocalBluetoothProfileManager.this.mDeviceManager;
            CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.findDevice(bluetoothDevice);
            if (cachedBluetoothDeviceFindDevice == null) {
                Log.w("LocalBluetoothProfileManager", "StateChangedHandler found new device: " + bluetoothDevice);
                cachedBluetoothDeviceFindDevice = cachedBluetoothDeviceManager.addDevice(bluetoothDevice);
            }
            onReceiveInternal(intent, cachedBluetoothDeviceFindDevice);
        }

        public void onReceiveInternal(Intent intent, CachedBluetoothDevice cachedBluetoothDevice) {
            boolean zUpdateRelationshipOfGroupDevices;
            int deviceSide;
            int deviceMode;
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
            int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", 0);
            boolean z = true;
            if (intExtra == 0 && intExtra2 == 1) {
                Log.i("LocalBluetoothProfileManager", "Failed to connect " + this.mProfile + " device");
            }
            boolean z2 = LocalBluetoothProfileManager.this.getHearingAidProfile() != null && (this.mProfile instanceof HearingAidProfile);
            boolean z3 = (LocalBluetoothProfileManager.this.getHapClientProfile() != null && (this.mProfile instanceof HapClientProfile)) || (LocalBluetoothProfileManager.this.getLeAudioProfile() != null && (this.mProfile instanceof LeAudioProfile));
            boolean z4 = LocalBluetoothProfileManager.this.getCsipSetCoordinatorProfile() != null && (this.mProfile instanceof CsipSetCoordinatorProfile);
            if (z2 && intExtra == 2) {
                Log.d("LocalBluetoothProfileManager", "onReceive, hearing aid profile connected, check hisyncid");
                if (cachedBluetoothDevice.getHiSyncId() == 0) {
                    HearingAidProfile hearingAidProfile = LocalBluetoothProfileManager.this.getHearingAidProfile();
                    BluetoothDevice device = cachedBluetoothDevice.getDevice();
                    BluetoothHearingAid bluetoothHearingAid = hearingAidProfile.mService;
                    long hiSyncId = (bluetoothHearingAid == null || device == null) ? 0L : bluetoothHearingAid.getHiSyncId(device);
                    if (hiSyncId != 0) {
                        BluetoothDevice device2 = cachedBluetoothDevice.getDevice();
                        HearingAidInfo.Builder builder = new HearingAidInfo.Builder();
                        BluetoothHearingAid bluetoothHearingAid2 = LocalBluetoothProfileManager.this.getHearingAidProfile().mService;
                        if (bluetoothHearingAid2 == null) {
                            Log.w("HearingAidProfile", "Proxy not attached to HearingAidService");
                            deviceSide = -1;
                        } else {
                            deviceSide = bluetoothHearingAid2.getDeviceSide(device2);
                        }
                        HearingAidInfo.Builder ashaDeviceSide = builder.setAshaDeviceSide(deviceSide);
                        BluetoothHearingAid bluetoothHearingAid3 = LocalBluetoothProfileManager.this.getHearingAidProfile().mService;
                        if (bluetoothHearingAid3 == null) {
                            Log.w("HearingAidProfile", "Proxy not attached to HearingAidService");
                            deviceMode = -1;
                        } else {
                            deviceMode = bluetoothHearingAid3.getDeviceMode(device2);
                        }
                        cachedBluetoothDevice.setHearingAidInfo(ashaDeviceSide.setAshaDeviceMode(deviceMode).setHiSyncId(hiSyncId).build());
                    }
                }
                HearingDeviceStatsLogUtils.logHearingAidInfo(cachedBluetoothDevice);
            }
            if (z3 && intExtra == 2) {
                Log.d("LocalBluetoothProfileManager", "onReceive, hap/lea profile connected, check hearing aid info");
                HapClientProfile hapClientProfile = cachedBluetoothDevice.mProfileManager.getHapClientProfile();
                if (hapClientProfile != null && hapClientProfile.getConnectionStatus(cachedBluetoothDevice.mDevice) == 2 && cachedBluetoothDevice.isConnectedLeAudioDevice()) {
                    BluetoothDevice device3 = cachedBluetoothDevice.getDevice();
                    HearingAidInfo.Builder builder2 = new HearingAidInfo.Builder();
                    BluetoothLeAudio bluetoothLeAudio = LocalBluetoothProfileManager.this.getLeAudioProfile().mService;
                    HearingAidInfo.Builder leAudioLocation = builder2.setLeAudioLocation((bluetoothLeAudio == null || device3 == null) ? 0 : bluetoothLeAudio.getAudioLocation(device3));
                    BluetoothHapClient bluetoothHapClient = LocalBluetoothProfileManager.this.getHapClientProfile().mService;
                    cachedBluetoothDevice.setHearingAidInfo(leAudioLocation.setHapDeviceType(bluetoothHapClient == null ? -1 : bluetoothHapClient.getHearingAidType(device3)).build());
                    HearingDeviceStatsLogUtils.logHearingAidInfo(cachedBluetoothDevice);
                }
            }
            if (z4 && intExtra == 2) {
                Log.d("LocalBluetoothProfileManager", "onReceive, csip profile connected, check group id");
                if (cachedBluetoothDevice.getGroupId() == -1) {
                    CsipSetCoordinatorProfile csipSetCoordinatorProfile = LocalBluetoothProfileManager.this.getCsipSetCoordinatorProfile();
                    BluetoothDevice device4 = cachedBluetoothDevice.getDevice();
                    BluetoothCsipSetCoordinator bluetoothCsipSetCoordinator = csipSetCoordinatorProfile.mService;
                    Map groupUuidMapByDevice = (bluetoothCsipSetCoordinator == null || device4 == null) ? null : bluetoothCsipSetCoordinator.getGroupUuidMapByDevice(device4);
                    Log.d("LocalBluetoothProfileManager", "csip group uuid map = " + groupUuidMapByDevice);
                    if (groupUuidMapByDevice != null) {
                        Iterator it = groupUuidMapByDevice.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (((ParcelUuid) entry.getValue()).equals(BluetoothUuid.CAP)) {
                                cachedBluetoothDevice.setGroupId(((Integer) entry.getKey()).intValue());
                                break;
                            }
                        }
                    }
                }
            }
            if (Set.of(21, 28, 22, 25).contains(Integer.valueOf(this.mProfile.getProfileId()))) {
                CachedBluetoothDeviceManager cachedBluetoothDeviceManager = LocalBluetoothProfileManager.this.mDeviceManager;
                synchronized (cachedBluetoothDeviceManager) {
                    if (cachedBluetoothDevice.isHearingDevice()) {
                        cachedBluetoothDeviceManager.mHearingAidDeviceManager.notifyDevicesConnectionStatusChanged();
                    }
                }
            }
            cachedBluetoothDevice.onProfileStateChanged(this.mProfile, intExtra);
            if (cachedBluetoothDevice.getHiSyncId() != 0 || cachedBluetoothDevice.getGroupId() != -1) {
                CachedBluetoothDeviceManager cachedBluetoothDeviceManager2 = LocalBluetoothProfileManager.this.mDeviceManager;
                int profileId = this.mProfile.getProfileId();
                synchronized (cachedBluetoothDeviceManager2) {
                    if ((profileId == 28 || profileId == 21 || profileId == 25) && intExtra == 2) {
                        cachedBluetoothDeviceManager2.mHearingAidDeviceManager.syncDeviceIfNeeded(cachedBluetoothDevice);
                    }
                }
                CachedBluetoothDeviceManager cachedBluetoothDeviceManager3 = LocalBluetoothProfileManager.this.mDeviceManager;
                int profileId2 = this.mProfile.getProfileId();
                synchronized (cachedBluetoothDeviceManager3) {
                    if (profileId2 == 21) {
                        zUpdateRelationshipOfGroupDevices = cachedBluetoothDeviceManager3.mHearingAidDeviceManager.onProfileConnectionStateChangedIfProcessed(cachedBluetoothDevice, intExtra);
                    } else if (profileId2 == 1 || profileId2 == 2 || profileId2 == 22 || profileId2 == 25) {
                        CsipDeviceManager csipDeviceManager = cachedBluetoothDeviceManager3.mCsipDeviceManager;
                        csipDeviceManager.getClass();
                        CsipDeviceManager.log("onProfileConnectionStateChangedIfProcessed: " + cachedBluetoothDevice + ", state: " + intExtra);
                        zUpdateRelationshipOfGroupDevices = (intExtra == 2 || intExtra == 0) ? csipDeviceManager.updateRelationshipOfGroupDevices(cachedBluetoothDevice.getGroupId()) : false;
                    } else {
                        zUpdateRelationshipOfGroupDevices = false;
                    }
                }
                z = true ^ zUpdateRelationshipOfGroupDevices;
            }
            if (z) {
                Log.d("LocalBluetoothProfileManager", "needDispatchProfileConnectionState");
                cachedBluetoothDevice.refresh();
                BluetoothEventManager bluetoothEventManager = LocalBluetoothProfileManager.this.mEventManager;
                int profileId3 = this.mProfile.getProfileId();
                Iterator it2 = ((CopyOnWriteArrayList) bluetoothEventManager.mCallbacks).iterator();
                while (it2.hasNext()) {
                    ((BluetoothCallback) it2.next()).onProfileConnectionStateChanged(cachedBluetoothDevice, intExtra, profileId3);
                }
                if (bluetoothEventManager.mIsWorkProfile) {
                    Log.d("BluetoothEventManager", "Skip profileConnectionStateChanged for audio sharing, work profile");
                    return;
                }
                LocalBluetoothManager localBluetoothManager = bluetoothEventManager.mBtManager;
                LocalBluetoothLeBroadcast leAudioBroadcastProfile = localBluetoothManager == null ? null : localBluetoothManager.getProfileManager().getLeAudioBroadcastProfile();
                if (leAudioBroadcastProfile == null || intExtra != 2) {
                    return;
                }
                Log.d("BluetoothEventManager", "dispatchProfileConnectionStateChanged to local broadcast profile");
                BluetoothEventManager$$ExternalSyntheticLambda2 bluetoothEventManager$$ExternalSyntheticLambda2 = new BluetoothEventManager$$ExternalSyntheticLambda2();
                bluetoothEventManager$$ExternalSyntheticLambda2.f$0 = bluetoothEventManager;
                bluetoothEventManager$$ExternalSyntheticLambda2.f$1 = leAudioBroadcastProfile;
                bluetoothEventManager$$ExternalSyntheticLambda2.f$2 = cachedBluetoothDevice;
                bluetoothEventManager$$ExternalSyntheticLambda2.f$3 = profileId3;
                VarHandle.storeStoreFence();
                ThreadUtils.postOnBackgroundThread(bluetoothEventManager$$ExternalSyntheticLambda2);
            }
        }
    }

    public final void addProfile(LocalBluetoothProfile localBluetoothProfile, String str, String str2) {
        this.mEventManager.addProfileHandler(str2, new StateChangedHandler(localBluetoothProfile));
        this.mProfileNameMap.put(str, localBluetoothProfile);
    }

    public final void callServiceConnectedListeners() {
        ArrayList arrayList = new ArrayList(this.mServiceListeners);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ServiceListener) obj).onServiceConnected();
        }
    }

    public final void callServiceDisconnectedListeners() {
        ArrayList arrayList = new ArrayList(this.mServiceListeners);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ServiceListener) obj).onServiceDisconnected();
        }
    }

    public A2dpProfile getA2dpProfile() {
        return this.mA2dpProfile;
    }

    public A2dpSinkProfile getA2dpSinkProfile() {
        A2dpSinkProfile a2dpSinkProfile = this.mA2dpSinkProfile;
        if (a2dpSinkProfile == null || !a2dpSinkProfile.mIsProfileReady) {
            return null;
        }
        return a2dpSinkProfile;
    }

    public CsipSetCoordinatorProfile getCsipSetCoordinatorProfile() {
        return this.mCsipSetCoordinatorProfile;
    }

    public HapClientProfile getHapClientProfile() {
        return this.mHapClientProfile;
    }

    public HeadsetProfile getHeadsetProfile() {
        return this.mHeadsetProfile;
    }

    public HearingAidProfile getHearingAidProfile() {
        return this.mHearingAidProfile;
    }

    public HfpClientProfile getHfpClientProfile() {
        HfpClientProfile hfpClientProfile = this.mHfpClientProfile;
        if (hfpClientProfile == null || !hfpClientProfile.mIsProfileReady) {
            return null;
        }
        return hfpClientProfile;
    }

    public HidDeviceProfile getHidDeviceProfile() {
        return this.mHidDeviceProfile;
    }

    public HidProfile getHidProfile() {
        return this.mHidProfile;
    }

    public LocalBluetoothLeBroadcastAssistant getLeAudioBroadcastAssistantProfile() {
        return this.mLeAudioBroadcastAssistant;
    }

    public LocalBluetoothLeBroadcast getLeAudioBroadcastProfile() {
        return this.mLeAudioBroadcast;
    }

    public LeAudioProfile getLeAudioProfile() {
        return this.mLeAudioProfile;
    }

    public MapClientProfile getMapClientProfile() {
        return this.mMapClientProfile;
    }

    public MapProfile getMapProfile() {
        return this.mMapProfile;
    }

    public PbapClientProfile getPbapClientProfile() {
        return this.mPbapClientProfile;
    }

    public PbapServerProfile getPbapProfile() {
        return this.mPbapProfile;
    }

    public SapProfile getSapProfile() {
        return this.mSapProfile;
    }

    public VolumeControlProfile getVolumeControlProfile() {
        return this.mVolumeControlProfile;
    }

    public final synchronized void updateLocalProfiles() {
        List supportedProfiles = BluetoothAdapter.getDefaultAdapter().getSupportedProfiles();
        if (CollectionUtils.isEmpty(supportedProfiles)) {
            Log.d("LocalBluetoothProfileManager", "supportedList is null");
            return;
        }
        if (this.mA2dpProfile == null && supportedProfiles.contains(2)) {
            Log.d("LocalBluetoothProfileManager", "Adding local A2DP profile");
            Context context = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.mDeviceManager;
            Handler handler = this.mProfileHandler;
            A2dpProfile a2dpProfile = new A2dpProfile();
            a2dpProfile.mDeviceManager = cachedBluetoothDeviceManager;
            a2dpProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            a2dpProfile.mBluetoothAdapter = defaultAdapter;
            A2dpProfile.A2dpServiceListener a2dpServiceListener = new A2dpProfile.A2dpServiceListener();
            a2dpServiceListener.this$0 = a2dpProfile;
            VarHandle.storeStoreFence();
            defaultAdapter.getProfileProxy(context, new BluetoothProfileListenerProxy(a2dpServiceListener, handler), 2);
            VarHandle.storeStoreFence();
            this.mA2dpProfile = a2dpProfile;
            addProfile(a2dpProfile, "A2DP", "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mA2dpSinkProfile == null && supportedProfiles.contains(11)) {
            Log.d("LocalBluetoothProfileManager", "Adding local A2DP SINK profile");
            Context context2 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager2 = this.mDeviceManager;
            Handler handler2 = this.mProfileHandler;
            A2dpSinkProfile a2dpSinkProfile = new A2dpSinkProfile();
            a2dpSinkProfile.mDeviceManager = cachedBluetoothDeviceManager2;
            BluetoothAdapter defaultAdapter2 = BluetoothAdapter.getDefaultAdapter();
            A2dpSinkProfile.A2dpSinkServiceListener a2dpSinkServiceListener = new A2dpSinkProfile.A2dpSinkServiceListener();
            a2dpSinkServiceListener.this$0 = a2dpSinkProfile;
            VarHandle.storeStoreFence();
            defaultAdapter2.getProfileProxy(context2, new BluetoothProfileListenerProxy(a2dpSinkServiceListener, handler2), 11);
            VarHandle.storeStoreFence();
            this.mA2dpSinkProfile = a2dpSinkProfile;
            addProfile(a2dpSinkProfile, "A2DPSink", "android.bluetooth.a2dp-sink.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mHeadsetProfile == null && supportedProfiles.contains(1)) {
            Log.d("LocalBluetoothProfileManager", "Adding local HEADSET profile");
            Context context3 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager3 = this.mDeviceManager;
            Handler handler3 = this.mProfileHandler;
            HeadsetProfile headsetProfile = new HeadsetProfile();
            headsetProfile.mDeviceManager = cachedBluetoothDeviceManager3;
            headsetProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter3 = BluetoothAdapter.getDefaultAdapter();
            headsetProfile.mBluetoothAdapter = defaultAdapter3;
            HeadsetProfile.HeadsetServiceListener headsetServiceListener = new HeadsetProfile.HeadsetServiceListener();
            headsetServiceListener.this$0 = headsetProfile;
            VarHandle.storeStoreFence();
            defaultAdapter3.getProfileProxy(context3, new BluetoothProfileListenerProxy(headsetServiceListener, handler3), 1);
            VarHandle.storeStoreFence();
            this.mHeadsetProfile = headsetProfile;
            HeadsetStateChangeHandler headsetStateChangeHandler = new HeadsetStateChangeHandler(headsetProfile);
            headsetStateChangeHandler.mAudioChangeAction = "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED";
            headsetStateChangeHandler.mAudioDisconnectedState = 10;
            VarHandle.storeStoreFence();
            BluetoothEventManager bluetoothEventManager = this.mEventManager;
            bluetoothEventManager.addProfileHandler("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED", headsetStateChangeHandler);
            bluetoothEventManager.addProfileHandler("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED", headsetStateChangeHandler);
            this.mProfileNameMap.put("HEADSET", headsetProfile);
        }
        if (this.mHfpClientProfile == null && (supportedProfiles.contains(16) || OplusFeatureConfigManager.getInstacne().hasFeature("oplus.software.radio.hfp_comm_shared_support"))) {
            Log.d("LocalBluetoothProfileManager", "Adding local HfpClient profile");
            Context context4 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager4 = this.mDeviceManager;
            Handler handler4 = this.mProfileHandler;
            HfpClientProfile hfpClientProfile = new HfpClientProfile();
            hfpClientProfile.mDeviceManager = cachedBluetoothDeviceManager4;
            BluetoothAdapter defaultAdapter4 = BluetoothAdapter.getDefaultAdapter();
            HfpClientProfile.HfpClientServiceListener hfpClientServiceListener = new HfpClientProfile.HfpClientServiceListener();
            hfpClientServiceListener.this$0 = hfpClientProfile;
            VarHandle.storeStoreFence();
            defaultAdapter4.getProfileProxy(context4, new BluetoothProfileListenerProxy(hfpClientServiceListener, handler4), 16);
            VarHandle.storeStoreFence();
            this.mHfpClientProfile = hfpClientProfile;
            addProfile(hfpClientProfile, "HEADSET_CLIENT", "android.bluetooth.headsetclient.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mMapClientProfile == null && supportedProfiles.contains(18)) {
            Log.d("LocalBluetoothProfileManager", "Adding local MAP CLIENT profile");
            Context context5 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager5 = this.mDeviceManager;
            Handler handler5 = this.mProfileHandler;
            MapClientProfile mapClientProfile = new MapClientProfile();
            mapClientProfile.mDeviceManager = cachedBluetoothDeviceManager5;
            mapClientProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter5 = BluetoothAdapter.getDefaultAdapter();
            MapClientProfile.MapClientServiceListener mapClientServiceListener = new MapClientProfile.MapClientServiceListener();
            mapClientServiceListener.this$0 = mapClientProfile;
            VarHandle.storeStoreFence();
            defaultAdapter5.getProfileProxy(context5, new BluetoothProfileListenerProxy(mapClientServiceListener, handler5), 18);
            VarHandle.storeStoreFence();
            this.mMapClientProfile = mapClientProfile;
            addProfile(mapClientProfile, "MAP Client", "android.bluetooth.mapmce.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mMapProfile == null && supportedProfiles.contains(9)) {
            Log.d("LocalBluetoothProfileManager", "Adding local MAP profile");
            Context context6 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager6 = this.mDeviceManager;
            Handler handler6 = this.mProfileHandler;
            MapProfile mapProfile = new MapProfile();
            mapProfile.mDeviceManager = cachedBluetoothDeviceManager6;
            mapProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter6 = BluetoothAdapter.getDefaultAdapter();
            MapProfile.MapServiceListener mapServiceListener = new MapProfile.MapServiceListener();
            mapServiceListener.this$0 = mapProfile;
            VarHandle.storeStoreFence();
            defaultAdapter6.getProfileProxy(context6, new BluetoothProfileListenerProxy(mapServiceListener, handler6), 9);
            VarHandle.storeStoreFence();
            this.mMapProfile = mapProfile;
            addProfile(mapProfile, "MAP", "android.bluetooth.map.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mOppProfile == null && supportedProfiles.contains(20)) {
            Log.d("LocalBluetoothProfileManager", "Adding local OPP profile");
            OppProfile oppProfile = new OppProfile();
            this.mOppProfile = oppProfile;
            this.mProfileNameMap.put("OPP", oppProfile);
        }
        if (this.mHearingAidProfile == null && supportedProfiles.contains(21)) {
            Log.d("LocalBluetoothProfileManager", "Adding local Hearing Aid profile");
            Context context7 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager7 = this.mDeviceManager;
            Handler handler7 = this.mProfileHandler;
            HearingAidProfile hearingAidProfile = new HearingAidProfile();
            hearingAidProfile.mContext = context7;
            hearingAidProfile.mDeviceManager = cachedBluetoothDeviceManager7;
            hearingAidProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter7 = BluetoothAdapter.getDefaultAdapter();
            hearingAidProfile.mBluetoothAdapter = defaultAdapter7;
            HearingAidProfile.HearingAidServiceListener hearingAidServiceListener = new HearingAidProfile.HearingAidServiceListener();
            hearingAidServiceListener.this$0 = hearingAidProfile;
            VarHandle.storeStoreFence();
            defaultAdapter7.getProfileProxy(context7, new BluetoothProfileListenerProxy(hearingAidServiceListener, handler7), 21);
            VarHandle.storeStoreFence();
            this.mHearingAidProfile = hearingAidProfile;
            addProfile(hearingAidProfile, "HearingAid", "android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mHapClientProfile == null && supportedProfiles.contains(28)) {
            Log.d("LocalBluetoothProfileManager", "Adding local HAP_CLIENT profile");
            HapClientProfile hapClientProfile = new HapClientProfile(this.mContext, this.mDeviceManager, this, this.mProfileHandler);
            this.mHapClientProfile = hapClientProfile;
            addProfile(hapClientProfile, "HapClient", "android.bluetooth.action.HAP_CONNECTION_STATE_CHANGED");
        }
        if (this.mHidProfile == null && supportedProfiles.contains(4)) {
            Log.d("LocalBluetoothProfileManager", "Adding local HID_HOST profile");
            Context context8 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager8 = this.mDeviceManager;
            Handler handler8 = this.mProfileHandler;
            HidProfile hidProfile = new HidProfile();
            hidProfile.mDeviceManager = cachedBluetoothDeviceManager8;
            BluetoothAdapter defaultAdapter8 = BluetoothAdapter.getDefaultAdapter();
            HidProfile.HidHostServiceListener hidHostServiceListener = new HidProfile.HidHostServiceListener();
            hidHostServiceListener.this$0 = hidProfile;
            VarHandle.storeStoreFence();
            defaultAdapter8.getProfileProxy(context8, new BluetoothProfileListenerProxy(hidHostServiceListener, handler8), 4);
            VarHandle.storeStoreFence();
            this.mHidProfile = hidProfile;
            addProfile(hidProfile, "HID", "android.bluetooth.input.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mHidDeviceProfile == null && supportedProfiles.contains(19)) {
            Log.d("LocalBluetoothProfileManager", "Adding local HID_DEVICE profile");
            Context context9 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager9 = this.mDeviceManager;
            Handler handler9 = this.mProfileHandler;
            HidDeviceProfile hidDeviceProfile = new HidDeviceProfile();
            hidDeviceProfile.mDeviceManager = cachedBluetoothDeviceManager9;
            BluetoothAdapter defaultAdapter9 = BluetoothAdapter.getDefaultAdapter();
            HidDeviceProfile.HidDeviceServiceListener hidDeviceServiceListener = new HidDeviceProfile.HidDeviceServiceListener();
            hidDeviceServiceListener.this$0 = hidDeviceProfile;
            VarHandle.storeStoreFence();
            defaultAdapter9.getProfileProxy(context9, new BluetoothProfileListenerProxy(hidDeviceServiceListener, handler9), 19);
            VarHandle.storeStoreFence();
            this.mHidDeviceProfile = hidDeviceProfile;
            addProfile(hidDeviceProfile, "HID DEVICE", "android.bluetooth.hiddevice.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mPanProfile == null && supportedProfiles.contains(5)) {
            Log.d("LocalBluetoothProfileManager", "Adding local PAN profile");
            Context context10 = this.mContext;
            PanProfile panProfile = new PanProfile();
            panProfile.mDeviceRoleMap = new HashMap();
            BluetoothAdapter defaultAdapter10 = BluetoothAdapter.getDefaultAdapter();
            PanProfile.PanServiceListener panServiceListener = new PanProfile.PanServiceListener();
            panServiceListener.this$0 = panProfile;
            VarHandle.storeStoreFence();
            defaultAdapter10.getProfileProxy(context10, panServiceListener, 5);
            VarHandle.storeStoreFence();
            this.mPanProfile = panProfile;
            this.mEventManager.addProfileHandler("android.bluetooth.pan.profile.action.CONNECTION_STATE_CHANGED", new PanStateChangedHandler(panProfile));
            this.mProfileNameMap.put("PAN", panProfile);
        }
        if (this.mPbapProfile == null && supportedProfiles.contains(6)) {
            Log.d("LocalBluetoothProfileManager", "Adding local PBAP profile");
            Context context11 = this.mContext;
            PbapServerProfile pbapServerProfile = new PbapServerProfile();
            BluetoothAdapter defaultAdapter11 = BluetoothAdapter.getDefaultAdapter();
            PbapServerProfile.PbapServiceListener pbapServiceListener = new PbapServerProfile.PbapServiceListener();
            pbapServiceListener.this$0 = pbapServerProfile;
            VarHandle.storeStoreFence();
            defaultAdapter11.getProfileProxy(context11, pbapServiceListener, 6);
            this.mPbapProfile = pbapServerProfile;
            addProfile(pbapServerProfile, PbapServerProfile.NAME, "android.bluetooth.pbap.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mPbapClientProfile == null && supportedProfiles.contains(17)) {
            Log.d("LocalBluetoothProfileManager", "Adding local PBAP Client profile");
            Context context12 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager10 = this.mDeviceManager;
            Handler handler10 = this.mProfileHandler;
            PbapClientProfile pbapClientProfile = new PbapClientProfile();
            pbapClientProfile.mDeviceManager = cachedBluetoothDeviceManager10;
            BluetoothAdapter defaultAdapter12 = BluetoothAdapter.getDefaultAdapter();
            PbapClientProfile.PbapClientServiceListener pbapClientServiceListener = new PbapClientProfile.PbapClientServiceListener();
            pbapClientServiceListener.this$0 = pbapClientProfile;
            VarHandle.storeStoreFence();
            defaultAdapter12.getProfileProxy(context12, new BluetoothProfileListenerProxy(pbapClientServiceListener, handler10), 17);
            VarHandle.storeStoreFence();
            this.mPbapClientProfile = pbapClientProfile;
            addProfile(pbapClientProfile, "PbapClient", "android.bluetooth.pbapclient.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mSapProfile == null && supportedProfiles.contains(10)) {
            Log.d("LocalBluetoothProfileManager", "Adding local SAP profile");
            Context context13 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager11 = this.mDeviceManager;
            Handler handler11 = this.mProfileHandler;
            SapProfile sapProfile = new SapProfile();
            sapProfile.mDeviceManager = cachedBluetoothDeviceManager11;
            sapProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter13 = BluetoothAdapter.getDefaultAdapter();
            SapProfile.SapServiceListener sapServiceListener = new SapProfile.SapServiceListener();
            sapServiceListener.this$0 = sapProfile;
            VarHandle.storeStoreFence();
            defaultAdapter13.getProfileProxy(context13, new BluetoothProfileListenerProxy(sapServiceListener, handler11), 10);
            VarHandle.storeStoreFence();
            this.mSapProfile = sapProfile;
            addProfile(sapProfile, "SAP", "android.bluetooth.sap.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mVolumeControlProfile == null && supportedProfiles.contains(23)) {
            Log.d("LocalBluetoothProfileManager", "Adding local Volume Control profile");
            Context context14 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager12 = this.mDeviceManager;
            Handler handler12 = this.mProfileHandler;
            VolumeControlProfile volumeControlProfile = new VolumeControlProfile();
            volumeControlProfile.mDeviceManager = cachedBluetoothDeviceManager12;
            volumeControlProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter14 = BluetoothAdapter.getDefaultAdapter();
            VolumeControlProfile.VolumeControlProfileServiceListener volumeControlProfileServiceListener = new VolumeControlProfile.VolumeControlProfileServiceListener();
            volumeControlProfileServiceListener.this$0 = volumeControlProfile;
            VarHandle.storeStoreFence();
            defaultAdapter14.getProfileProxy(context14, new BluetoothProfileListenerProxy(volumeControlProfileServiceListener, handler12), 23);
            VarHandle.storeStoreFence();
            this.mVolumeControlProfile = volumeControlProfile;
            addProfile(volumeControlProfile, "VCP", "android.bluetooth.volume-control.profile.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mLeAudioProfile == null && supportedProfiles.contains(22)) {
            Log.d("LocalBluetoothProfileManager", "Adding local LE_AUDIO profile");
            LeAudioProfile leAudioProfile = new LeAudioProfile(this.mContext, this.mDeviceManager, this, this.mProfileHandler);
            this.mLeAudioProfile = leAudioProfile;
            addProfile(leAudioProfile, "LE_AUDIO", "android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED");
        }
        if (this.mLeAudioBroadcast == null && supportedProfiles.contains(26)) {
            Log.d("LocalBluetoothProfileManager", "Adding local LE_AUDIO_BROADCAST profile");
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast = new LocalBluetoothLeBroadcast(this.mContext, this.mProfileHandler, this);
            this.mLeAudioBroadcast = localBluetoothLeBroadcast;
            this.mProfileNameMap.put("LE_AUDIO_BROADCAST", localBluetoothLeBroadcast);
        }
        if (this.mLeAudioBroadcastAssistant == null && supportedProfiles.contains(29)) {
            Log.d("LocalBluetoothProfileManager", "Adding local LE_AUDIO_BROADCAST_ASSISTANT profile");
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = new LocalBluetoothLeBroadcastAssistant(this.mContext, this.mDeviceManager, this, this.mProfileHandler);
            this.mLeAudioBroadcastAssistant = localBluetoothLeBroadcastAssistant;
            addProfile(localBluetoothLeBroadcastAssistant, "LE_AUDIO_BROADCAST", "android.bluetooth.action.CONNECTION_STATE_CHANGED");
        }
        if (this.mCsipSetCoordinatorProfile == null && supportedProfiles.contains(25)) {
            Log.d("LocalBluetoothProfileManager", "Adding local CSIP set coordinator profile");
            Context context15 = this.mContext;
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager13 = this.mDeviceManager;
            Handler handler13 = this.mProfileHandler;
            CsipSetCoordinatorProfile csipSetCoordinatorProfile = new CsipSetCoordinatorProfile();
            csipSetCoordinatorProfile.mDeviceManager = cachedBluetoothDeviceManager13;
            csipSetCoordinatorProfile.mProfileManager = this;
            BluetoothAdapter defaultAdapter15 = BluetoothAdapter.getDefaultAdapter();
            CsipSetCoordinatorProfile.CoordinatedSetServiceListener coordinatedSetServiceListener = new CsipSetCoordinatorProfile.CoordinatedSetServiceListener();
            coordinatedSetServiceListener.this$0 = csipSetCoordinatorProfile;
            VarHandle.storeStoreFence();
            defaultAdapter15.getProfileProxy(context15, new BluetoothProfileListenerProxy(coordinatedSetServiceListener, handler13), 25);
            VarHandle.storeStoreFence();
            this.mCsipSetCoordinatorProfile = csipSetCoordinatorProfile;
            addProfile(csipSetCoordinatorProfile, "CSIP Set Coordinator", "android.bluetooth.action.CSIS_CONNECTION_STATE_CHANGED");
        }
        this.mEventManager.registerProfileIntentReceiver();
    }

    public final synchronized void updateProfiles(ParcelUuid[] parcelUuidArr, ParcelUuid[] parcelUuidArr2, Collection collection, Collection collection2, boolean z, BluetoothDevice bluetoothDevice) {
        HidProfile hidProfile;
        HearingAidProfile hearingAidProfile;
        OppProfile oppProfile;
        A2dpSinkProfile a2dpSinkProfile;
        A2dpProfile a2dpProfile;
        LeAudioProfile leAudioProfile;
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) collection2;
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(collection);
            Log.d("LocalBluetoothProfileManager", "Current Profiles" + collection.toString());
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) collection;
            copyOnWriteArrayList2.clear();
            if (ArrayUtils.contains(parcelUuidArr, BluetoothUuid.LE_AUDIO) && (leAudioProfile = this.mLeAudioProfile) != null) {
                copyOnWriteArrayList2.add(leAudioProfile);
                copyOnWriteArrayList.remove(this.mLeAudioProfile);
            }
            if (this.mHeadsetProfile != null && ((ArrayUtils.contains(parcelUuidArr2, BluetoothUuid.HSP_AG) && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HSP)) || (ArrayUtils.contains(parcelUuidArr2, BluetoothUuid.HFP_AG) && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HFP)))) {
                copyOnWriteArrayList2.add(this.mHeadsetProfile);
                copyOnWriteArrayList.remove(this.mHeadsetProfile);
            }
            if (this.mHfpClientProfile != null && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HFP_AG) && ArrayUtils.contains(parcelUuidArr2, BluetoothUuid.HFP)) {
                copyOnWriteArrayList2.add(this.mHfpClientProfile);
                copyOnWriteArrayList.remove(this.mHfpClientProfile);
            }
            if (BluetoothUuid.containsAnyUuid(parcelUuidArr, A2dpProfile.SINK_UUIDS) && (a2dpProfile = this.mA2dpProfile) != null) {
                copyOnWriteArrayList2.add(a2dpProfile);
                copyOnWriteArrayList.remove(this.mA2dpProfile);
            }
            if (BluetoothUuid.containsAnyUuid(parcelUuidArr, A2dpSinkProfile.SRC_UUIDS) && (a2dpSinkProfile = this.mA2dpSinkProfile) != null) {
                copyOnWriteArrayList2.add(a2dpSinkProfile);
                copyOnWriteArrayList.remove(this.mA2dpSinkProfile);
            }
            if (ArrayUtils.contains(parcelUuidArr, BluetoothUuid.OBEX_OBJECT_PUSH) && (oppProfile = this.mOppProfile) != null) {
                copyOnWriteArrayList2.add(oppProfile);
                copyOnWriteArrayList.remove(this.mOppProfile);
            }
            if ((ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HID) || ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HOGP) || ArrayUtils.contains(parcelUuidArr, ANDROID_HEADTRACKER_UUID)) && (hidProfile = this.mHidProfile) != null) {
                copyOnWriteArrayList2.add(hidProfile);
                copyOnWriteArrayList.remove(this.mHidProfile);
            }
            HidDeviceProfile hidDeviceProfile = this.mHidDeviceProfile;
            if (hidDeviceProfile != null && hidDeviceProfile.getConnectionStatus(bluetoothDevice) != 0) {
                copyOnWriteArrayList2.add(this.mHidDeviceProfile);
                copyOnWriteArrayList.remove(this.mHidDeviceProfile);
            }
            if (z) {
                Log.d("LocalBluetoothProfileManager", "Valid PAN-NAP connection exists.");
            }
            if ((ArrayUtils.contains(parcelUuidArr, BluetoothUuid.NAP) && this.mPanProfile != null) || z) {
                copyOnWriteArrayList2.add(this.mPanProfile);
                copyOnWriteArrayList.remove(this.mPanProfile);
            }
            MapProfile mapProfile = this.mMapProfile;
            if ((mapProfile != null && mapProfile.getConnectionStatus(bluetoothDevice) == 2) || copyOnWriteArrayList.contains(this.mMapProfile)) {
                copyOnWriteArrayList2.add(this.mMapProfile);
                copyOnWriteArrayList.remove(this.mMapProfile);
                this.mMapProfile.setEnabled(bluetoothDevice, true);
            }
            PbapServerProfile pbapServerProfile = this.mPbapProfile;
            if ((pbapServerProfile != null && pbapServerProfile.getConnectionStatus(bluetoothDevice) == 2) || copyOnWriteArrayList.contains(this.mPbapProfile)) {
                copyOnWriteArrayList2.add(this.mPbapProfile);
                copyOnWriteArrayList.remove(this.mPbapProfile);
                BluetoothPbap bluetoothPbap = this.mPbapProfile.mService;
            }
            if (this.mMapClientProfile != null && BluetoothUuid.containsAnyUuid(parcelUuidArr, MapClientProfile.UUIDS)) {
                copyOnWriteArrayList2.add(this.mMapClientProfile);
                copyOnWriteArrayList.remove(this.mMapClientProfile);
            }
            if (this.mPbapClientProfile != null && BluetoothUuid.containsAnyUuid(parcelUuidArr, PbapClientProfile.SRC_UUIDS)) {
                copyOnWriteArrayList2.add(this.mPbapClientProfile);
                copyOnWriteArrayList.remove(this.mPbapClientProfile);
            }
            if (ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HEARING_AID) && (hearingAidProfile = this.mHearingAidProfile) != null) {
                copyOnWriteArrayList2.add(hearingAidProfile);
                copyOnWriteArrayList.remove(this.mHearingAidProfile);
            }
            if (this.mHapClientProfile != null && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HAS)) {
                copyOnWriteArrayList2.add(this.mHapClientProfile);
                copyOnWriteArrayList.remove(this.mHapClientProfile);
            }
            if (this.mSapProfile != null && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.SAP)) {
                copyOnWriteArrayList2.add(this.mSapProfile);
                copyOnWriteArrayList.remove(this.mSapProfile);
            }
            if (this.mVolumeControlProfile != null && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.VOLUME_CONTROL)) {
                copyOnWriteArrayList2.add(this.mVolumeControlProfile);
                copyOnWriteArrayList.remove(this.mVolumeControlProfile);
            }
            if (this.mCsipSetCoordinatorProfile != null && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.COORDINATED_SET)) {
                copyOnWriteArrayList2.add(this.mCsipSetCoordinatorProfile);
                copyOnWriteArrayList.remove(this.mCsipSetCoordinatorProfile);
            }
            if (this.mHapClientProfile != null && ArrayUtils.contains(parcelUuidArr, BluetoothUuid.HAS)) {
                copyOnWriteArrayList2.add(this.mHapClientProfile);
                copyOnWriteArrayList.remove(this.mHapClientProfile);
            }
            Log.d("LocalBluetoothProfileManager", "New Profiles" + collection.toString());
        } catch (Throwable th) {
            throw th;
        }
    }
}
