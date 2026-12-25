package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothDevice;
import android.util.ArraySet;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda0;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda20;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda0 {
    public /* synthetic */ AmbientVolumeLayout f$0;

    public final void onValueChange(AmbientVolumeSlider ambientVolumeSlider, int i) {
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        Integer num = (Integer) ambientVolumeLayout.mSideToSliderMap.inverse().get(ambientVolumeSlider);
        if (num != null) {
            HearingDevicesUiEvent hearingDevicesUiEvent = num.intValue() == 999 ? HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_CHANGE_UNIFIED : HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_CHANGE_SEPARATED;
            HearingDevicesUiEventLogger hearingDevicesUiEventLogger = ambientVolumeLayout.mUiEventLogger;
            if (hearingDevicesUiEventLogger != null) {
                hearingDevicesUiEventLogger.log(hearingDevicesUiEvent, ambientVolumeLayout.mLaunchSourceId);
            }
            AmbientVolumeUi.AmbientVolumeUiListener ambientVolumeUiListener = ambientVolumeLayout.mListener;
            if (ambientVolumeUiListener != null) {
                int iIntValue = num.intValue();
                AmbientVolumeUiController ambientVolumeUiController = (AmbientVolumeUiController) ambientVolumeUiListener;
                AmbientVolumeUi ambientVolumeUi = ambientVolumeUiController.mAmbientLayout;
                ExifInterface$$ExternalSyntheticOutline1.m("onSliderValueChange: side=", iIntValue, i, ", value=", "AmbientVolumeUiController");
                ambientVolumeUiController.setVolumeIfValid(iIntValue, i);
                ArraySet arraySet = new ArraySet();
                HashBiMap hashBiMap = ambientVolumeUiController.mSideToDeviceMap;
                if (iIntValue == 999) {
                    arraySet.addAll(hashBiMap.values());
                } else {
                    arraySet.add((BluetoothDevice) hashBiMap.get(num));
                }
                int i2 = 2;
                AmbientVolumeUiController$$ExternalSyntheticLambda20 ambientVolumeUiController$$ExternalSyntheticLambda20 = new AmbientVolumeUiController$$ExternalSyntheticLambda20(i2);
                ambientVolumeUiController$$ExternalSyntheticLambda20.f$0 = ambientVolumeUiController;
                ambientVolumeUiController$$ExternalSyntheticLambda20.f$1 = arraySet;
                ambientVolumeUiController$$ExternalSyntheticLambda20.f$2 = i;
                VarHandle.storeStoreFence();
                AmbientVolumeLayout ambientVolumeLayout2 = (AmbientVolumeLayout) ambientVolumeUi;
                if (ambientVolumeLayout2.getSliderMuteState(iIntValue) != 1) {
                    ambientVolumeUiController$$ExternalSyntheticLambda20.run();
                    return;
                }
                ambientVolumeLayout2.setSliderMuteState(iIntValue, 0);
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(i2);
                ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                arraySet.forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
                ambientVolumeUiController.postDelayedOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda20, 1000L);
            }
        }
    }
}
