package com.android.settingslib.bluetooth.hearingdevices.metrics;

import android.content.Context;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.FrameworkStatsLog;
import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.HeadsetProfile;
import com.android.settingslib.bluetooth.HearingAidProfile;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class HearingDeviceStatsLogUtils {
    public static final HashMap HISTORY_TYPE_TO_SP_NAME_MAPPING;
    public static final Set HEARING_DEVICE_CATEGORIES = Set.of("A11yHearingDevicesUser", "A11yHearingAidsUser", "A11yLeHearingDevicesUser", "A11yLeHearingAidsUser", "A11yNewHearingDevicesUser", "A11yNewHearingAidsUser", "A11yNewLeHearingDevicesUser", "A11yNewLeHearingAidsUser");
    public static final HashMap sDeviceAddressToBondEntryMap = new HashMap();
    public static final Set sJustBondedDeviceAddressSet = new HashSet();

    static {
        HashMap map = new HashMap();
        HISTORY_TYPE_TO_SP_NAME_MAPPING = map;
        map.put(6, "bt_le_hearing_aids_paired_history");
        map.put(0, "bt_hearing_aids_paired_history");
        map.put(7, "bt_le_hearing_devices_paired_history");
        map.put(2, "bt_hearing_devices_paired_history");
        map.put(4, "bt_le_hearing_aids_connected_history");
        map.put(1, "bt_hearing_aids_connected_history");
        map.put(5, "bt_le_hearing_devices_connected_history");
        map.put(3, "bt_hearing_devices_connected_history");
    }

    public static void addCurrentTimeToHistory(int i, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (HearingDeviceStatsLogUtils.class) {
            LinkedList history = getHistory(i, context);
            if (history == null) {
                Log.w("HearingAidStatsLogUtils", "Couldn't find shared preference name matched type=" + i);
                return;
            }
            if (history.peekLast() != null && dayDifference(jCurrentTimeMillis, ((Long) history.peekLast()).longValue()) == 0) {
                Log.w("HearingAidStatsLogUtils", "Remove the earlier same day record of history type=" + i);
                history.remove(history.peekLast());
            }
            history.add(Long.valueOf(jCurrentTimeMillis));
            context.getSharedPreferences("accessibility_prefs", 0).edit().putString((String) HISTORY_TYPE_TO_SP_NAME_MAPPING.get(Integer.valueOf(i)), (String) history.stream().map(new HearingDeviceStatsLogUtils$$ExternalSyntheticLambda3()).collect(Collectors.joining(","))).apply();
        }
    }

    public static LinkedList convertToHistoryList(String str) {
        if (str == null || str.isEmpty()) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (String str2 : str.split(",")) {
            if (!str2.isEmpty()) {
                linkedList.offer(Long.valueOf(Long.parseLong(str2)));
            }
        }
        return linkedList;
    }

    public static long dayDifference(long j, long j2) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return Math.abs(ChronoUnit.DAYS.between(Instant.ofEpochMilli(j).atZone(zoneIdSystemDefault).toLocalDate(), Instant.ofEpochMilli(j2).atZone(zoneIdSystemDefault).toLocalDate()));
    }

    @VisibleForTesting
    public static HashMap<String, Integer> getDeviceAddressToBondEntryMap() {
        return sDeviceAddressToBondEntryMap;
    }

    public static Set<String> getHearingDeviceCategories() {
        return HEARING_DEVICE_CATEGORIES;
    }

    public static synchronized LinkedList getHistory(int i, Context context) {
        String str = (String) HISTORY_TYPE_TO_SP_NAME_MAPPING.get(Integer.valueOf(i));
        if (!"bt_le_hearing_aids_paired_history".equals(str) && !"bt_hearing_aids_paired_history".equals(str) && !"bt_le_hearing_devices_paired_history".equals(str) && !"bt_hearing_devices_paired_history".equals(str)) {
            if (!"bt_hearing_aids_connected_history".equals(str) && !"bt_hearing_devices_connected_history".equals(str) && !"bt_le_hearing_aids_connected_history".equals(str) && !"bt_le_hearing_devices_connected_history".equals(str)) {
                return null;
            }
            LinkedList linkedListConvertToHistoryList = convertToHistoryList(context.getSharedPreferences("accessibility_prefs", 0).getString(str, ""));
            removeRecordsBeforeDay(linkedListConvertToHistoryList, 7);
            return linkedListConvertToHistoryList;
        }
        LinkedList linkedListConvertToHistoryList2 = convertToHistoryList(context.getSharedPreferences("accessibility_prefs", 0).getString(str, ""));
        removeRecordsBeforeDay(linkedListConvertToHistoryList2, 30);
        return linkedListConvertToHistoryList2;
    }

    public static boolean isLeHearableDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        List<LocalBluetoothProfile> profiles = cachedBluetoothDevice.getProfiles();
        return profiles.stream().anyMatch(new HearingDeviceStatsLogUtils$$ExternalSyntheticLambda0(3)) && profiles.stream().noneMatch(new HearingDeviceStatsLogUtils$$ExternalSyntheticLambda0(4));
    }

    public static void logHearingAidInfo(CachedBluetoothDevice cachedBluetoothDevice) {
        String address = cachedBluetoothDevice.getAddress();
        HashMap map = sDeviceAddressToBondEntryMap;
        if (!map.containsKey(address)) {
            Log.w("HearingAidStatsLogUtils", "The device address was not found. Hearing aid device info is not logged.");
            return;
        }
        FrameworkStatsLog.write(513, cachedBluetoothDevice.getDeviceMode(), cachedBluetoothDevice.getDeviceSide(), ((Integer) map.getOrDefault(address, -1)).intValue());
        map.remove(address);
    }

    public static void removeRecordsBeforeDay(LinkedList linkedList, int i) {
        if (linkedList.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (linkedList.peekFirst() != null && dayDifference(jCurrentTimeMillis, ((Long) linkedList.peekFirst()).longValue()) >= i) {
            linkedList.poll();
        }
    }

    public static void updateHistoryIfNeeded(Context context, CachedBluetoothDevice cachedBluetoothDevice, LocalBluetoothProfile localBluetoothProfile, int i) {
        String address = cachedBluetoothDevice.getAddress();
        Set set = sJustBondedDeviceAddressSet;
        if (set.contains(address)) {
            if (cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingDeviceStatsLogUtils$$ExternalSyntheticLambda0(2))) {
                addCurrentTimeToHistory(6, context);
            } else if (cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingDeviceStatsLogUtils$$ExternalSyntheticLambda0(1))) {
                addCurrentTimeToHistory(0, context);
            } else if (isLeHearableDevice(cachedBluetoothDevice)) {
                addCurrentTimeToHistory(7, context);
            } else if (cachedBluetoothDevice.getProfiles().stream().anyMatch(new HearingDeviceStatsLogUtils$$ExternalSyntheticLambda0(0))) {
                addCurrentTimeToHistory(2, context);
            }
            set.remove(cachedBluetoothDevice.getAddress());
        }
        if (i == 2) {
            if (localBluetoothProfile instanceof HapClientProfile) {
                addCurrentTimeToHistory(4, context);
                return;
            }
            if (localBluetoothProfile instanceof HearingAidProfile) {
                addCurrentTimeToHistory(1, context);
                return;
            }
            if ((localBluetoothProfile instanceof LeAudioProfile) && isLeHearableDevice(cachedBluetoothDevice)) {
                addCurrentTimeToHistory(5, context);
            } else if ((localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof HeadsetProfile)) {
                addCurrentTimeToHistory(3, context);
            }
        }
    }
}
