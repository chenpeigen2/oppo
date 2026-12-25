package com.android.systemui.volume.panel.ui.composable;

import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelComposeScope {
    public final boolean isExpandedAudioTileDetailsFeatureEnabled;
    private final VolumePanelState state;

    public VolumePanelComposeScope(VolumePanelState volumePanelState, boolean z) {
        this.state = volumePanelState;
        this.isExpandedAudioTileDetailsFeatureEnabled = z;
    }

    public static /* synthetic */ void getOrientation$annotations() {
    }

    public final int getOrientation() {
        return this.state.getOrientation();
    }

    public final boolean isLargeScreen() {
        return this.state.isLargeScreen;
    }
}
