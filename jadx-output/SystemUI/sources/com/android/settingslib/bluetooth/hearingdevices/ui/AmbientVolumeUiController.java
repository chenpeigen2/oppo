package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.ArraySet;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class AmbientVolumeUiController implements AmbientVolumeUi.AmbientVolumeUiListener, BluetoothCallback, CachedBluetoothDevice.Callback {
    public AmbientVolumeUi mAmbientLayout;
    public CachedBluetoothDevice mCachedDevice;
    public Context mContext;
    public BluetoothEventManager mEventManager;
    public HearingDeviceLocalDataManager mLocalDataManager;
    public AmbientVolumeController mVolumeController;
    public Set mCachedDevices = new ArraySet();
    public HashBiMap mSideToDeviceMap = HashBiMap.create();
    public Set mRangeInitializedSliderSides = new ArraySet();
    public boolean mShowUiWhenLocalDataExist = true;
    public boolean mStarted = false;

    public static /* synthetic */ void $r8$lambda$eXdFJm9_CNsBQZG8ZOsGIYocnyA(AmbientVolumeUiController ambientVolumeUiController, int i) {
        AmbientVolumeUi ambientVolumeUi = ambientVolumeUiController.mAmbientLayout;
        ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
        if (i != ((AmbientVolumeLayout) ambientVolumeUi).getSliderMuteState(999)) {
            ambientVolumeUiController.setAmbientControlExpanded(true);
        }
    }

    public AmbientVolumeUiController(Context context, LocalBluetoothManager localBluetoothManager, AmbientVolumeUi ambientVolumeUi, AmbientVolumeController ambientVolumeController, HearingDeviceLocalDataManager hearingDeviceLocalDataManager) {
        this.mContext = context;
        this.mEventManager = localBluetoothManager.getEventManager();
        this.mAmbientLayout = ambientVolumeUi;
        this.mVolumeController = ambientVolumeController;
        this.mLocalDataManager = hearingDeviceLocalDataManager;
    }

    private void setAmbientControlExpanded(boolean z) {
        this.mAmbientLayout.setControlExpanded(z);
        HashBiMap hashBiMap = this.mSideToDeviceMap;
        AmbientVolumeUiController$$ExternalSyntheticLambda2 ambientVolumeUiController$$ExternalSyntheticLambda2 = new AmbientVolumeUiController$$ExternalSyntheticLambda2();
        ambientVolumeUiController$$ExternalSyntheticLambda2.f$0 = this;
        ambientVolumeUiController$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda2);
        this.mLocalDataManager.flush();
    }

    public final boolean isDeviceAmbientControlAvailable(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice.isConnected()) {
            AmbientVolumeController ambientVolumeController = this.mVolumeController;
            boolean zIsEmpty = ambientVolumeController.getAmbientControls(bluetoothDevice).isEmpty();
            boolean z = ambientVolumeController.mVolumeControlProfile.getConnectionStatus(bluetoothDevice) == 2;
            if (!zIsEmpty && z) {
                return true;
            }
        }
        return false;
    }

    public final void loadDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        AmbientVolumeUi ambientVolumeUi = this.mAmbientLayout;
        Log.d("AmbientVolumeUiController", "loadDevice, device=" + cachedBluetoothDevice);
        this.mCachedDevice = cachedBluetoothDevice;
        HashBiMap hashBiMap = this.mSideToDeviceMap;
        hashBiMap.clear();
        ((ArraySet) this.mCachedDevices).clear();
        if (cachedBluetoothDevice == null || !cachedBluetoothDevice.getProfiles().stream().anyMatch(new AmbientVolumeUiController$$ExternalSyntheticLambda5())) {
            ambientVolumeUi.setVisible(false);
            return;
        }
        if (ExpandableControlUi.VALID_SIDES.contains(Integer.valueOf(cachedBluetoothDevice.getDeviceSide())) && cachedBluetoothDevice.getBondState() == 12) {
            hashBiMap.put(Integer.valueOf(cachedBluetoothDevice.getDeviceSide()), cachedBluetoothDevice.getDevice());
            ((ArraySet) this.mCachedDevices).add(cachedBluetoothDevice);
        }
        for (CachedBluetoothDevice cachedBluetoothDevice2 : cachedBluetoothDevice.getMemberDevice()) {
            if (ExpandableControlUi.VALID_SIDES.contains(Integer.valueOf(cachedBluetoothDevice2.getDeviceSide())) && cachedBluetoothDevice2.getBondState() == 12) {
                hashBiMap.put(Integer.valueOf(cachedBluetoothDevice2.getDeviceSide()), cachedBluetoothDevice2.getDevice());
                ((ArraySet) this.mCachedDevices).add(cachedBluetoothDevice2);
            }
        }
        ambientVolumeUi.setControlExpandable(hashBiMap.size > 1);
        ambientVolumeUi.setupSliders(hashBiMap.keySet());
        if (this.mStarted) {
            AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
            ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            postDelayedOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda1, 1200L);
        }
    }

    public final void loadLocalDataToUi(BluetoothDevice bluetoothDevice) {
        HearingDeviceLocalDataManager.Data data = this.mLocalDataManager.get(bluetoothDevice);
        Log.d("AmbientVolumeUiController", "loadLocalDataToUi, data=" + data + ", device=" + bluetoothDevice);
        int iIntValue = ((Integer) this.mSideToDeviceMap.inverse().getOrDefault(bluetoothDevice, -1)).intValue();
        if (isDeviceAmbientControlAvailable(bluetoothDevice) && ((AmbientVolumeLayout) this.mAmbientLayout).getSliderMuteState(iIntValue) == 0) {
            setVolumeIfValid(iIntValue, data.ambient);
            ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
            setVolumeIfValid(999, data.groupAmbient);
        }
        setAmbientControlExpanded(data.ambientControlExpanded);
    }

    public final void onAmbientChanged(BluetoothDevice bluetoothDevice, int i) {
        Log.d("AmbientVolumeUiController", "onAmbientChanged, value:" + i + ", device:" + bluetoothDevice);
        HearingDeviceLocalDataManager.Data data = this.mLocalDataManager.get(bluetoothDevice);
        boolean z = ((AmbientVolumeLayout) this.mAmbientLayout).mExpanded;
        if (z && data.ambient == i) {
            return;
        }
        if (z || data.groupAmbient != i) {
            AmbientVolumeUiController$$ExternalSyntheticLambda20 ambientVolumeUiController$$ExternalSyntheticLambda20 = new AmbientVolumeUiController$$ExternalSyntheticLambda20(1);
            ambientVolumeUiController$$ExternalSyntheticLambda20.f$0 = this;
            ambientVolumeUiController$$ExternalSyntheticLambda20.f$1 = bluetoothDevice;
            ambientVolumeUiController$$ExternalSyntheticLambda20.f$2 = i;
            VarHandle.storeStoreFence();
            postOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda20);
        }
    }

    public final void onCommandFailed(BluetoothDevice bluetoothDevice) {
        Log.w("AmbientVolumeUiController", "onCommandFailed, device:" + bluetoothDevice);
        AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(2);
        ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        postOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        Set set = this.mCachedDevices;
        int i = 0;
        AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(i);
        ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        set.forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
        AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(i);
        ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        postOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda1);
    }

    public final void onDeviceLocalDataChange(String str, HearingDeviceLocalDataManager.Data data) {
        if (data == null) {
            return;
        }
        Log.d("AmbientVolumeUiController", "onDeviceLocalDataChange, address:" + str + ", data:" + data);
        Iterator it = ((HashBiMap.View) this.mSideToDeviceMap.values()).iterator();
        while (it.hasNext()) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) it.next();
            if (bluetoothDevice.getAnonymizedAddress().equals(str)) {
                AmbientVolumeUiController$$ExternalSyntheticLambda16 ambientVolumeUiController$$ExternalSyntheticLambda16 = new AmbientVolumeUiController$$ExternalSyntheticLambda16();
                ambientVolumeUiController$$ExternalSyntheticLambda16.f$0 = this;
                ambientVolumeUiController$$ExternalSyntheticLambda16.f$1 = bluetoothDevice;
                VarHandle.storeStoreFence();
                postOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda16);
                return;
            }
        }
    }

    public final void onMuteChanged(BluetoothDevice bluetoothDevice, int i) {
        Log.d("AmbientVolumeUiController", "onMuteChanged, mute:" + i + ", device:" + bluetoothDevice);
        int iIntValue = ((Integer) this.mSideToDeviceMap.inverse().getOrDefault(bluetoothDevice, -1)).intValue();
        if (((AmbientVolumeLayout) this.mAmbientLayout).getSliderMuteState(iIntValue) == i) {
            return;
        }
        AmbientVolumeUiController$$ExternalSyntheticLambda22 ambientVolumeUiController$$ExternalSyntheticLambda22 = new AmbientVolumeUiController$$ExternalSyntheticLambda22();
        ambientVolumeUiController$$ExternalSyntheticLambda22.f$0 = this;
        ambientVolumeUiController$$ExternalSyntheticLambda22.f$1 = iIntValue;
        ambientVolumeUiController$$ExternalSyntheticLambda22.f$2 = i;
        ambientVolumeUiController$$ExternalSyntheticLambda22.f$3 = bluetoothDevice;
        VarHandle.storeStoreFence();
        postOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda22);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        if (i2 == 23 && i == 2 && this.mCachedDevices.contains(cachedBluetoothDevice)) {
            AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(3);
            ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            postDelayedOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda1, 1200L);
        }
    }

    public final void postDelayedOnMainThread(Runnable runnable, long j) {
        this.mContext.getMainThreadHandler().postDelayed(runnable, j);
    }

    public final void postOnMainThread(Runnable runnable) {
        this.mContext.getMainThreadHandler().post(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refresh() {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController.refresh():void");
    }

    public void setShowUiWhenLocalDataExist(boolean z) {
        this.mShowUiWhenLocalDataExist = z;
    }

    public final void setVolumeIfValid(int i, int i2) {
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = this.mLocalDataManager;
        HashBiMap hashBiMap = this.mSideToDeviceMap;
        int i3 = HearingDeviceLocalDataManager.Data.$r8$clinit;
        if (i2 == Integer.MIN_VALUE) {
            return;
        }
        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) this.mAmbientLayout;
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) ambientVolumeLayout.mSideToSliderMap.get(Integer.valueOf(i));
        if (ambientVolumeSlider != null) {
            float f = i2;
            if (ambientVolumeSlider.getValue() != f && ambientVolumeSlider.getMin() <= f && ambientVolumeSlider.getMax() >= f) {
                ambientVolumeSlider.setValue(f);
                ambientVolumeLayout.updateVolumeIcon();
            }
        }
        ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
        if (i == 999) {
            AmbientVolumeUiController$$ExternalSyntheticLambda15 ambientVolumeUiController$$ExternalSyntheticLambda15 = new AmbientVolumeUiController$$ExternalSyntheticLambda15();
            ambientVolumeUiController$$ExternalSyntheticLambda15.f$0 = this;
            ambientVolumeUiController$$ExternalSyntheticLambda15.f$1 = i2;
            VarHandle.storeStoreFence();
            hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda15);
        } else {
            hearingDeviceLocalDataManager.updateAmbient((BluetoothDevice) hashBiMap.get(Integer.valueOf(i)), i2);
        }
        hearingDeviceLocalDataManager.flush();
    }
}
