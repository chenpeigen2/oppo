package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothHapPresetInfo;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PresetUi extends ExpandableControlUi {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PresetUiListener {
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    default void setControlExpandable(boolean z) {
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    /* synthetic */ void setControlExpanded(boolean z);

    void setControlList(int i, List<BluetoothHapPresetInfo> list);

    void setListener(PresetUiListener presetUiListener);

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    /* synthetic */ void setVisible(boolean z);

    void setupControls(Set<Integer> set);
}
