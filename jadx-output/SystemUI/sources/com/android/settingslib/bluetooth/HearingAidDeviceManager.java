package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapClient;
import android.bluetooth.BluetoothHearingAid;
import android.bluetooth.BluetoothLeAudio;
import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioDeviceAttributes;
import android.media.audiopolicy.AudioProductStrategy;
import android.provider.Settings;
import android.util.FeatureFlagUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.HearingAidInfo;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager$$ExternalSyntheticLambda1;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class HearingAidDeviceManager {
    public static final Map mConnectionStatusListeners = new ConcurrentHashMap();
    public LocalBluetoothManager mBtManager;
    public List mCachedDevices;
    public ContentResolver mContentResolver;
    public Context mContext;
    public int mDevicesConnectionStatus = -1;
    public boolean mInitialDevicesConnectionStatusUpdate = false;
    public HearingAidAudioRoutingHelper mRoutingHelper;

    @VisibleForTesting
    public HearingAidDeviceManager(Context context, LocalBluetoothManager localBluetoothManager, List<CachedBluetoothDevice> list, HearingAidAudioRoutingHelper hearingAidAudioRoutingHelper) {
        this.mContext = context;
        this.mContentResolver = context.getContentResolver();
        this.mBtManager = localBluetoothManager;
        this.mCachedDevices = list;
        this.mRoutingHelper = hearingAidAudioRoutingHelper;
    }

    private void setAudioRouting(CachedBluetoothDevice cachedBluetoothDevice) {
        AudioDeviceAttributes matchedHearingDeviceAttributesForOutput = this.mRoutingHelper.getMatchedHearingDeviceAttributesForOutput(cachedBluetoothDevice);
        if (matchedHearingDeviceAttributesForOutput == null) {
            Log.w("HearingAidDeviceManager", "Can not find expected AudioDeviceAttributes for hearing device: " + cachedBluetoothDevice.getDevice().getAnonymizedAddress());
        } else {
            int i = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_ringtone_routing", 0);
            int i2 = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_notification_routing", 0);
            configureRoutingStrategies(i, matchedHearingDeviceAttributesForOutput, HearingAidAudioRoutingConstants.RINGTONE_ROUTING_ATTRIBUTES);
            configureRoutingStrategies(i2, matchedHearingDeviceAttributesForOutput, HearingAidAudioRoutingConstants.NOTIFICATION_ROUTING_ATTRIBUTES);
        }
    }

    private void setAudioRoutingConfigFeatureFlagsVersion(CachedBluetoothDevice cachedBluetoothDevice) {
        AudioDeviceAttributes matchedHearingDeviceAttributesForOutput = this.mRoutingHelper.getMatchedHearingDeviceAttributesForOutput(cachedBluetoothDevice);
        if (matchedHearingDeviceAttributesForOutput == null) {
            Log.w("HearingAidDeviceManager", "Can not find expected AudioDeviceAttributes for hearing device: " + cachedBluetoothDevice.getDevice().getAnonymizedAddress());
        } else {
            int i = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_call_routing", 0);
            int i2 = Settings.Secure.getInt(this.mContentResolver, "hearing_aid_media_routing", 0);
            setPreferredDeviceRoutingStrategies(i, matchedHearingDeviceAttributesForOutput, HearingAidAudioRoutingConstants.CALL_ROUTING_ATTRIBUTES);
            setPreferredDeviceRoutingStrategies(i2, matchedHearingDeviceAttributesForOutput, HearingAidAudioRoutingConstants.MEDIA_ROUTING_ATTRIBUTES);
        }
    }

    private void setMicrophoneForCalls(CachedBluetoothDevice cachedBluetoothDevice) {
        if (this.mRoutingHelper.setPreferredInputDeviceForCalls(cachedBluetoothDevice, cachedBluetoothDevice.getDevice().isMicrophonePreferredForCalls() ? 0 : 2)) {
            return;
        }
        Log.d("HearingAidDeviceManager", "Fail to configure setPreferredInputDeviceForCalls");
    }

    public final void clearLocalDataIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        ListeningExecutorService listeningExecutorService;
        Context context = this.mContext;
        BluetoothDevice device = cachedBluetoothDevice.getDevice();
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = new HearingDeviceLocalDataManager(context);
        hearingDeviceLocalDataManager.getLocalDataFromSettings();
        if (device != null) {
            synchronized (HearingDeviceLocalDataManager.sLock) {
                try {
                    hearingDeviceLocalDataManager.mAddrToDataMap.remove(device.getAnonymizedAddress());
                    if (hearingDeviceLocalDataManager.mListener != null && (listeningExecutorService = hearingDeviceLocalDataManager.mListenerExecutor) != null) {
                        HearingDeviceLocalDataManager$$ExternalSyntheticLambda1 hearingDeviceLocalDataManager$$ExternalSyntheticLambda1 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda1();
                        hearingDeviceLocalDataManager$$ExternalSyntheticLambda1.f$0 = hearingDeviceLocalDataManager;
                        VarHandle.storeStoreFence();
                        ((MoreExecutors.ListeningDecorator) listeningExecutorService).execute(hearingDeviceLocalDataManager$$ExternalSyntheticLambda1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        hearingDeviceLocalDataManager.putAmbientVolumeSettings();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void configureRoutingStrategies(int r6, android.media.AudioDeviceAttributes r7, int[] r8) {
        /*
            r5 = this;
            com.android.settingslib.bluetooth.HearingAidAudioRoutingHelper r5 = r5.mRoutingHelper
            java.util.List r8 = r5.getSupportedStrategies(r8)
            if (r6 == 0) goto L37
            r0 = 1
            if (r6 == r0) goto L37
            r1 = 2
            if (r6 != r1) goto L2d
            boolean r1 = r5.removeDeviceAsNonDefaultForStrategies(r8, r7)
            java.util.Iterator r2 = r8.iterator()
        L16:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r2.next()
            android.media.audiopolicy.AudioProductStrategy r3 = (android.media.audiopolicy.AudioProductStrategy) r3
            android.media.AudioManager r4 = r5.mAudioManager
            boolean r3 = r4.setDeviceAsNonDefaultForStrategy(r3, r7)
            r0 = r0 & r3
            goto L16
        L2a:
            r5 = r1 & r0
            goto L3b
        L2d:
            java.lang.String r5 = "Unexpected routingValue: "
            java.lang.String r5 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r6, r5)
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            return
        L37:
            boolean r5 = r5.removeDeviceAsNonDefaultForStrategies(r8, r7)
        L3b:
            if (r5 != 0) goto L63
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "routingStrategies: "
            r5.<init>(r7)
            java.lang.String r7 = r8.toString()
            r5.append(r7)
            java.lang.String r7 = "routingValue: "
            r5.append(r7)
            r5.append(r6)
            java.lang.String r6 = " fail to configureRoutingStrategies"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HearingAidDeviceManager"
            android.util.Log.d(r6, r5)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.HearingAidDeviceManager.configureRoutingStrategies(int, android.media.AudioDeviceAttributes, int[]):void");
    }

    public final CachedBluetoothDevice findMainDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        List<CachedBluetoothDevice> list;
        CachedBluetoothDevice subDevice;
        if (cachedBluetoothDevice == null || (list = this.mCachedDevices) == null) {
            return null;
        }
        loop0: for (CachedBluetoothDevice cachedBluetoothDevice2 : list) {
            if (cachedBluetoothDevice2.getGroupId() != -1) {
                for (CachedBluetoothDevice cachedBluetoothDevice3 : cachedBluetoothDevice2.getMemberDevice()) {
                    if (cachedBluetoothDevice3 != null && cachedBluetoothDevice3.equals(cachedBluetoothDevice)) {
                        break loop0;
                    }
                }
                if (cachedBluetoothDevice2.getHiSyncId() != 0 || (subDevice = cachedBluetoothDevice2.getSubDevice()) == null || !subDevice.equals(cachedBluetoothDevice)) {
                }
            } else if (cachedBluetoothDevice2.getHiSyncId() != 0) {
            }
            return cachedBluetoothDevice2;
        }
        return null;
    }

    public final HearingAidInfo generateHearingAidInfo(CachedBluetoothDevice cachedBluetoothDevice) {
        int deviceSide;
        LocalBluetoothProfileManager profileManager = this.mBtManager.getProfileManager();
        HearingAidProfile hearingAidProfile = profileManager.getHearingAidProfile();
        int deviceMode = -1;
        if (hearingAidProfile == null) {
            Log.w("HearingAidDeviceManager", "HearingAidProfile is not supported on this device");
        } else {
            BluetoothDevice device = cachedBluetoothDevice.getDevice();
            BluetoothHearingAid bluetoothHearingAid = hearingAidProfile.mService;
            long hiSyncId = (bluetoothHearingAid == null || device == null) ? 0L : bluetoothHearingAid.getHiSyncId(device);
            if (hiSyncId != 0) {
                HearingAidInfo.Builder builder = new HearingAidInfo.Builder();
                BluetoothDevice device2 = cachedBluetoothDevice.getDevice();
                BluetoothHearingAid bluetoothHearingAid2 = hearingAidProfile.mService;
                if (bluetoothHearingAid2 == null) {
                    Log.w("HearingAidProfile", "Proxy not attached to HearingAidService");
                    deviceSide = -1;
                } else {
                    deviceSide = bluetoothHearingAid2.getDeviceSide(device2);
                }
                HearingAidInfo.Builder ashaDeviceSide = builder.setAshaDeviceSide(deviceSide);
                BluetoothDevice device3 = cachedBluetoothDevice.getDevice();
                BluetoothHearingAid bluetoothHearingAid3 = hearingAidProfile.mService;
                if (bluetoothHearingAid3 == null) {
                    Log.w("HearingAidProfile", "Proxy not attached to HearingAidService");
                } else {
                    deviceMode = bluetoothHearingAid3.getDeviceMode(device3);
                }
                HearingAidInfo hearingAidInfoBuild = ashaDeviceSide.setAshaDeviceMode(deviceMode).setHiSyncId(hiSyncId).build();
                Log.d("HearingAidDeviceManager", "generateHearingAidInfo, " + cachedBluetoothDevice + ", info=" + hearingAidInfoBuild);
                return hearingAidInfoBuild;
            }
        }
        HapClientProfile hapClientProfile = profileManager.getHapClientProfile();
        LeAudioProfile leAudioProfile = profileManager.getLeAudioProfile();
        if (hapClientProfile == null || leAudioProfile == null) {
            Log.w("HearingAidDeviceManager", "HapClientProfile or LeAudioProfile is not supported on this device");
            return null;
        }
        int audioLocation = 0;
        if (!cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingAidDeviceManager$$ExternalSyntheticLambda0(audioLocation))) {
            return null;
        }
        BluetoothDevice device4 = cachedBluetoothDevice.getDevice();
        BluetoothLeAudio bluetoothLeAudio = leAudioProfile.mService;
        if (bluetoothLeAudio != null && device4 != null) {
            audioLocation = bluetoothLeAudio.getAudioLocation(device4);
        }
        BluetoothDevice device5 = cachedBluetoothDevice.getDevice();
        BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
        int hearingAidType = bluetoothHapClient == null ? -1 : bluetoothHapClient.getHearingAidType(device5);
        if (hearingAidType == -1) {
            return null;
        }
        HearingAidInfo hearingAidInfoBuild2 = new HearingAidInfo.Builder().setLeAudioLocation(audioLocation).setHapDeviceType(hearingAidType).build();
        Log.d("HearingAidDeviceManager", "generateHearingAidInfo, " + cachedBluetoothDevice + ", info=" + hearingAidInfoBuild2);
        return hearingAidInfoBuild2;
    }

    public int getDevicesConnectionStatus() {
        if (!this.mInitialDevicesConnectionStatusUpdate) {
            updateDevicesConnectionStatus();
        }
        return this.mDevicesConnectionStatus;
    }

    public final synchronized void notifyDevicesConnectionStatusChanged() {
        int i = this.mDevicesConnectionStatus;
        updateDevicesConnectionStatus();
        int i2 = this.mDevicesConnectionStatus;
        if (i2 != i) {
            Map map = mConnectionStatusListeners;
            HearingAidDeviceManager$$ExternalSyntheticLambda5 hearingAidDeviceManager$$ExternalSyntheticLambda5 = new HearingAidDeviceManager$$ExternalSyntheticLambda5();
            hearingAidDeviceManager$$ExternalSyntheticLambda5.f$0 = i2;
            VarHandle.storeStoreFence();
            ((ConcurrentHashMap) map).forEach(hearingAidDeviceManager$$ExternalSyntheticLambda5);
        }
    }

    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice) {
        HearingAidAudioRoutingHelper hearingAidAudioRoutingHelper = this.mRoutingHelper;
        if (FeatureFlagUtils.isEnabled(this.mContext, "settings_audio_routing")) {
            if (cachedBluetoothDevice.isConnectedHearingAidDevice() && (cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22))) {
                setAudioRoutingConfigFeatureFlagsVersion(cachedBluetoothDevice);
            } else {
                setPreferredDeviceRoutingStrategies(0, null, HearingAidAudioRoutingConstants.CALL_ROUTING_ATTRIBUTES);
                setPreferredDeviceRoutingStrategies(0, null, HearingAidAudioRoutingConstants.MEDIA_ROUTING_ATTRIBUTES);
            }
        }
        if (cachedBluetoothDevice.isHearingDevice() && (cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22))) {
            setAudioRouting(cachedBluetoothDevice);
        } else {
            List supportedStrategies = hearingAidAudioRoutingHelper.getSupportedStrategies(HearingAidAudioRoutingConstants.RINGTONE_ROUTING_ATTRIBUTES);
            List supportedStrategies2 = hearingAidAudioRoutingHelper.getSupportedStrategies(HearingAidAudioRoutingConstants.NOTIFICATION_ROUTING_ATTRIBUTES);
            hearingAidAudioRoutingHelper.removeDevicesStrategies(supportedStrategies, cachedBluetoothDevice);
            hearingAidAudioRoutingHelper.removeDevicesStrategies(supportedStrategies2, cachedBluetoothDevice);
        }
        if (cachedBluetoothDevice.isConnectedHearingAidDevice() && (cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22))) {
            setMicrophoneForCalls(cachedBluetoothDevice);
        } else {
            if (hearingAidAudioRoutingHelper.mAudioManager.clearPreferredDevicesForCapturePreset(7)) {
                return;
            }
            Log.d("HearingAidDeviceManager", "Fail to configure clearMicrophoneForCalls");
        }
    }

    @VisibleForTesting
    public void onHiSyncIdChanged(long j) {
        CachedBluetoothDevice cachedBluetoothDevice;
        int size = this.mCachedDevices.size() - 1;
        int i = -1;
        while (size >= 0) {
            CachedBluetoothDevice cachedBluetoothDevice2 = (CachedBluetoothDevice) this.mCachedDevices.get(size);
            if (cachedBluetoothDevice2.getHiSyncId() == j) {
                if (cachedBluetoothDevice2.getProfiles().stream().anyMatch(new HearingAidDeviceManager$$ExternalSyntheticLambda0(2))) {
                    Log.w("HearingAidDeviceManager", "Skip ASHA grouping since this device supports CSIP");
                } else {
                    if (i != -1) {
                        boolean zIsConnected = cachedBluetoothDevice2.isConnected();
                        List list = this.mCachedDevices;
                        if (zIsConnected) {
                            cachedBluetoothDevice = (CachedBluetoothDevice) list.get(i);
                            size = i;
                        } else {
                            cachedBluetoothDevice2 = (CachedBluetoothDevice) list.get(i);
                            cachedBluetoothDevice = cachedBluetoothDevice2;
                        }
                        cachedBluetoothDevice2.setSubDevice(cachedBluetoothDevice);
                        this.mCachedDevices.remove(size);
                        Log.d("HearingAidDeviceManager", "onHiSyncIdChanged: removed from UI device =" + cachedBluetoothDevice + ", with hiSyncId=" + j);
                        this.mBtManager.getEventManager().dispatchDeviceRemoved(cachedBluetoothDevice);
                        return;
                    }
                    i = size;
                }
            }
            size--;
        }
    }

    public final boolean onProfileConnectionStateChangedIfProcessed(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        if (i != 0) {
            if (i != 2) {
                return false;
            }
            onHiSyncIdChanged(cachedBluetoothDevice.getHiSyncId());
            CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice = findMainDevice(cachedBluetoothDevice);
            if (cachedBluetoothDeviceFindMainDevice == null) {
                return false;
            }
            if (cachedBluetoothDeviceFindMainDevice.isConnected()) {
                cachedBluetoothDeviceFindMainDevice.refresh();
                return true;
            }
            switchDeviceContent(cachedBluetoothDeviceFindMainDevice, cachedBluetoothDevice);
            return true;
        }
        if (cachedBluetoothDevice.getUnpairing()) {
            return true;
        }
        CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice2 = findMainDevice(cachedBluetoothDevice);
        if (cachedBluetoothDeviceFindMainDevice2 != null) {
            cachedBluetoothDeviceFindMainDevice2.refresh();
            return true;
        }
        CachedBluetoothDevice cachedBluetoothDeviceOrElse = (cachedBluetoothDevice.getSubDevice() == null || !cachedBluetoothDevice.getSubDevice().isConnected()) ? cachedBluetoothDevice.getMemberDevice().stream().filter(new HearingAidDeviceManager$$ExternalSyntheticLambda0(5)).findAny().orElse(null) : cachedBluetoothDevice.getSubDevice();
        if (cachedBluetoothDeviceOrElse == null) {
            return false;
        }
        switchDeviceContent(cachedBluetoothDevice, cachedBluetoothDeviceOrElse);
        return true;
    }

    public final void setPreferredDeviceRoutingStrategies(int i, AudioDeviceAttributes audioDeviceAttributes, int[] iArr) {
        boolean zRemovePreferredDeviceForStrategies;
        HearingAidAudioRoutingHelper hearingAidAudioRoutingHelper = this.mRoutingHelper;
        List supportedStrategies = hearingAidAudioRoutingHelper.getSupportedStrategies(iArr);
        if (i != 0) {
            boolean preferredDeviceForStrategy = true;
            if (i == 1) {
                boolean zRemovePreferredDeviceForStrategies2 = hearingAidAudioRoutingHelper.removePreferredDeviceForStrategies(supportedStrategies);
                Iterator it = supportedStrategies.iterator();
                while (it.hasNext()) {
                    preferredDeviceForStrategy &= hearingAidAudioRoutingHelper.mAudioManager.setPreferredDeviceForStrategy((AudioProductStrategy) it.next(), audioDeviceAttributes);
                }
                zRemovePreferredDeviceForStrategies = zRemovePreferredDeviceForStrategies2 & preferredDeviceForStrategy;
            } else {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unexpected routingValue: "));
                    return;
                }
                boolean zRemovePreferredDeviceForStrategies3 = hearingAidAudioRoutingHelper.removePreferredDeviceForStrategies(supportedStrategies);
                AudioDeviceAttributes audioDeviceAttributes2 = HearingAidAudioRoutingConstants.BUILTIN_SPEAKER;
                Iterator it2 = supportedStrategies.iterator();
                while (it2.hasNext()) {
                    preferredDeviceForStrategy &= hearingAidAudioRoutingHelper.mAudioManager.setPreferredDeviceForStrategy((AudioProductStrategy) it2.next(), audioDeviceAttributes2);
                }
                zRemovePreferredDeviceForStrategies = zRemovePreferredDeviceForStrategies3 & preferredDeviceForStrategy;
            }
        } else {
            zRemovePreferredDeviceForStrategies = hearingAidAudioRoutingHelper.removePreferredDeviceForStrategies(supportedStrategies);
        }
        if (zRemovePreferredDeviceForStrategies) {
            return;
        }
        Log.d("HearingAidDeviceManager", "routingStrategies: " + supportedStrategies.toString() + "routingValue: " + i + " fail to setPreferredDeviceRoutingStrategies");
    }

    public boolean setSubDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDevice2;
        long hiSyncId = cachedBluetoothDevice.getHiSyncId();
        if (hiSyncId != 0) {
            if (cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingAidDeviceManager$$ExternalSyntheticLambda0(3))) {
                Log.w("HearingAidDeviceManager", "Skip ASHA grouping since this device supports CSIP");
                return false;
            }
            int size = this.mCachedDevices.size() - 1;
            while (true) {
                if (size < 0) {
                    cachedBluetoothDevice2 = null;
                    break;
                }
                cachedBluetoothDevice2 = (CachedBluetoothDevice) this.mCachedDevices.get(size);
                if (cachedBluetoothDevice2.getHiSyncId() == hiSyncId) {
                    break;
                }
                size--;
            }
            if (cachedBluetoothDevice2 != null) {
                cachedBluetoothDevice2.setSubDevice(cachedBluetoothDevice);
                cachedBluetoothDevice.setName(cachedBluetoothDevice2.getName());
                return true;
            }
        }
        return false;
    }

    public final void switchDeviceContent(CachedBluetoothDevice cachedBluetoothDevice, CachedBluetoothDevice cachedBluetoothDevice2) {
        LocalBluetoothManager localBluetoothManager = this.mBtManager;
        localBluetoothManager.getEventManager().dispatchDeviceRemoved(cachedBluetoothDevice);
        if (cachedBluetoothDevice.getSubDevice() == null || !cachedBluetoothDevice.getSubDevice().equals(cachedBluetoothDevice2)) {
            cachedBluetoothDevice.switchMemberDeviceContent(cachedBluetoothDevice2);
        } else {
            BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
            short s = cachedBluetoothDevice.mRssi;
            boolean z = cachedBluetoothDevice.mJustDiscovered;
            HearingAidInfo hearingAidInfo = cachedBluetoothDevice.mHearingAidInfo;
            cachedBluetoothDevice.release();
            cachedBluetoothDevice.unregisterMainDeviceBatteryMetadataListener();
            cachedBluetoothDevice.mDevice = cachedBluetoothDevice.mSubDevice.mDevice;
            cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
            CachedBluetoothDevice cachedBluetoothDevice3 = cachedBluetoothDevice.mSubDevice;
            cachedBluetoothDevice.mRssi = cachedBluetoothDevice3.mRssi;
            cachedBluetoothDevice.mJustDiscovered = cachedBluetoothDevice3.mJustDiscovered;
            cachedBluetoothDevice.mHearingAidInfo = cachedBluetoothDevice3.mHearingAidInfo;
            cachedBluetoothDevice3.release();
            CachedBluetoothDevice cachedBluetoothDevice4 = cachedBluetoothDevice.mSubDevice;
            cachedBluetoothDevice4.mDevice = bluetoothDevice;
            cachedBluetoothDevice4.mRssi = s;
            cachedBluetoothDevice4.mJustDiscovered = z;
            cachedBluetoothDevice4.mHearingAidInfo = hearingAidInfo;
            cachedBluetoothDevice.fetchActiveDevices();
        }
        cachedBluetoothDevice.refresh();
        localBluetoothManager.getEventManager().dispatchDeviceAdded(cachedBluetoothDevice);
    }

    public final void syncDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice;
        int activePresetIndex;
        HapClientProfile hapClientProfile = this.mBtManager.getProfileManager().getHapClientProfile();
        if (hapClientProfile != null) {
            BluetoothDevice device = cachedBluetoothDevice.getDevice();
            BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
            int activePresetIndex2 = 0;
            if ((bluetoothHapClient == null ? false : bluetoothHapClient.supportsSynchronizedPresets(device)) || (cachedBluetoothDeviceFindMainDevice = findMainDevice(cachedBluetoothDevice)) == null) {
                return;
            }
            BluetoothDevice device2 = cachedBluetoothDeviceFindMainDevice.getDevice();
            BluetoothHapClient bluetoothHapClient2 = hapClientProfile.mService;
            if (bluetoothHapClient2 == null) {
                Log.w("HapClientProfile", "Proxy not attached to service. Cannot get active preset index.");
                activePresetIndex = 0;
            } else {
                activePresetIndex = bluetoothHapClient2.getActivePresetIndex(device2);
            }
            BluetoothDevice device3 = cachedBluetoothDevice.getDevice();
            BluetoothHapClient bluetoothHapClient3 = hapClientProfile.mService;
            if (bluetoothHapClient3 == null) {
                Log.w("HapClientProfile", "Proxy not attached to service. Cannot get active preset index.");
            } else {
                activePresetIndex2 = bluetoothHapClient3.getActivePresetIndex(device3);
            }
            if (activePresetIndex == 0 || activePresetIndex == activePresetIndex2) {
                return;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("syncing preset from ", activePresetIndex2, activePresetIndex, "->", ", device=");
            sbM.append(cachedBluetoothDevice);
            Log.d("HearingAidDeviceManager", sbM.toString());
            BluetoothDevice device4 = cachedBluetoothDevice.getDevice();
            BluetoothHapClient bluetoothHapClient4 = hapClientProfile.mService;
            if (bluetoothHapClient4 == null) {
                Log.w("HapClientProfile", "Proxy not attached to service. Cannot select preset.");
            } else {
                bluetoothHapClient4.selectPreset(device4, activePresetIndex);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDevicesConnectionStatus() {
        /*
            r10 = this;
            r0 = 1
            r10.mInitialDevicesConnectionStatusUpdate = r0
            java.util.List r1 = r10.mCachedDevices
            java.util.stream.Stream r1 = r1.stream()
            com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda0 r2 = new com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda0
            r2.<init>(r0)
            java.util.stream.Stream r1 = r1.filter(r2)
            com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda2 r2 = new com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda2
            r2.<init>()
            r2.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.stream.Stream r1 = r1.flatMap(r2)
            java.util.stream.Collector r2 = java.util.stream.Collectors.toSet()
            java.lang.Object r1 = r1.collect(r2)
            java.util.Set r1 = (java.util.Set) r1
            com.android.settingslib.bluetooth.LocalBluetoothManager r2 = r10.mBtManager
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r3 = r2.getProfileManager()
            com.android.settingslib.bluetooth.HearingAidProfile r3 = r3.getHearingAidProfile()
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r2 = r2.getProfileManager()
            com.android.settingslib.bluetooth.HapClientProfile r2 = r2.getHapClientProfile()
            java.util.Iterator r4 = r1.iterator()
        L40:
            boolean r5 = r4.hasNext()
            r6 = 3
            if (r5 == 0) goto L67
            java.lang.Object r5 = r4.next()
            com.android.settingslib.bluetooth.CachedBluetoothDevice r5 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r5
            if (r3 == 0) goto L58
            int r7 = r5.getProfileConnectionState(r3)
            if (r7 == r6) goto L62
            if (r7 != r0) goto L58
            goto L62
        L58:
            if (r2 == 0) goto L40
            int r5 = r5.getProfileConnectionState(r2)
            if (r5 == r6) goto L62
            if (r5 != r0) goto L40
        L62:
            r0 = 2
            r10.mDevicesConnectionStatus = r0
            goto Lf6
        L67:
            java.util.Iterator r2 = r1.iterator()
        L6b:
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto Lcd
            java.lang.Object r3 = r2.next()
            com.android.settingslib.bluetooth.CachedBluetoothDevice r3 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r3
            r5 = 21
            boolean r7 = r3.isActiveDevice(r5)
            if (r7 == 0) goto La2
            java.util.List r7 = r3.getProfiles()
            java.util.Iterator r7 = r7.iterator()
        L88:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L9f
            java.lang.Object r8 = r7.next()
            com.android.settingslib.bluetooth.LocalBluetoothProfile r8 = (com.android.settingslib.bluetooth.LocalBluetoothProfile) r8
            int r9 = r8.getProfileId()
            if (r9 != r5) goto L88
            boolean r5 = r3.isConnectedProfile(r8)
            goto La0
        L9f:
            r5 = r4
        La0:
            if (r5 != 0) goto Lca
        La2:
            r5 = 22
            boolean r7 = r3.isActiveDevice(r5)
            if (r7 == 0) goto L6b
            java.util.List r7 = r3.getProfiles()
            java.util.Iterator r7 = r7.iterator()
        Lb2:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lc8
            java.lang.Object r8 = r7.next()
            com.android.settingslib.bluetooth.LocalBluetoothProfile r8 = (com.android.settingslib.bluetooth.LocalBluetoothProfile) r8
            int r9 = r8.getProfileId()
            if (r9 != r5) goto Lb2
            boolean r4 = r3.isConnectedProfile(r8)
        Lc8:
            if (r4 == 0) goto L6b
        Lca:
            r10.mDevicesConnectionStatus = r6
            goto Lf6
        Lcd:
            java.util.stream.Stream r2 = r1.stream()
            com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda0 r3 = new com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda0
            r5 = 5
            r3.<init>(r5)
            boolean r2 = r2.anyMatch(r3)
            if (r2 == 0) goto Le0
            r10.mDevicesConnectionStatus = r0
            goto Lf6
        Le0:
            java.util.stream.Stream r0 = r1.stream()
            com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda0 r1 = new com.android.settingslib.bluetooth.HearingAidDeviceManager$$ExternalSyntheticLambda0
            r2 = 4
            r1.<init>(r2)
            boolean r0 = r0.anyMatch(r1)
            if (r0 == 0) goto Lf3
            r10.mDevicesConnectionStatus = r4
            goto Lf6
        Lf3:
            r0 = -1
            r10.mDevicesConnectionStatus = r0
        Lf6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateDevicesConnectionStatus: "
            r0.<init>(r1)
            int r10 = r10.mDevicesConnectionStatus
            java.lang.String r1 = "HearingAidDeviceManager"
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r10, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.HearingAidDeviceManager.updateDevicesConnectionStatus():void");
    }

    public final void updateHearingAidsDevices() {
        HearingAidInfo hearingAidInfoGenerateHearingAidInfo;
        HashSet hashSet = new HashSet();
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
            if (cachedBluetoothDevice.getHiSyncId() == 0 && (hearingAidInfoGenerateHearingAidInfo = generateHearingAidInfo(cachedBluetoothDevice)) != null) {
                cachedBluetoothDevice.setHearingAidInfo(hearingAidInfoGenerateHearingAidInfo);
                if (hearingAidInfoGenerateHearingAidInfo.getHiSyncId() != 0) {
                    hashSet.add(Long.valueOf(hearingAidInfoGenerateHearingAidInfo.getHiSyncId()));
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            onHiSyncIdChanged(((Long) it.next()).longValue());
        }
    }
}
