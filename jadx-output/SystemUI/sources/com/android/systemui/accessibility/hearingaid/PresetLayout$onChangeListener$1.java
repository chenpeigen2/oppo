package com.android.systemui.accessibility.hearingaid;

import com.android.settingslib.bluetooth.hearingdevices.ui.PresetSpinner;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUiController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PresetLayout$onChangeListener$1 implements PresetSpinner.OnChangeListener {
    public /* synthetic */ PresetLayout this$0;

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetSpinner.OnChangeListener
    public final void onValueChange(PresetSpinner presetSpinner, int i) {
        PresetLayout presetLayout = this.this$0;
        Integer num = (Integer) presetLayout.sideToControlMap.inverse().get(presetSpinner);
        if (num != null) {
            PresetLayout.access$logMetrics(presetLayout, num.intValue());
            PresetUi.PresetUiListener presetUiListener = presetLayout.uiListener;
            if (presetUiListener != null) {
                ((PresetUiController) presetUiListener).onPresetChangedFromUi(num.intValue(), i);
            }
        }
    }
}
