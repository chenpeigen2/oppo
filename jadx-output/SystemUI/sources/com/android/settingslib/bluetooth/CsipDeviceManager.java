package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothCsipSetCoordinator;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothUuid;
import android.content.Context;
import android.os.ParcelUuid;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CsipDeviceManager {
    public LocalBluetoothManager mBtManager;
    public List mCachedDevices;
    public Context mContext;

    public static boolean isDeviceConnected(CachedBluetoothDevice cachedBluetoothDevice) {
        if (cachedBluetoothDevice == null) {
            return false;
        }
        BluetoothDevice device = cachedBluetoothDevice.getDevice();
        return cachedBluetoothDevice.isConnected() && device.getBondState() == 12 && device.isConnected();
    }

    public static boolean isValidGroupId(int i) {
        return i != -1;
    }

    public static void log(String str) {
        Log.d("CsipDeviceManager", str);
    }

    @VisibleForTesting
    public boolean addMemberDevicesIntoMainDevice(int i, CachedBluetoothDevice cachedBluetoothDevice) {
        boolean z;
        LocalBluetoothManager localBluetoothManager = this.mBtManager;
        if (cachedBluetoothDevice == null) {
            log("addMemberDevicesIntoMainDevice: No main device. Do nothing.");
            return false;
        }
        BluetoothDevice device = cachedBluetoothDevice.getDevice();
        CachedBluetoothDevice cachedBluetoothDeviceFindMainDevice = findMainDevice(cachedBluetoothDevice);
        int i2 = 1;
        if (cachedBluetoothDeviceFindMainDevice == null) {
            z = false;
        } else {
            log("addMemberDevicesIntoMainDevice: The PreferredMainDevice have the mainDevice. Do switch relationship between the mainDeviceOfPreferredMainDevice and PreferredMainDevice");
            localBluetoothManager.getEventManager().dispatchDeviceRemoved(cachedBluetoothDeviceFindMainDevice);
            cachedBluetoothDeviceFindMainDevice.switchMemberDeviceContent(cachedBluetoothDevice);
            cachedBluetoothDeviceFindMainDevice.refresh();
            localBluetoothManager.getEventManager().dispatchDeviceAdded(cachedBluetoothDeviceFindMainDevice);
            z = true;
        }
        Stream stream = this.mCachedDevices.stream();
        CsipDeviceManager$$ExternalSyntheticLambda0 csipDeviceManager$$ExternalSyntheticLambda0 = new CsipDeviceManager$$ExternalSyntheticLambda0();
        csipDeviceManager$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        List<CachedBluetoothDevice> list = (List) stream.filter(csipDeviceManager$$ExternalSyntheticLambda0).collect(Collectors.toList());
        boolean z2 = list.size() > 1;
        CachedBluetoothDevice cachedBluetoothDeviceFindDevice = localBluetoothManager.getCachedDeviceManager().findDevice(device);
        if (z2) {
            log("addMemberDevicesIntoMainDevice: haveMultiMainDevicesInAllOfDevicesList. Combine them and also keep the preferred main device as main device.");
            for (CachedBluetoothDevice cachedBluetoothDevice2 : list) {
                if (cachedBluetoothDevice2.getDevice() != null && !cachedBluetoothDevice2.getDevice().equals(device)) {
                    Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice2.getMemberDevice();
                    for (CachedBluetoothDevice cachedBluetoothDevice3 : memberDevice) {
                        if (!cachedBluetoothDevice3.equals(cachedBluetoothDeviceFindDevice)) {
                            ((ConcurrentHashMap.KeySetView) cachedBluetoothDeviceFindDevice.mMemberDevices).add(cachedBluetoothDevice3);
                        }
                    }
                    memberDevice.clear();
                    ((ConcurrentHashMap.KeySetView) cachedBluetoothDeviceFindDevice.mMemberDevices).add(cachedBluetoothDevice2);
                    this.mCachedDevices.remove(cachedBluetoothDevice2);
                    localBluetoothManager.getEventManager().dispatchDeviceRemoved(cachedBluetoothDevice2);
                    cachedBluetoothDeviceFindDevice.refresh();
                    z = true;
                }
            }
            if (BluetoothUtils.isAudioSharingSupported()) {
                UserManager userManager = (UserManager) this.mContext.getSystemService(UserManager.class);
                if (userManager != null && userManager.isManagedProfile()) {
                    log("addMemberDevicesIntoMainDevice: skip sync source for work profile");
                } else if (BluetoothUtils.isBroadcasting(localBluetoothManager) && BluetoothUtils.hasConnectedBroadcastSource(cachedBluetoothDeviceFindDevice, localBluetoothManager)) {
                    LocalBluetoothLeBroadcast leAudioBroadcastProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastProfile();
                    BluetoothLeBroadcastMetadata latestBluetoothLeBroadcastMetadata = leAudioBroadcastProfile == null ? null : leAudioBroadcastProfile.getLatestBluetoothLeBroadcastMetadata();
                    LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile = localBluetoothManager.getProfileManager().getLeAudioBroadcastAssistantProfile();
                    if (latestBluetoothLeBroadcastMetadata != null && leAudioBroadcastAssistantProfile != null) {
                        log("addMemberDevicesIntoMainDevice: sync audio sharing source after combining the top level devices.");
                        HashSet hashSet = new HashSet();
                        hashSet.add(cachedBluetoothDeviceFindDevice);
                        hashSet.addAll(cachedBluetoothDeviceFindDevice.getMemberDevice());
                        Stream map = hashSet.stream().map(new CachedBluetoothDevice$$ExternalSyntheticLambda0(0));
                        CsipDeviceManager$$ExternalSyntheticLambda3 csipDeviceManager$$ExternalSyntheticLambda3 = new CsipDeviceManager$$ExternalSyntheticLambda3(i2);
                        csipDeviceManager$$ExternalSyntheticLambda3.f$0 = this;
                        VarHandle.storeStoreFence();
                        for (BluetoothDevice bluetoothDevice : (Set) map.filter(csipDeviceManager$$ExternalSyntheticLambda3).collect(Collectors.toSet())) {
                            log("addMemberDevicesIntoMainDevice: sync audio sharing source to " + bluetoothDevice.getAnonymizedAddress());
                            if (leAudioBroadcastAssistantProfile.getConnectionStatus(bluetoothDevice) == 2) {
                                leAudioBroadcastAssistantProfile.addSource(bluetoothDevice, latestBluetoothLeBroadcastMetadata);
                            }
                        }
                    }
                }
            }
        }
        if (z) {
            log("addMemberDevicesIntoMainDevice: After changed, CachedBluetoothDevice list: " + this.mCachedDevices);
        }
        return z;
    }

    public final CachedBluetoothDevice findMainDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        for (CachedBluetoothDevice cachedBluetoothDevice2 : this.mCachedDevices) {
            if (isValidGroupId(cachedBluetoothDevice2.getGroupId())) {
                Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice2.getMemberDevice();
                if (memberDevice.isEmpty()) {
                    continue;
                } else {
                    for (CachedBluetoothDevice cachedBluetoothDevice3 : memberDevice) {
                        if (cachedBluetoothDevice3 != null && cachedBluetoothDevice3.equals(cachedBluetoothDevice)) {
                            return cachedBluetoothDevice2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final int getBaseGroupId(BluetoothDevice bluetoothDevice) {
        CsipSetCoordinatorProfile csipSetCoordinatorProfile = this.mBtManager.getProfileManager().getCsipSetCoordinatorProfile();
        if (csipSetCoordinatorProfile == null) {
            return -1;
        }
        BluetoothCsipSetCoordinator bluetoothCsipSetCoordinator = csipSetCoordinatorProfile.mService;
        Map groupUuidMapByDevice = (bluetoothCsipSetCoordinator == null || bluetoothDevice == null) ? null : bluetoothCsipSetCoordinator.getGroupUuidMapByDevice(bluetoothDevice);
        if (groupUuidMapByDevice == null) {
            return -1;
        }
        for (Map.Entry entry : groupUuidMapByDevice.entrySet()) {
            if (((ParcelUuid) entry.getValue()).equals(BluetoothUuid.CAP)) {
                return ((Integer) entry.getKey()).intValue();
            }
        }
        return -1;
    }

    @VisibleForTesting
    public List<CachedBluetoothDevice> getGroupDevicesFromAllOfDevicesList(int i) {
        ArrayList arrayList = new ArrayList();
        if (isValidGroupId(i)) {
            for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
                if (i == cachedBluetoothDevice.getGroupId()) {
                    arrayList.add(cachedBluetoothDevice);
                    arrayList.addAll(cachedBluetoothDevice.getMemberDevice());
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.settingslib.bluetooth.CachedBluetoothDevice getPreferredMainDevice(int r7, java.util.List<com.android.settingslib.bluetooth.CachedBluetoothDevice> r8) {
        /*
            r6 = this;
            com.android.settingslib.bluetooth.LocalBluetoothManager r0 = r6.mBtManager
            r1 = 0
            if (r8 == 0) goto Lcc
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto Ld
            goto Lcc
        Ld:
            java.util.stream.Stream r2 = r8.stream()
            com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1 r3 = new com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1
            r4 = 0
            r3.<init>(r4)
            java.util.stream.Stream r2 = r2.filter(r3)
            com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1 r3 = new com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda1
            r5 = 1
            r3.<init>(r5)
            java.util.stream.Stream r2 = r2.filter(r3)
            java.util.Optional r2 = r2.findFirst()
            java.lang.Object r2 = r2.orElse(r1)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r2 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r2
            boolean r3 = isDeviceConnected(r2)
            if (r3 == 0) goto L3b
            java.lang.String r6 = "getPreferredMainDevice: The connected DUAL mode device"
            log(r6)
            return r2
        L3b:
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r3 = r0.getProfileManager()
            com.android.settingslib.bluetooth.CachedBluetoothDeviceManager r0 = r0.getCachedDeviceManager()
            com.android.settingslib.bluetooth.LeAudioProfile r3 = r3.getLeAudioProfile()
            if (r3 == 0) goto L5a
            android.bluetooth.BluetoothLeAudio r3 = r3.mService
            if (r3 != 0) goto L55
            java.lang.String r7 = "LeAudioProfile"
            java.lang.String r3 = "No service."
            android.util.Log.e(r7, r3)
            goto L5a
        L55:
            android.bluetooth.BluetoothDevice r7 = r3.getConnectedGroupLeadDevice(r7)
            goto L5b
        L5a:
            r7 = r1
        L5b:
            if (r7 == 0) goto L72
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "getPreferredMainDevice: The LeadDevice from LE profile is "
            r3.<init>(r5)
            java.lang.String r5 = r7.getAnonymizedAddress()
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            log(r3)
        L72:
            if (r7 == 0) goto L79
            com.android.settingslib.bluetooth.CachedBluetoothDevice r7 = r0.findDevice(r7)
            goto L7a
        L79:
            r7 = r1
        L7a:
            if (r7 != 0) goto L82
            java.lang.String r7 = "getPreferredMainDevice: The LeadDevice is not in the all of devices list"
            log(r7)
            goto L8e
        L82:
            boolean r0 = isDeviceConnected(r7)
            if (r0 == 0) goto L8e
            java.lang.String r6 = "getPreferredMainDevice: The connected LeadDevice from LE profile"
            log(r6)
            return r7
        L8e:
            java.util.stream.Stream r7 = r8.stream()
            com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda3 r0 = new com.android.settingslib.bluetooth.CsipDeviceManager$$ExternalSyntheticLambda3
            r0.<init>(r4)
            r0.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.stream.Stream r6 = r7.filter(r0)
            java.util.Optional r6 = r6.findFirst()
            java.lang.Object r6 = r6.orElse(r1)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r6 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r6
            if (r6 == 0) goto Lb2
            java.lang.String r7 = "getPreferredMainDevice: One of the connected devices."
            log(r7)
            return r6
        Lb2:
            if (r2 == 0) goto Lba
            java.lang.String r6 = "getPreferredMainDevice: The DUAL mode device."
            log(r6)
            return r2
        Lba:
            boolean r6 = r8.isEmpty()
            if (r6 != 0) goto Lcc
            java.lang.String r6 = "getPreferredMainDevice: One of the group devices."
            log(r6)
            java.lang.Object r6 = r8.get(r4)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r6 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r6
            return r6
        Lcc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.CsipDeviceManager.getPreferredMainDevice(int, java.util.List):com.android.settingslib.bluetooth.CachedBluetoothDevice");
    }

    public final void initCsipDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        int baseGroupId = getBaseGroupId(cachedBluetoothDevice.getDevice());
        if (isValidGroupId(baseGroupId)) {
            log("initCsipDeviceIfNeeded: " + cachedBluetoothDevice + " (group: " + baseGroupId + ")");
            cachedBluetoothDevice.setGroupId(baseGroupId);
        }
    }

    @VisibleForTesting
    public void onGroupIdChanged(int i) {
        if (isValidGroupId(i)) {
            updateRelationshipOfGroupDevices(i);
        } else {
            log("onGroupIdChanged: groupId is invalid");
        }
    }

    public boolean setMemberDeviceIfNeeded(CachedBluetoothDevice cachedBluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDevice2;
        int groupId = cachedBluetoothDevice.getGroupId();
        if (!isValidGroupId(groupId)) {
            return false;
        }
        log("getCachedDevice: groupId: " + groupId);
        int size = ((ArrayList) this.mCachedDevices).size() - 1;
        while (true) {
            if (size < 0) {
                cachedBluetoothDevice2 = null;
                break;
            }
            cachedBluetoothDevice2 = (CachedBluetoothDevice) ((ArrayList) this.mCachedDevices).get(size);
            if (cachedBluetoothDevice2.getGroupId() == groupId) {
                log("getCachedDevice: found cachedDevice with the groupId: " + cachedBluetoothDevice2.getDevice().getAnonymizedAddress());
                break;
            }
            size--;
        }
        log("setMemberDeviceIfNeeded, main: " + cachedBluetoothDevice2 + ", member: " + cachedBluetoothDevice);
        if (cachedBluetoothDevice2 == null) {
            return false;
        }
        ((ConcurrentHashMap.KeySetView) cachedBluetoothDevice2.mMemberDevices).add(cachedBluetoothDevice);
        String name = cachedBluetoothDevice2.getName();
        boolean zEquals = TextUtils.equals(name, cachedBluetoothDevice2.getAddress());
        StringBuilder sb = new StringBuilder("setMemberDeviceIfNeeded, isNameValid = ");
        sb.append(!zEquals);
        log(sb.toString());
        if (!zEquals) {
            cachedBluetoothDevice.setName(name);
        }
        return true;
    }

    public final void updateCsipDevices() {
        HashSet hashSet = new HashSet();
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
            if (!isValidGroupId(cachedBluetoothDevice.getGroupId())) {
                int baseGroupId = getBaseGroupId(cachedBluetoothDevice.getDevice());
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(baseGroupId, "updateCsipDevices: propose new group id ", " for device ");
                sbM.append(cachedBluetoothDevice.getDevice());
                log(sbM.toString());
                if (isValidGroupId(baseGroupId)) {
                    cachedBluetoothDevice.setGroupId(baseGroupId);
                    hashSet.add(Integer.valueOf(baseGroupId));
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            onGroupIdChanged(((Integer) it.next()).intValue());
        }
    }

    @VisibleForTesting
    public boolean updateRelationshipOfGroupDevices(int i) {
        if (!isValidGroupId(i)) {
            log("The device is not group.");
            return false;
        }
        log("updateRelationshipOfGroupDevices: mCachedDevices list =" + this.mCachedDevices.toString());
        List<CachedBluetoothDevice> groupDevicesFromAllOfDevicesList = getGroupDevicesFromAllOfDevicesList(i);
        CachedBluetoothDevice preferredMainDevice = getPreferredMainDevice(i, groupDevicesFromAllOfDevicesList);
        log("The preferredMainDevice= " + preferredMainDevice + " and the groupDevicesList of groupId= " + i + " =" + groupDevicesFromAllOfDevicesList);
        return addMemberDevicesIntoMainDevice(i, preferredMainDevice);
    }
}
