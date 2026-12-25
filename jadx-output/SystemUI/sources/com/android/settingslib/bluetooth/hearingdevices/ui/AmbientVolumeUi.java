package com.android.settingslib.bluetooth.hearingdevices.ui;

import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface AmbientVolumeUi extends ExpandableControlUi {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AmbientVolumeUiListener {
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    /* synthetic */ void setControlExpandable(boolean z);

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    /* synthetic */ void setControlExpanded(boolean z);

    void setListener(AmbientVolumeUiListener ambientVolumeUiListener);

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    /* synthetic */ void setVisible(boolean z);

    void setupSliders(Set<Integer> set);
}
