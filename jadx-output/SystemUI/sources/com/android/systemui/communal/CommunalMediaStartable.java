package com.android.systemui.communal;

import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalMediaStartable implements CoreStartable {
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final MediaHost mediaHost;

    public CommunalMediaStartable(CommunalSettingsInteractor communalSettingsInteractor, MediaHost mediaHost) {
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.mediaHost = mediaHost;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        MediaHost mediaHost = this.mediaHost;
        mediaHost.setExpansion(1.0f);
        mediaHost.setExpandedMatchesParentHeight(true);
        mediaHost.setShowsOnlyActiveMedia(this.communalSettingsInteractor.isV2FlagEnabled());
        mediaHost.setFalsingProtectionNeeded(false);
        mediaHost.setDisableScrolling(true);
        mediaHost.init(4);
    }
}
