package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapPresetInfo;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.widget.Toast;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import com.android.settingslib.bluetooth.hearingdevices.PresetController;
import com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.R;
import com.android.systemui.accessibility.hearingaid.PresetLayout;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresetUiController implements PresetController.PresetControlCallback, PresetUi.PresetUiListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PresetUiController";
    private final BluetoothCallback bluetoothCallback;
    private CachedBluetoothDevice cachedDevice;
    private final Context context;
    private final CachedBluetoothDevice.Callback deviceCallback;
    private final BluetoothEventManager eventManager;
    public boolean hideUiWhenHapDisconnected;
    private final PresetController presetController;
    private final PresetUi presetLayout;
    public boolean started;
    private Toast toast;
    private final BiMap sideToDeviceMap = HashBiMap.create();
    private final Set<CachedBluetoothDevice> cachedDevices = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$-CMdbb_JP_T0KFJR1x5VBUYHiMo, reason: not valid java name */
    public static void m5357$r8$lambda$CMdbb_JP_T0KFJR1x5VBUYHiMo(PresetUiController presetUiController, Integer num, List list) {
        PresetUi presetUi = presetUiController.presetLayout;
        num.getClass();
        presetUi.setControlList(num.intValue(), list);
    }

    /* renamed from: $r8$lambda$9zGZ6iHgRhqZtM3atkFkvj4-tTE, reason: not valid java name */
    public static void m5358$r8$lambda$9zGZ6iHgRhqZtM3atkFkvj4tTE(PresetUiController presetUiController) throws Resources.NotFoundException {
        Toast toast = presetUiController.toast;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(presetUiController.context, R.string.bluetooth_hearing_aids_presets_error, 0);
        presetUiController.toast = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.show();
        }
    }

    public static void $r8$lambda$WmgsC09Uf0MJ50lsEWU78Q2dRTg(PresetUiController presetUiController) {
        presetUiController.presetLayout.setupControls(presetUiController.sideToDeviceMap.keySet());
        if (presetUiController.started) {
            presetUiController.refresh();
        }
    }

    public static void $r8$lambda$oHj_N3g6HUPHTbi7sQKoO0poJ4c(List list, List list2, PresetUiController presetUiController, BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        if (list.isEmpty() && list2.isEmpty()) {
            presetUiController.presetLayout.setVisible(false);
            return;
        }
        presetUiController.presetLayout.setVisible(true);
        if (bluetoothDevice != null && bluetoothDevice2 != null) {
            if (list.size() == list2.size()) {
                List<Pair> listZip = CollectionsKt___CollectionsKt.zip(list, list2);
                if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                    for (Pair pair : listZip) {
                        BluetoothHapPresetInfo bluetoothHapPresetInfo = (BluetoothHapPresetInfo) pair.component1();
                        BluetoothHapPresetInfo bluetoothHapPresetInfo2 = (BluetoothHapPresetInfo) pair.component2();
                        if (!Intrinsics.areEqual(bluetoothHapPresetInfo.getName(), bluetoothHapPresetInfo2.getName()) || bluetoothHapPresetInfo.getIndex() != bluetoothHapPresetInfo2.getIndex()) {
                        }
                    }
                }
            }
            presetUiController.loadDataToControl(bluetoothDevice, list, 0);
            presetUiController.loadDataToControl(bluetoothDevice2, list2, 1);
            return;
        }
        CachedBluetoothDevice cachedBluetoothDevice = presetUiController.cachedDevice;
        BluetoothDevice device = cachedBluetoothDevice != null ? cachedBluetoothDevice.getDevice() : null;
        if (device != null) {
            ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
            presetUiController.loadDataToControl(device, null, 999);
        }
    }

    public static void $r8$lambda$vHi9wbkNuLTgP5su4wTvwlLtrio(PresetUiController presetUiController, Integer num, int i) {
        PresetUi presetUi = presetUiController.presetLayout;
        num.getClass();
        ((PresetLayout) presetUi).setControlValue(num.intValue(), i);
    }

    public PresetUiController(Context context, LocalBluetoothManager localBluetoothManager, PresetUi presetUi) {
        this.context = context;
        this.presetLayout = presetUi;
        this.eventManager = localBluetoothManager.getEventManager();
        this.presetController = new PresetController(localBluetoothManager.getProfileManager(), this);
        PresetUiController$bluetoothCallback$1 presetUiController$bluetoothCallback$1 = new PresetUiController$bluetoothCallback$1();
        presetUiController$bluetoothCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bluetoothCallback = presetUiController$bluetoothCallback$1;
        PresetUiController$deviceCallback$1 presetUiController$deviceCallback$1 = new PresetUiController$deviceCallback$1();
        presetUiController$deviceCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deviceCallback = presetUiController$deviceCallback$1;
        presetUi.setListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void loadDataToControl(BluetoothDevice bluetoothDevice, List list, int i) {
        PresetUi presetUi = this.presetLayout;
        ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
        presetUi.setControlExpanded(i != 999);
        ((PresetLayout) this.presetLayout).setControlEnabled(i, this.presetController.isConnectedToHap(bluetoothDevice));
        if (list == null) {
            list = this.presetController.getPresetInfos(bluetoothDevice);
        }
        int activePreset = this.presetController.getActivePreset(bluetoothDevice);
        this.presetLayout.setControlList(i, list);
        ((PresetLayout) this.presetLayout).setControlValue(i, activePreset);
    }

    public final void loadDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        Log.d(TAG, "loadDevice, device=" + cachedBluetoothDevice);
        this.cachedDevice = cachedBluetoothDevice;
        this.sideToDeviceMap.clear();
        this.cachedDevices.clear();
        if (cachedBluetoothDevice != null) {
            Stream<LocalBluetoothProfile> stream = cachedBluetoothDevice.getProfiles().stream();
            PresetUiController$$ExternalSyntheticLambda0 presetUiController$$ExternalSyntheticLambda0 = new PresetUiController$$ExternalSyntheticLambda0();
            PresetUiController$$ExternalSyntheticLambda1 presetUiController$$ExternalSyntheticLambda1 = new PresetUiController$$ExternalSyntheticLambda1();
            presetUiController$$ExternalSyntheticLambda1.f$0 = presetUiController$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            if (!stream.noneMatch(presetUiController$$ExternalSyntheticLambda1)) {
                if (ExpandableControlUi.VALID_SIDES.contains(Integer.valueOf(cachedBluetoothDevice.getDeviceSide())) && cachedBluetoothDevice.getBondState() == 12) {
                    this.sideToDeviceMap.put(Integer.valueOf(cachedBluetoothDevice.getDeviceSide()), cachedBluetoothDevice.getDevice());
                    this.cachedDevices.add(cachedBluetoothDevice);
                }
                for (CachedBluetoothDevice cachedBluetoothDevice2 : cachedBluetoothDevice.getMemberDevice()) {
                    if (ExpandableControlUi.VALID_SIDES.contains(Integer.valueOf(cachedBluetoothDevice2.getDeviceSide())) && cachedBluetoothDevice2.getBondState() == 12) {
                        this.sideToDeviceMap.put(Integer.valueOf(cachedBluetoothDevice2.getDeviceSide()), cachedBluetoothDevice2.getDevice());
                        this.cachedDevices.add(cachedBluetoothDevice2);
                    }
                }
                Executor mainExecutor = this.context.getMainExecutor();
                PresetUiController$$ExternalSyntheticLambda2 presetUiController$$ExternalSyntheticLambda2 = new PresetUiController$$ExternalSyntheticLambda2(1);
                presetUiController$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(presetUiController$$ExternalSyntheticLambda2);
                return;
            }
        }
        Executor mainExecutor2 = this.context.getMainExecutor();
        PresetUiController$$ExternalSyntheticLambda2 presetUiController$$ExternalSyntheticLambda22 = new PresetUiController$$ExternalSyntheticLambda2(0);
        presetUiController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor2.execute(presetUiController$$ExternalSyntheticLambda22);
    }

    public final void onCommandFailedFromRemote() {
        refresh();
        Executor mainExecutor = this.context.getMainExecutor();
        PresetUiController$$ExternalSyntheticLambda2 presetUiController$$ExternalSyntheticLambda2 = new PresetUiController$$ExternalSyntheticLambda2(4);
        presetUiController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(presetUiController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.PresetController.PresetControlCallback
    public void onPresetChangedFromRemote(BluetoothDevice bluetoothDevice, int i) {
        int i2;
        if (this.sideToDeviceMap.containsValue(bluetoothDevice)) {
            if (((PresetLayout) this.presetLayout).expanded) {
                i2 = (Integer) this.sideToDeviceMap.inverse().getOrDefault(bluetoothDevice, -1);
            } else {
                ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
                i2 = 999;
            }
            Executor mainExecutor = this.context.getMainExecutor();
            PresetUiController$$ExternalSyntheticLambda8 presetUiController$$ExternalSyntheticLambda8 = new PresetUiController$$ExternalSyntheticLambda8();
            presetUiController$$ExternalSyntheticLambda8.f$0 = this;
            presetUiController$$ExternalSyntheticLambda8.f$1 = i2;
            presetUiController$$ExternalSyntheticLambda8.f$2 = i;
            VarHandle.storeStoreFence();
            mainExecutor.execute(presetUiController$$ExternalSyntheticLambda8);
        }
    }

    public final void onPresetChangedFromUi(int i, int i2) {
        ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
        if (i != 999) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) this.sideToDeviceMap.get(Integer.valueOf(i));
            if (bluetoothDevice != null) {
                this.presetController.selectPreset(bluetoothDevice, i2);
                return;
            }
            return;
        }
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
        BluetoothDevice device = cachedBluetoothDevice != null ? cachedBluetoothDevice.getDevice() : null;
        if (device != null) {
            int hapGroupId = this.presetController.getHapGroupId(device);
            if (this.presetController.supportsSynchronizedPresets(device) && hapGroupId != -1) {
                this.presetController.selectPresetForGroup(hapGroupId, i2);
                return;
            }
            for (BluetoothDevice bluetoothDevice2 : (Set) this.sideToDeviceMap.values()) {
                PresetController presetController = this.presetController;
                bluetoothDevice2.getClass();
                presetController.selectPreset(bluetoothDevice2, i2);
            }
        }
    }

    public final void onPresetGroupSelectionFailedFromRemote(int i) {
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
        BluetoothDevice device = cachedBluetoothDevice != null ? cachedBluetoothDevice.getDevice() : null;
        if (device == null || i != this.presetController.getHapGroupId(device)) {
            return;
        }
        PresetUi presetUi = this.presetLayout;
        ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
        int controlValue = ((PresetLayout) presetUi).getControlValue();
        for (BluetoothDevice bluetoothDevice : (Set) this.sideToDeviceMap.values()) {
            PresetController presetController = this.presetController;
            bluetoothDevice.getClass();
            presetController.selectPreset(bluetoothDevice, controlValue);
        }
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.PresetController.PresetControlCallback
    public void onPresetInfoChangedFromRemote(BluetoothDevice bluetoothDevice, List<BluetoothHapPresetInfo> list) {
        int i;
        if (this.sideToDeviceMap.containsValue(bluetoothDevice)) {
            if (((PresetLayout) this.presetLayout).expanded) {
                i = (Integer) this.sideToDeviceMap.inverse().getOrDefault(bluetoothDevice, -1);
            } else {
                ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
                i = 999;
            }
            Executor mainExecutor = this.context.getMainExecutor();
            PresetUiController$$ExternalSyntheticLambda4 presetUiController$$ExternalSyntheticLambda4 = new PresetUiController$$ExternalSyntheticLambda4();
            presetUiController$$ExternalSyntheticLambda4.f$0 = this;
            presetUiController$$ExternalSyntheticLambda4.f$1 = i;
            presetUiController$$ExternalSyntheticLambda4.f$2 = list;
            VarHandle.storeStoreFence();
            mainExecutor.execute(presetUiController$$ExternalSyntheticLambda4);
        }
    }

    public final void refresh() {
        Set<CachedBluetoothDevice> set = this.cachedDevices;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                List<LocalBluetoothProfile> profiles = ((CachedBluetoothDevice) it.next()).getProfiles();
                if (!(profiles instanceof Collection) || !profiles.isEmpty()) {
                    Iterator<T> it2 = profiles.iterator();
                    while (it2.hasNext()) {
                        if (((LocalBluetoothProfile) it2.next()) instanceof HapClientProfile) {
                            if (this.hideUiWhenHapDisconnected) {
                                Collection<BluetoothDevice> collectionValues = this.sideToDeviceMap.values();
                                if (!collectionValues.isEmpty()) {
                                    for (BluetoothDevice bluetoothDevice : collectionValues) {
                                        PresetController presetController = this.presetController;
                                        bluetoothDevice.getClass();
                                        if (presetController.isConnectedToHap(bluetoothDevice)) {
                                        }
                                    }
                                }
                                Executor mainExecutor = this.context.getMainExecutor();
                                PresetUiController$$ExternalSyntheticLambda2 presetUiController$$ExternalSyntheticLambda2 = new PresetUiController$$ExternalSyntheticLambda2(3);
                                presetUiController$$ExternalSyntheticLambda2.f$0 = this;
                                VarHandle.storeStoreFence();
                                mainExecutor.execute(presetUiController$$ExternalSyntheticLambda2);
                                return;
                            }
                            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) this.sideToDeviceMap.get(0);
                            BluetoothDevice bluetoothDevice3 = (BluetoothDevice) this.sideToDeviceMap.get(1);
                            List<BluetoothHapPresetInfo> presetInfos = this.presetController.getPresetInfos(bluetoothDevice2);
                            List<BluetoothHapPresetInfo> presetInfos2 = this.presetController.getPresetInfos(bluetoothDevice3);
                            Executor mainExecutor2 = this.context.getMainExecutor();
                            PresetUiController$$ExternalSyntheticLambda7 presetUiController$$ExternalSyntheticLambda7 = new PresetUiController$$ExternalSyntheticLambda7();
                            presetUiController$$ExternalSyntheticLambda7.f$0 = presetInfos;
                            presetUiController$$ExternalSyntheticLambda7.f$1 = presetInfos2;
                            presetUiController$$ExternalSyntheticLambda7.f$2 = this;
                            presetUiController$$ExternalSyntheticLambda7.f$3 = bluetoothDevice2;
                            presetUiController$$ExternalSyntheticLambda7.f$4 = bluetoothDevice3;
                            VarHandle.storeStoreFence();
                            mainExecutor2.execute(presetUiController$$ExternalSyntheticLambda7);
                            return;
                        }
                    }
                }
            }
        }
        Executor mainExecutor3 = this.context.getMainExecutor();
        PresetUiController$$ExternalSyntheticLambda2 presetUiController$$ExternalSyntheticLambda22 = new PresetUiController$$ExternalSyntheticLambda2(2);
        presetUiController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor3.execute(presetUiController$$ExternalSyntheticLambda22);
    }

    public final void setHideUiWhenHapDisconnected(boolean z) {
        this.hideUiWhenHapDisconnected = z;
    }

    public final void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        this.eventManager.registerCallback(this.bluetoothCallback);
        Iterator<T> it = this.cachedDevices.iterator();
        while (it.hasNext()) {
            ((CachedBluetoothDevice) it.next()).registerCallback(ThreadUtils.getBackgroundExecutor(), this.deviceCallback);
        }
        this.presetController.registerCallback(ThreadUtils.getBackgroundExecutor());
        refresh();
    }

    public final void stop() {
        if (this.started) {
            this.started = false;
            this.eventManager.unregisterCallback(this.bluetoothCallback);
            Iterator<T> it = this.cachedDevices.iterator();
            while (it.hasNext()) {
                ((CachedBluetoothDevice) it.next()).unregisterCallback(this.deviceCallback);
            }
            this.presetController.unregisterCallback();
        }
    }
}
