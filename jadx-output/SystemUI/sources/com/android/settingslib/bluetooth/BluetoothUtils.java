package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.DeviceConfig;
import android.provider.MediaStore;
import android.sysprop.BluetoothProperties;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.google.common.collect.ImmutableSet;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BluetoothUtils {
    public static final List BLUETOOTH_DEVICE_CLASS_HEADSET;
    public static ErrorListener sErrorListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface ErrorListener {
    }

    static {
        ImmutableSet.construct(2, 2, 22);
        BLUETOOTH_DEVICE_CLASS_HEADSET = List.of(1048, 1028);
    }

    public static String extraTagValue(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        Matcher matcher = Pattern.compile(generateExpressionWithTag(str, "(.*?)")).matcher(str2);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static String generateExpressionWithTag(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.ENGLISH;
        sb.append("<" + str + ">");
        sb.append(str2);
        sb.append("</" + str + ">");
        return sb.toString();
    }

    public static boolean getBooleanMetaData(BluetoothDevice bluetoothDevice) {
        byte[] metadata;
        if (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(6)) == null) {
            return false;
        }
        return Boolean.parseBoolean(new String(metadata));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair getBtClassDrawableWithDescription(android.content.Context r8, com.android.settingslib.bluetooth.CachedBluetoothDevice r9) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.BluetoothUtils.getBtClassDrawableWithDescription(android.content.Context, com.android.settingslib.bluetooth.CachedBluetoothDevice):android.util.Pair");
    }

    public static Pair getBtDrawableWithDescription(Context context, CachedBluetoothDevice cachedBluetoothDevice) {
        Pair btClassDrawableWithDescription = getBtClassDrawableWithDescription(context, cachedBluetoothDevice);
        BluetoothDevice device = cachedBluetoothDevice.getDevice();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bt_nearby_icon_size);
        Resources resources = context.getResources();
        if (isAdvancedDetailsHeader(device)) {
            String stringMetaData = getStringMetaData(device, 5);
            Uri uri = stringMetaData == null ? null : Uri.parse(stringMetaData);
            if (uri == null) {
                return new Pair(context.getDrawable(R.drawable.ic_earbuds_advanced), (String) btClassDrawableWithDescription.second);
            }
            try {
                context.getContentResolver().takePersistableUriPermission(uri, 1);
            } catch (SecurityException e) {
                Log.e("BluetoothUtils", "Failed to take persistable permission for: " + uri, e);
            }
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
                if (bitmap != null) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, dimensionPixelSize, dimensionPixelSize, false);
                    bitmap.recycle();
                    return new Pair(new BitmapDrawable(resources, bitmapCreateScaledBitmap), (String) btClassDrawableWithDescription.second);
                }
            } catch (IOException e2) {
                Log.e("BluetoothUtils", "Failed to get drawable for: " + uri, e2);
            } catch (SecurityException e3) {
                Log.e("BluetoothUtils", "Failed to get permission for: " + uri, e3);
            }
        }
        return new Pair((Drawable) btClassDrawableWithDescription.first, (String) btClassDrawableWithDescription.second);
    }

    public static int getConnectionStateSummary(int i) {
        if (i == 0) {
            return R.string.bluetooth_disconnected;
        }
        if (i == 1) {
            return R.string.bluetooth_connecting;
        }
        if (i == 2) {
            return R.string.bluetooth_connected;
        }
        if (i != 3) {
            return 0;
        }
        return R.string.bluetooth_disconnecting;
    }

    public static String getFastPairCustomizedField(BluetoothDevice bluetoothDevice, String str) {
        return extraTagValue(str, getStringMetaData(bluetoothDevice, 25));
    }

    public static int getGroupId(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null) {
            return -1;
        }
        int groupId = cachedBluetoothDevice.getGroupId();
        String anonymizedAddress = cachedBluetoothDevice.getDevice().getAnonymizedAddress();
        if (groupId != -1) {
            Fragment$5$$ExternalSyntheticOutline0.m("getGroupId by CSIP profile for device: ", anonymizedAddress, "BluetoothUtils");
            return groupId;
        }
        for (LocalBluetoothProfile localBluetoothProfile : cachedBluetoothDevice.getProfiles()) {
            if (localBluetoothProfile instanceof LeAudioProfile) {
                Fragment$5$$ExternalSyntheticOutline0.m("getGroupId by LEA profile for device: ", anonymizedAddress, "BluetoothUtils");
                BluetoothDevice device = cachedBluetoothDevice.getDevice();
                BluetoothLeAudio bluetoothLeAudio = ((LeAudioProfile) localBluetoothProfile).mService;
                if (bluetoothLeAudio == null) {
                    return -1;
                }
                return bluetoothLeAudio.getGroupId(device);
            }
        }
        Fragment$5$$ExternalSyntheticOutline0.m("getGroupId return invalid id for device: ", anonymizedAddress, "BluetoothUtils");
        return -1;
    }

    public static int getIntMetaData(BluetoothDevice bluetoothDevice, int i) {
        byte[] metadata;
        if (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(i)) == null) {
            return -1;
        }
        try {
            return Integer.parseInt(new String(metadata));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static String getPrimaryGroupIdUriForBroadcast() {
        return "bluetooth_le_broadcast_fallback_active_group_id";
    }

    public static CachedBluetoothDevice getSecondaryDeviceForBroadcast(LocalBluetoothManager localBluetoothManager) {
        LocalBluetoothLeBroadcast leAudioBroadcastProfile;
        int broadcastToUnicastFallbackGroup;
        int groupId;
        if (localBluetoothManager != null && (leAudioBroadcastProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastProfile()) != null && leAudioBroadcastProfile.isEnabled(null)) {
            LeAudioProfile leAudioProfile = localBluetoothManager.getProfileManager().getLeAudioProfile();
            if (leAudioProfile == null) {
                Log.d("BluetoothUtils", "getPrimaryGroupIdForBroadcast: profile is null");
                broadcastToUnicastFallbackGroup = -1;
            } else {
                broadcastToUnicastFallbackGroup = leAudioProfile.getBroadcastToUnicastFallbackGroup();
            }
            if (broadcastToUnicastFallbackGroup != -1) {
                LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastAssistantProfile();
                CachedBluetoothDeviceManager cachedDeviceManager = localBluetoothManager.getCachedDeviceManager();
                Iterator<BluetoothDevice> it = leAudioBroadcastAssistantProfile.getAllConnectedDevices().iterator();
                while (it.hasNext()) {
                    CachedBluetoothDevice cachedBluetoothDeviceFindDevice = cachedDeviceManager.findDevice(it.next());
                    if (hasConnectedBroadcastSource(cachedBluetoothDeviceFindDevice, localBluetoothManager) && (groupId = getGroupId(cachedBluetoothDeviceFindDevice)) != -1 && groupId != broadcastToUnicastFallbackGroup) {
                        return cachedBluetoothDeviceFindDevice;
                    }
                }
            }
        }
        return null;
    }

    public static String getStringMetaData(BluetoothDevice bluetoothDevice, int i) {
        byte[] metadata;
        if (bluetoothDevice == null || (metadata = bluetoothDevice.getMetadata(i)) == null) {
            return null;
        }
        return new String(metadata);
    }

    public static boolean hasConnectedBroadcastSource(CachedBluetoothDevice cachedBluetoothDevice, LocalBluetoothManager localBluetoothManager) {
        if (cachedBluetoothDevice == null) {
            return false;
        }
        if (hasConnectedBroadcastSourceForBtDevice(cachedBluetoothDevice.getDevice(), localBluetoothManager)) {
            Log.d("BluetoothUtils", "Lead device has connected broadcast source, device = " + cachedBluetoothDevice.getDevice().getAnonymizedAddress());
            return true;
        }
        for (CachedBluetoothDevice cachedBluetoothDevice2 : cachedBluetoothDevice.getMemberDevice()) {
            if (hasConnectedBroadcastSourceForBtDevice(cachedBluetoothDevice2.getDevice(), localBluetoothManager)) {
                Log.d("BluetoothUtils", "Member device has connected broadcast source, device = " + cachedBluetoothDevice2.getDevice().getAnonymizedAddress());
                return true;
            }
        }
        return false;
    }

    public static boolean hasConnectedBroadcastSourceForBtDevice(BluetoothDevice bluetoothDevice, LocalBluetoothManager localBluetoothManager) {
        List allSources;
        if (localBluetoothManager == null) {
            Log.d("BluetoothUtils", "Skip check hasConnectedBroadcastSourceForBtDevice due to arg is null");
            return false;
        }
        LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastAssistantProfile();
        LocalBluetoothLeBroadcast leAudioBroadcastProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastProfile();
        if (bluetoothDevice == null || leAudioBroadcastAssistantProfile == null || leAudioBroadcastProfile == null) {
            Log.d("BluetoothUtils", "Skip check hasActiveLocalBroadcastSourceForBtDevice due to arg is null");
            return false;
        }
        Log.d("LocalBluetoothLeBroadcastAssistant", "getAllSources()");
        BluetoothLeBroadcastAssistant bluetoothLeBroadcastAssistant = leAudioBroadcastAssistantProfile.mService;
        if (bluetoothLeBroadcastAssistant == null) {
            Log.d("LocalBluetoothLeBroadcastAssistant", "The BluetoothLeBroadcastAssistant is null");
            allSources = new ArrayList();
        } else {
            allSources = bluetoothLeBroadcastAssistant.getAllSources(bluetoothDevice);
        }
        int latestBroadcastId = leAudioBroadcastProfile.getLatestBroadcastId();
        if (!allSources.isEmpty() && latestBroadcastId != -1) {
            Stream stream = allSources.stream();
            BluetoothUtils$$ExternalSyntheticLambda8 bluetoothUtils$$ExternalSyntheticLambda8 = new BluetoothUtils$$ExternalSyntheticLambda8();
            bluetoothUtils$$ExternalSyntheticLambda8.f$0 = latestBroadcastId;
            VarHandle.storeStoreFence();
            if (stream.anyMatch(bluetoothUtils$$ExternalSyntheticLambda8)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isActiveMediaDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        return cachedBluetoothDevice.isActiveDevice(2) || cachedBluetoothDevice.isActiveDevice(1) || cachedBluetoothDevice.isActiveDevice(21) || cachedBluetoothDevice.isActiveDevice(22);
    }

    public static boolean isAdvancedDetailsHeader(BluetoothDevice bluetoothDevice) {
        if (!DeviceConfig.getBoolean("settings_ui", "bt_advanced_header_enabled", true)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: advancedEnabled is false");
            return false;
        }
        if (getBooleanMetaData(bluetoothDevice)) {
            Log.d("BluetoothUtils", "isAdvancedDetailsHeader: untetheredHeadset is true");
            return true;
        }
        String stringMetaData = getStringMetaData(bluetoothDevice, 5);
        if ((stringMetaData == null ? null : Uri.parse(stringMetaData)) == null) {
            return false;
        }
        Log.d("BluetoothUtils", "isAdvancedDetailsHeader is true with main icon uri");
        return true;
    }

    public static boolean isAudioSharingSupported() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            String str = (String) BluetoothProperties.le_audio_dynamic_switcher_mode().orElse(PersonalityData.NONE_LIVE_CLOCK);
            ImmutableSet immutableSetConstruct = ImmutableSet.construct(2, "disabled", "unicast");
            int iIsLeAudioBroadcastSourceSupported = defaultAdapter.isLeAudioBroadcastSourceSupported();
            int iIsLeAudioBroadcastAssistantSupported = defaultAdapter.isLeAudioBroadcastAssistantSupported();
            if (iIsLeAudioBroadcastSourceSupported == 10 || (iIsLeAudioBroadcastSourceSupported == 1 && ((Boolean) BluetoothProperties.isProfileBapBroadcastSourceEnabled().orElse(Boolean.FALSE)).booleanValue() && !immutableSetConstruct.contains(str))) {
                if (iIsLeAudioBroadcastAssistantSupported != 10) {
                    if (iIsLeAudioBroadcastAssistantSupported == 1 && ((Boolean) BluetoothProperties.isProfileBapBroadcastAssistEnabled().orElse(Boolean.FALSE)).booleanValue()) {
                        if (!immutableSetConstruct.contains(str)) {
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (IllegalStateException e) {
            Log.d("BluetoothUtils", "Fail to check isAudioSharingSupported, e = ", e);
            return false;
        }
    }

    public static boolean isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, LocalBluetoothManager localBluetoothManager) {
        int i = 0;
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = (LocalBluetoothLeBroadcastAssistant) Optional.ofNullable(localBluetoothManager).map(new BluetoothUtils$$ExternalSyntheticLambda1(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(3)).orElse(null);
        LeAudioProfile leAudioProfile = (LeAudioProfile) Optional.ofNullable(localBluetoothManager).map(new BluetoothUtils$$ExternalSyntheticLambda1(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(4)).orElse(null);
        CachedBluetoothDeviceManager cachedBluetoothDeviceManager = (CachedBluetoothDeviceManager) Optional.ofNullable(localBluetoothManager).map(new BluetoothUtils$$ExternalSyntheticLambda1(5)).orElse(null);
        if (localBluetoothLeBroadcastAssistant != null && leAudioProfile != null && cachedBluetoothDeviceManager != null && !isBroadcasting(localBluetoothManager)) {
            Stream<BluetoothDevice> stream = localBluetoothLeBroadcastAssistant.getAllConnectedDevices().stream();
            BluetoothUtils$$ExternalSyntheticLambda6 bluetoothUtils$$ExternalSyntheticLambda6 = new BluetoothUtils$$ExternalSyntheticLambda6();
            bluetoothUtils$$ExternalSyntheticLambda6.f$0 = cachedBluetoothDeviceManager;
            VarHandle.storeStoreFence();
            int i2 = 2;
            Set set = (Set) stream.map(bluetoothUtils$$ExternalSyntheticLambda6).filter(new BluetoothUtils$$ExternalSyntheticLambda7(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(i2)).collect(Collectors.toSet());
            Stream<BluetoothDevice> stream2 = leAudioProfile.getActiveDevices().stream();
            BluetoothUtils$$ExternalSyntheticLambda6 bluetoothUtils$$ExternalSyntheticLambda62 = new BluetoothUtils$$ExternalSyntheticLambda6();
            bluetoothUtils$$ExternalSyntheticLambda62.f$0 = cachedBluetoothDeviceManager;
            VarHandle.storeStoreFence();
            Set set2 = (Set) stream2.map(bluetoothUtils$$ExternalSyntheticLambda62).filter(new BluetoothUtils$$ExternalSyntheticLambda7(i)).map(new BluetoothUtils$$ExternalSyntheticLambda1(i2)).collect(Collectors.toSet());
            int groupId = getGroupId(cachedBluetoothDevice);
            if (set2.size() == 1 && !set2.contains(Integer.valueOf(groupId)) && set.size() == 2 && set.contains(Integer.valueOf(groupId))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAvailableHearingDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        if (!isDeviceConnected(cachedBluetoothDevice) || !cachedBluetoothDevice.isConnectedHearingAidDevice()) {
            return false;
        }
        Log.d("BluetoothUtils", "isFilterMatched() device : " + cachedBluetoothDevice.getName() + ", the profile is connected.");
        return true;
    }

    public static boolean isAvailableMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, boolean z) {
        A2dpProfile a2dpProfile;
        char c = z ? (char) 1 : (char) 2;
        if (isDeviceConnected(cachedBluetoothDevice)) {
            if (!cachedBluetoothDevice.isConnectedAshaHearingAidDevice() && !cachedBluetoothDevice.isConnectedLeAudioDevice()) {
                if (c != 1) {
                    return c == 2 && (a2dpProfile = cachedBluetoothDevice.mProfileManager.getA2dpProfile()) != null && a2dpProfile.getConnectionStatus(cachedBluetoothDevice.mDevice) == 2;
                }
                HeadsetProfile headsetProfile = cachedBluetoothDevice.mProfileManager.getHeadsetProfile();
                return headsetProfile != null && headsetProfile.getConnectionStatus(cachedBluetoothDevice.mDevice) == 2;
            }
            Log.d("BluetoothUtils", "isFilterMatched() device : " + cachedBluetoothDevice.getName() + ", the profile is connected.");
            return true;
        }
        return false;
    }

    public static boolean isBroadcasting(LocalBluetoothManager localBluetoothManager) {
        LocalBluetoothLeBroadcast leAudioBroadcastProfile;
        return (localBluetoothManager == null || (leAudioBroadcastProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastProfile()) == null || !leAudioBroadcastProfile.isEnabled(null)) ? false : true;
    }

    public static boolean isDeviceConnected(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null) {
            return false;
        }
        BluetoothDevice device = cachedBluetoothDevice.getDevice();
        return device.getBondState() == 12 && device.isConnected();
    }

    public static boolean isExclusivelyManagedBluetoothDevice(Context context, BluetoothDevice bluetoothDevice) {
        String str;
        boolean z;
        byte[] metadata = bluetoothDevice.getMetadata(29);
        if (metadata == null) {
            Log.d("BluetoothUtils", "Bluetooth device doesn't have exclusive manager");
            str = null;
        } else {
            str = new String(metadata);
        }
        if (str == null) {
            return false;
        }
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
        if (componentNameUnflattenFromString != null) {
            str = componentNameUnflattenFromString.getPackageName();
        }
        try {
            z = context.getPackageManager().getApplicationInfo(str, 0).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("Package ", str, " is not installed/enabled", "BluetoothUtils");
            z = false;
        }
        if (!z) {
            return false;
        }
        Fragment$5$$ExternalSyntheticOutline0.m("Found exclusively managed app ", str, "BluetoothUtils");
        return true;
    }

    public static void setErrorListener(ErrorListener errorListener) {
        sErrorListener = errorListener;
    }

    public static void setTemporaryBondMetadata(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        String stringMetaData = getStringMetaData(bluetoothDevice, 25);
        String strGenerateExpressionWithTag = generateExpressionWithTag("TEMP_BOND_TYPE", "le_audio_sharing");
        if (!TextUtils.isEmpty(stringMetaData)) {
            String strExtraTagValue = extraTagValue("TEMP_BOND_TYPE", stringMetaData);
            strGenerateExpressionWithTag = TextUtils.isEmpty(strExtraTagValue) ? Bundler$$ExternalSyntheticOutline0.m(stringMetaData, strGenerateExpressionWithTag) : stringMetaData.replace(generateExpressionWithTag("TEMP_BOND_TYPE", strExtraTagValue), strGenerateExpressionWithTag);
        }
        bluetoothDevice.setMetadata(25, strGenerateExpressionWithTag.getBytes());
    }
}
