package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.flags.SystemPropertiesHelper;
import java.lang.invoke.VarHandle;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HearingDevicesChecker {
    public final Context mContext;
    public final LocalBluetoothManager mLocalBluetoothManager;
    public final SystemPropertiesHelper mSystemPropertiesHelper;

    public HearingDevicesChecker(Context context, LocalBluetoothManager localBluetoothManager, SystemPropertiesHelper systemPropertiesHelper) {
        this.mContext = context;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mSystemPropertiesHelper = systemPropertiesHelper;
    }

    public final boolean isAnyActiveHearingDevice() {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null || !localBluetoothManager.getBluetoothAdapter().mAdapter.isEnabled()) {
            return false;
        }
        Stream<CachedBluetoothDevice> stream = localBluetoothManager.getCachedDeviceManager().getCachedDevicesCopy().stream();
        HearingDevicesChecker$$ExternalSyntheticLambda0 hearingDevicesChecker$$ExternalSyntheticLambda0 = new HearingDevicesChecker$$ExternalSyntheticLambda0(1);
        hearingDevicesChecker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return stream.anyMatch(hearingDevicesChecker$$ExternalSyntheticLambda0);
    }

    public final boolean isAnyPairedHearingDevice() {
        int i = 0;
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null || !localBluetoothManager.getBluetoothAdapter().mAdapter.isEnabled()) {
            return false;
        }
        Stream<CachedBluetoothDevice> stream = localBluetoothManager.getCachedDeviceManager().getCachedDevicesCopy().stream();
        HearingDevicesChecker$$ExternalSyntheticLambda0 hearingDevicesChecker$$ExternalSyntheticLambda0 = new HearingDevicesChecker$$ExternalSyntheticLambda0(i);
        hearingDevicesChecker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return stream.anyMatch(hearingDevicesChecker$$ExternalSyntheticLambda0);
    }
}
