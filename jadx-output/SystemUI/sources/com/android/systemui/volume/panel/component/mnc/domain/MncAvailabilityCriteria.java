package com.android.systemui.volume.panel.component.mnc.domain;

import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MncAvailabilityCriteria implements ComponentAvailabilityCriteria {
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;

    public MncAvailabilityCriteria(ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
    }

    @Override // com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria
    public Flow isAvailable() {
        this.expandedAudioTileDetailsFeatureInteractor.getClass();
        return FlowKt.flowOf(Boolean.FALSE);
    }
}
