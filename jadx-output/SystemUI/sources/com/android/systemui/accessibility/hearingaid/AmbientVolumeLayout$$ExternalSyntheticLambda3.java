package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothDevice;
import android.util.ArraySet;
import android.view.View;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda12;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ AmbientVolumeLayout f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ AmbientVolumeSlider f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        int i = this.f$1;
        AmbientVolumeSlider ambientVolumeSlider = this.f$2;
        int i2 = AmbientVolumeLayout.$r8$clinit;
        ambientVolumeLayout.updateMuteStateFromSide(i);
        boolean z = ambientVolumeSlider.getMuteState() == 1;
        HearingDevicesUiEvent hearingDevicesUiEvent = z ? HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_MUTE : HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_UNMUTE;
        HearingDevicesUiEventLogger hearingDevicesUiEventLogger = ambientVolumeLayout.mUiEventLogger;
        if (hearingDevicesUiEventLogger != null) {
            hearingDevicesUiEventLogger.log(hearingDevicesUiEvent, ambientVolumeLayout.mLaunchSourceId);
        }
        AmbientVolumeUi.AmbientVolumeUiListener ambientVolumeUiListener = ambientVolumeLayout.mListener;
        if (ambientVolumeUiListener != null) {
            AmbientVolumeUiController ambientVolumeUiController = (AmbientVolumeUiController) ambientVolumeUiListener;
            ArraySet arraySet = new ArraySet();
            HashBiMap hashBiMap = ambientVolumeUiController.mSideToDeviceMap;
            if (i == 999) {
                arraySet.addAll(hashBiMap.values());
            } else {
                arraySet.add((BluetoothDevice) hashBiMap.get(Integer.valueOf(i)));
            }
            AmbientVolumeUiController$$ExternalSyntheticLambda12 ambientVolumeUiController$$ExternalSyntheticLambda12 = new AmbientVolumeUiController$$ExternalSyntheticLambda12();
            ambientVolumeUiController$$ExternalSyntheticLambda12.f$0 = ambientVolumeUiController;
            ambientVolumeUiController$$ExternalSyntheticLambda12.f$1 = z;
            VarHandle.storeStoreFence();
            arraySet.forEach(ambientVolumeUiController$$ExternalSyntheticLambda12);
        }
    }
}
