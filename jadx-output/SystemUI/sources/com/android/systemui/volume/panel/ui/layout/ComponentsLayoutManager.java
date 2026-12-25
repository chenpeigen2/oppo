package com.android.systemui.volume.panel.ui.layout;

import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelState;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ComponentsLayoutManager {
    ComponentsLayout layout(VolumePanelState volumePanelState, Collection<ComponentState> collection);
}
