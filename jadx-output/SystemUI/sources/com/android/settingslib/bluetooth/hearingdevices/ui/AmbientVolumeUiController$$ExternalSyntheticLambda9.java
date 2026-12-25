package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.AudioInputControl;
import android.bluetooth.BluetoothDevice;
import android.util.ArraySet;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeSlider;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda9 implements BiConsumer {
    public /* synthetic */ AmbientVolumeUiController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        Integer num = (Integer) obj;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) obj2;
        AmbientVolumeUi ambientVolumeUi = ambientVolumeUiController.mAmbientLayout;
        AmbientVolumeController ambientVolumeController = ambientVolumeUiController.mVolumeController;
        if (((ArraySet) ambientVolumeUiController.mRangeInitializedSliderSides).contains(num)) {
            return;
        }
        List ambientControls = ambientVolumeController.getAmbientControls(bluetoothDevice);
        int i = HearingDeviceLocalDataManager.Data.$r8$clinit;
        int gainSettingMax = !ambientControls.isEmpty() ? ((AudioInputControl) ambientControls.getFirst()).getGainSettingMax() : Integer.MIN_VALUE;
        List ambientControls2 = ambientVolumeController.getAmbientControls(bluetoothDevice);
        int gainSettingMin = ambientControls2.isEmpty() ? Integer.MIN_VALUE : ((AudioInputControl) ambientControls2.getFirst()).getGainSettingMin();
        if (gainSettingMin != gainSettingMax) {
            num.intValue();
            AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) ambientVolumeUi;
            AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) ambientVolumeLayout.mSideToSliderMap.get(num);
            if (ambientVolumeSlider != null) {
                ambientVolumeSlider.setMin(gainSettingMin);
                ambientVolumeSlider.setMax(gainSettingMax);
            }
            ExpandableControlUi.Companion companion = ExpandableControlUi.Companion;
            AmbientVolumeSlider ambientVolumeSlider2 = (AmbientVolumeSlider) ambientVolumeLayout.mSideToSliderMap.get(999);
            if (ambientVolumeSlider2 != null) {
                ambientVolumeSlider2.setMin(gainSettingMin);
                ambientVolumeSlider2.setMax(gainSettingMax);
            }
            ((ArraySet) ambientVolumeUiController.mRangeInitializedSliderSides).add(num);
            ((ArraySet) ambientVolumeUiController.mRangeInitializedSliderSides).add(999);
        }
    }
}
