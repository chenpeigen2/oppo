package com.android.settingslib.media;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import android.media.SuggestedDeviceInfo;
import android.media.session.MediaController;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDeviceManager;
import com.android.settingslib.bluetooth.HearingAidProfile;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocalMediaManager implements BluetoothCallback {

    @VisibleForTesting
    AudioManager mAudioManager;

    @VisibleForTesting
    BluetoothAdapter mBluetoothAdapter;
    public final Context mContext;

    @VisibleForTesting
    MediaDevice mCurrentConnectedDevice;

    @VisibleForTesting
    DeviceAttributeChangeCallback mDeviceAttributeChangeCallback;

    @VisibleForTesting
    List<MediaDevice> mDisconnectedMediaDevices;
    public final InfoMediaManager mInfoMediaManager;
    public long mLastSuggestionRequestTime;
    public final LocalBluetoothManager mLocalBluetoothManager;

    @VisibleForTesting
    final MediaDeviceCallback mMediaDeviceCallback;

    @VisibleForTesting
    List<MediaDevice> mMediaDevices;
    public MediaDevice mOnTransferBluetoothDevice;
    public final String mPackageName;
    public final Collection mCallbacks = new CopyOnWriteArrayList();
    public final Object mMediaDevicesLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    class DeviceAttributeChangeCallback implements CachedBluetoothDevice.Callback {
        public /* synthetic */ LocalMediaManager this$0;

        @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
        public final void onDeviceAttributesChanged() {
            LocalMediaManager localMediaManager = this.this$0;
            MediaDevice mediaDevice = localMediaManager.mOnTransferBluetoothDevice;
            if (mediaDevice != null && !((BluetoothMediaDevice) mediaDevice).getCachedDevice().isBusy() && !localMediaManager.mOnTransferBluetoothDevice.isConnected()) {
                InfoMediaManager infoMediaManager = localMediaManager.mInfoMediaManager;
                MediaDevice mediaDevice2 = localMediaManager.mOnTransferBluetoothDevice;
                infoMediaManager.getClass();
                InfoMediaManager.setDeviceState(mediaDevice2, 3);
                localMediaManager.mOnTransferBluetoothDevice = null;
                localMediaManager.dispatchOnRequestFailed(0);
            }
            localMediaManager.dispatchDeviceAttributesChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DeviceCallback {
        default void onAboutToConnectDeviceAdded(String str, String str2, Drawable drawable) {
        }

        default void onAboutToConnectDeviceRemoved() {
        }

        default void onDeviceAttributesChanged() {
        }

        void onDeviceListUpdate(List list);

        default void onDeviceSuggestionsUpdated(List list) {
        }

        default void onMissingPermissionsUpdated(MissingPermissionsInfo missingPermissionsInfo) {
        }

        default void onRequestFailed(int i) {
        }

        default void onSelectedDeviceStateChanged(MediaDevice mediaDevice, int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaDeviceCallback {
        public /* synthetic */ LocalMediaManager this$0;

        private MediaDevice getMutingExpectedDevice() {
            LocalMediaManager localMediaManager = this.this$0;
            LocalBluetoothManager localBluetoothManager = localMediaManager.mLocalBluetoothManager;
            if (localBluetoothManager == null || localMediaManager.mBluetoothAdapter == null || localMediaManager.mAudioManager.getMutingExpectedDevice() == null) {
                return null;
            }
            List mostRecentlyConnectedDevices = localMediaManager.mBluetoothAdapter.getMostRecentlyConnectedDevices();
            CachedBluetoothDeviceManager cachedDeviceManager = localBluetoothManager.getCachedDeviceManager();
            Iterator it = mostRecentlyConnectedDevices.iterator();
            while (it.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedDeviceManager.findDevice((BluetoothDevice) it.next());
                if (cachedBluetoothDeviceFindDevice != null && cachedBluetoothDeviceFindDevice.getBondState() == 12 && !cachedBluetoothDeviceFindDevice.isConnected() && isMediaDevice(cachedBluetoothDeviceFindDevice)) {
                    AudioDeviceAttributes mutingExpectedDevice = localMediaManager.mAudioManager.getMutingExpectedDevice();
                    if (mutingExpectedDevice != null ? cachedBluetoothDeviceFindDevice.getAddress().equals(mutingExpectedDevice.getAddress()) : false) {
                        return new BluetoothMediaDevice(localMediaManager.mContext, cachedBluetoothDeviceFindDevice, null, null, null, true);
                    }
                }
            }
            return null;
        }

        public static boolean isMediaDevice(CachedBluetoothDevice cachedBluetoothDevice) {
            for (LocalBluetoothProfile localBluetoothProfile : cachedBluetoothDevice.getUiAccessibleProfiles()) {
                if ((localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof HearingAidProfile) || (localBluetoothProfile instanceof LeAudioProfile)) {
                    return true;
                }
            }
            return false;
        }

        public final List buildDisconnectedBluetoothDevice() {
            LocalMediaManager localMediaManager = this.this$0;
            LocalBluetoothManager localBluetoothManager = localMediaManager.mLocalBluetoothManager;
            BluetoothAdapter bluetoothAdapter = localMediaManager.mBluetoothAdapter;
            if (bluetoothAdapter == null) {
                Log.w("LocalMediaManager", "buildDisconnectedBluetoothDevice() BluetoothAdapter is null");
                return new ArrayList();
            }
            if (localBluetoothManager == null) {
                Log.w("LocalMediaManager", "buildDisconnectedBluetoothDevice() LocalBluetoothManager is null");
                return new ArrayList();
            }
            List mostRecentlyConnectedDevices = bluetoothAdapter.getMostRecentlyConnectedDevices();
            CachedBluetoothDeviceManager cachedDeviceManager = localBluetoothManager.getCachedDeviceManager();
            ArrayList arrayList = new ArrayList();
            Iterator it = mostRecentlyConnectedDevices.iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedDeviceManager.findDevice((BluetoothDevice) it.next());
                if (cachedBluetoothDeviceFindDevice != null && cachedBluetoothDeviceFindDevice.getBondState() == 12 && !cachedBluetoothDeviceFindDevice.isConnected() && isMediaDevice(cachedBluetoothDeviceFindDevice)) {
                    i2++;
                    arrayList.add(cachedBluetoothDeviceFindDevice);
                    if (i2 >= 5) {
                        break;
                    }
                }
            }
            Iterator<MediaDevice> it2 = localMediaManager.mDisconnectedMediaDevices.iterator();
            while (it2.hasNext()) {
                ((BluetoothMediaDevice) it2.next()).getCachedDevice().unregisterCallback(localMediaManager.mDeviceAttributeChangeCallback);
            }
            localMediaManager.mDisconnectedMediaDevices.clear();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
                BluetoothMediaDevice bluetoothMediaDevice = new BluetoothMediaDevice(localMediaManager.mContext, cachedBluetoothDevice, null, null, null, false);
                if (!localMediaManager.mMediaDevices.contains(bluetoothMediaDevice)) {
                    ((CopyOnWriteArrayList) cachedBluetoothDevice.mCallbacks).add(localMediaManager.mDeviceAttributeChangeCallback);
                    cachedBluetoothDevice.registerMainDeviceBatteryMetadataListener();
                    localMediaManager.mDisconnectedMediaDevices.add(bluetoothMediaDevice);
                }
            }
            return new ArrayList(localMediaManager.mDisconnectedMediaDevices);
        }

        public final void onDeviceListAdded(List list) {
            synchronized (this.this$0.mMediaDevicesLock) {
                try {
                    this.this$0.mMediaDevices.clear();
                    this.this$0.mMediaDevices.addAll(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        int deviceType = ((MediaDevice) it.next()).getDeviceType();
                        if (deviceType == 2 || deviceType == 3 || deviceType == 1) {
                            PackageManager packageManager = this.this$0.mContext.getPackageManager();
                            if (packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback")) {
                                this.this$0.mMediaDevices.addAll(buildDisconnectedBluetoothDevice());
                            } else {
                                MediaDevice mutingExpectedDevice = getMutingExpectedDevice();
                                if (mutingExpectedDevice != null) {
                                    Log.d("LocalMediaManager", "Muting expected device added, id: " + mutingExpectedDevice.getId());
                                    this.this$0.mMediaDevices.add(mutingExpectedDevice);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            MediaDevice currentConnectedDevice = this.this$0.mInfoMediaManager.getCurrentConnectedDevice();
            LocalMediaManager localMediaManager = this.this$0;
            if (currentConnectedDevice == null) {
                currentConnectedDevice = localMediaManager.updateCurrentConnectedDevice();
            }
            localMediaManager.mCurrentConnectedDevice = currentConnectedDevice;
            this.this$0.dispatchDeviceListUpdate();
            MediaDevice mediaDevice = this.this$0.mOnTransferBluetoothDevice;
            if (mediaDevice == null || !mediaDevice.isConnected()) {
                return;
            }
            LocalMediaManager localMediaManager2 = this.this$0;
            localMediaManager2.connectDevice(localMediaManager2.mOnTransferBluetoothDevice, new RoutingChangeInfo(4, false));
            LocalMediaManager localMediaManager3 = this.this$0;
            InfoMediaManager infoMediaManager = localMediaManager3.mInfoMediaManager;
            MediaDevice mediaDevice2 = localMediaManager3.mOnTransferBluetoothDevice;
            infoMediaManager.getClass();
            InfoMediaManager.setDeviceState(mediaDevice2, 0);
            LocalMediaManager localMediaManager4 = this.this$0;
            localMediaManager4.dispatchSelectedDeviceStateChanged(localMediaManager4.mOnTransferBluetoothDevice);
            this.this$0.mOnTransferBluetoothDevice = null;
        }
    }

    /* renamed from: -$$Nest$mdispatchMissingPermissionsUpdated, reason: not valid java name */
    public static void m5366$$Nest$mdispatchMissingPermissionsUpdated(LocalMediaManager localMediaManager, MissingPermissionsInfo missingPermissionsInfo) {
        Iterator<DeviceCallback> it = localMediaManager.getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onMissingPermissionsUpdated(missingPermissionsInfo);
        }
    }

    public LocalMediaManager(Context context, LocalBluetoothManager localBluetoothManager, InfoMediaManager infoMediaManager, String str) {
        MediaDeviceCallback mediaDeviceCallback = new MediaDeviceCallback();
        mediaDeviceCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMediaDeviceCallback = mediaDeviceCallback;
        this.mMediaDevices = new CopyOnWriteArrayList();
        this.mDisconnectedMediaDevices = new CopyOnWriteArrayList();
        DeviceAttributeChangeCallback deviceAttributeChangeCallback = new DeviceAttributeChangeCallback();
        deviceAttributeChangeCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceAttributeChangeCallback = deviceAttributeChangeCallback;
        this.mLastSuggestionRequestTime = 0L;
        this.mContext = context;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mInfoMediaManager = infoMediaManager;
        this.mPackageName = str;
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
    }

    private Collection<DeviceCallback> getCallbacks() {
        return new CopyOnWriteArrayList(this.mCallbacks);
    }

    public final void adjustDeviceVolume(MediaDevice mediaDevice, int i) {
        InfoMediaManager infoMediaManager = this.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "adjustDeviceVolume(), device = " + InfoMediaManager.replaceFullNameWithSecureChar(mediaDevice.getName()) + "/" + InfoMediaManager.replaceFullNameWithSecureChar(mediaDevice.getId()) + " volume = " + i);
        MediaRoute2Info mediaRoute2Info = mediaDevice.mRouteInfo;
        if (mediaRoute2Info == null) {
            Log.w("InfoMediaManager", "Unable to set volume. RouteInfo is empty");
        } else {
            infoMediaManager.setRouteVolume(mediaRoute2Info, i);
        }
    }

    public final boolean connectDevice(MediaDevice mediaDevice, RoutingChangeInfo routingChangeInfo) {
        MediaDevice mediaDeviceById = getMediaDeviceById(mediaDevice.getId());
        if (mediaDeviceById == null) {
            Log.w("LocalMediaManager", "connectDevice() connectDevice not in the list!");
            return false;
        }
        if (mediaDeviceById instanceof BluetoothMediaDevice) {
            CachedBluetoothDevice cachedDevice = ((BluetoothMediaDevice) mediaDeviceById).getCachedDevice();
            if (!cachedDevice.isConnected() && !cachedDevice.isBusy()) {
                this.mOnTransferBluetoothDevice = mediaDevice;
                this.mInfoMediaManager.getClass();
                InfoMediaManager.setDeviceState(mediaDeviceById, 1);
                cachedDevice.connect$1();
                return true;
            }
        }
        if (mediaDeviceById.equals(this.mCurrentConnectedDevice)) {
            Log.d("LocalMediaManager", "connectDevice() this device is already connected! : " + mediaDeviceById.getName());
            return false;
        }
        this.mInfoMediaManager.getClass();
        InfoMediaManager.setDeviceState(mediaDeviceById, 1);
        InfoMediaManager infoMediaManager = this.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "connectToDevice(), device = " + InfoMediaManager.replaceFullNameWithSecureChar(mediaDeviceById.getName()) + "/" + InfoMediaManager.replaceFullNameWithSecureChar(mediaDeviceById.getId()));
        if (mediaDeviceById.mRouteInfo == null) {
            Log.w("InfoMediaManager", "Unable to connect. RouteInfo is empty");
            return true;
        }
        mediaDeviceById.mConnectedRecord++;
        ConnectionRecordManager connectionRecordManager = ConnectionRecordManager.getInstance();
        Context context = mediaDeviceById.mContext;
        String id = mediaDeviceById.getId();
        int i = mediaDeviceById.mConnectedRecord;
        synchronized (connectionRecordManager) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("seamless_transfer_record", 0).edit();
            connectionRecordManager.mLastSelectedDevice = id;
            editorEdit.putInt(id, i);
            editorEdit.putString("last_selected_device", connectionRecordManager.mLastSelectedDevice);
            editorEdit.apply();
        }
        infoMediaManager.transferToRoute(mediaDeviceById.mRouteInfo, routingChangeInfo);
        return true;
    }

    public final void dispatchAboutToConnectDeviceAdded(String str, Drawable drawable, String str2) {
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onAboutToConnectDeviceAdded(str, str2, drawable);
        }
    }

    public final void dispatchAboutToConnectDeviceRemoved() {
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onAboutToConnectDeviceRemoved();
        }
    }

    public final void dispatchDeviceAttributesChanged() {
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onDeviceAttributesChanged();
        }
    }

    public final void dispatchDeviceListUpdate() {
        ArrayList arrayList = new ArrayList(this.mMediaDevices);
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onDeviceListUpdate(arrayList);
        }
    }

    public final void dispatchDeviceSuggestionsUpdated(List list) {
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onDeviceSuggestionsUpdated(list);
        }
    }

    public final void dispatchOnRequestFailed(int i) {
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onRequestFailed(i);
        }
    }

    public final void dispatchSelectedDeviceStateChanged(MediaDevice mediaDevice) {
        Iterator<DeviceCallback> it = getCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onSelectedDeviceStateChanged(mediaDevice, 0);
        }
    }

    public MediaDevice getCurrentConnectedDevice() {
        return this.mCurrentConnectedDevice;
    }

    public ComponentName getLinkedItemComponentName() {
        return this.mInfoMediaManager.getLinkedItemComponentName();
    }

    public final MediaDevice getMediaDeviceById(String str) {
        synchronized (this.mMediaDevicesLock) {
            try {
                for (MediaDevice mediaDevice : this.mMediaDevices) {
                    if (TextUtils.equals(mediaDevice.getId(), str)) {
                        return mediaDevice;
                    }
                }
                Log.i("LocalMediaManager", "getMediaDeviceById() failed to find device with id: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<MediaDevice> getMediaDevices() {
        ArrayList arrayList;
        synchronized (this.mMediaDevicesLock) {
            arrayList = new ArrayList(this.mMediaDevices);
        }
        return arrayList;
    }

    public MissingPermissionsInfo getMissingPermissionsInfo() {
        return this.mInfoMediaManager.getMissingPermissionsInfo();
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public List<RoutingSessionInfo> getRemoteRoutingSessions() {
        return this.mInfoMediaManager.getRemoteSessions();
    }

    public CharSequence getSessionName() {
        return this.mInfoMediaManager.getSessionName();
    }

    public int getSessionReleaseType() {
        return this.mInfoMediaManager.getSessionReleaseType();
    }

    public int getSessionVolume() {
        return this.mInfoMediaManager.getSessionVolume();
    }

    public int getSessionVolumeMax() {
        return this.mInfoMediaManager.getSessionVolumeMax();
    }

    public List<SuggestedDeviceInfo> getSuggestions() {
        return this.mInfoMediaManager.getSuggestions();
    }

    public UserHandle getUserHandle() {
        return this.mInfoMediaManager.getUserHandle();
    }

    public final boolean isActiveDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        LeAudioProfile leAudioProfile;
        HearingAidProfile hearingAidProfile;
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null) {
            return false;
        }
        A2dpProfile a2dpProfile = localBluetoothManager.getProfileManager().getA2dpProfile();
        boolean zEquals = a2dpProfile != null ? cachedBluetoothDevice.getDevice().equals(a2dpProfile.getActiveDevice()) : false;
        boolean zContains = (zEquals || (hearingAidProfile = localBluetoothManager.getProfileManager().getHearingAidProfile()) == null) ? false : hearingAidProfile.getActiveDevices().contains(cachedBluetoothDevice.getDevice());
        return zEquals || zContains || ((zEquals || zContains || (leAudioProfile = localBluetoothManager.getProfileManager().getLeAudioProfile()) == null) ? false : leAudioProfile.getActiveDevices().contains(cachedBluetoothDevice.getDevice()));
    }

    public final void registerCallback(DeviceCallback deviceCallback) {
        boolean zIsEmpty;
        Handler handler;
        boolean zIsEmpty2 = ((CopyOnWriteArrayList) this.mCallbacks).isEmpty();
        if (((CopyOnWriteArrayList) this.mCallbacks).contains(deviceCallback)) {
            return;
        }
        ((CopyOnWriteArrayList) this.mCallbacks).add(deviceCallback);
        if (zIsEmpty2) {
            InfoMediaManager infoMediaManager = this.mInfoMediaManager;
            MediaDeviceCallback mediaDeviceCallback = this.mMediaDeviceCallback;
            synchronized (infoMediaManager.mLock) {
                try {
                    zIsEmpty = infoMediaManager.mCallbacks.isEmpty();
                    infoMediaManager.mCallbacks.add(mediaDeviceCallback);
                    if (zIsEmpty) {
                        infoMediaManager.mMediaDevices.clear();
                        HandlerThread handlerThread = new HandlerThread("callbackHandlerThread");
                        infoMediaManager.mCallbackHandlerThread = handlerThread;
                        handlerThread.start();
                        handler = new Handler(infoMediaManager.mCallbackHandlerThread.getLooper());
                    } else {
                        handler = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zIsEmpty) {
                Objects.requireNonNull(handler);
                InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4 = new InfoMediaManager$$ExternalSyntheticLambda4();
                infoMediaManager$$ExternalSyntheticLambda4.f$0 = handler;
                VarHandle.storeStoreFence();
                infoMediaManager.registerRouter(infoMediaManager$$ExternalSyntheticLambda4);
                MediaController mediaController = infoMediaManager.mMediaController;
                if (mediaController != null) {
                    mediaController.registerCallback(infoMediaManager.mMediaControllerCallback, handler);
                }
                infoMediaManager.refreshDevices();
                infoMediaManager.refreshMissingPermissionsInfo();
            }
        }
    }

    public final void stopScan() {
        InfoMediaManager infoMediaManager = this.mInfoMediaManager;
        infoMediaManager.getClass();
        Log.i("InfoMediaManager", "stopScan()");
        infoMediaManager.stopScanOnRouter();
    }

    public final void unregisterCallback(DeviceCallback deviceCallback) {
        boolean zIsEmpty;
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        if (((CopyOnWriteArrayList) this.mCallbacks).remove(deviceCallback) && ((CopyOnWriteArrayList) this.mCallbacks).isEmpty()) {
            InfoMediaManager infoMediaManager = this.mInfoMediaManager;
            MediaDeviceCallback mediaDeviceCallback = this.mMediaDeviceCallback;
            synchronized (infoMediaManager.mLock) {
                try {
                    infoMediaManager.mCallbacks.remove(mediaDeviceCallback);
                    zIsEmpty = infoMediaManager.mCallbacks.isEmpty();
                    handlerThread = null;
                    if (zIsEmpty && (handlerThread2 = infoMediaManager.mCallbackHandlerThread) != null) {
                        infoMediaManager.mCallbackHandlerThread = null;
                        handlerThread = handlerThread2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zIsEmpty) {
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                MediaController mediaController = infoMediaManager.mMediaController;
                if (mediaController != null) {
                    mediaController.unregisterCallback(infoMediaManager.mMediaControllerCallback);
                }
                infoMediaManager.unregisterRouter();
            }
            Iterator<MediaDevice> it = this.mDisconnectedMediaDevices.iterator();
            while (it.hasNext()) {
                ((BluetoothMediaDevice) it.next()).getCachedDevice().unregisterCallback(this.mDeviceAttributeChangeCallback);
            }
        }
    }

    @VisibleForTesting
    public MediaDevice updateCurrentConnectedDevice() {
        synchronized (this.mMediaDevicesLock) {
            try {
                MediaDevice mediaDevice = null;
                for (MediaDevice mediaDevice2 : this.mMediaDevices) {
                    if (mediaDevice2 instanceof BluetoothMediaDevice) {
                        if (isActiveDevice(((BluetoothMediaDevice) mediaDevice2).getCachedDevice()) && mediaDevice2.isConnected()) {
                            return mediaDevice2;
                        }
                    } else if (mediaDevice2 instanceof PhoneMediaDevice) {
                        mediaDevice = mediaDevice2;
                    }
                }
                return mediaDevice;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
