package com.android.systemui.volume.domain.interactor;

import android.content.Context;
import com.android.systemui.volume.domain.model.VolumePanelRoute;
import com.android.systemui.volume.panel.shared.flag.VolumePanelFlag;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelNavigationInteractor {
    private final Context context;
    private final VolumePanelFlag volumePanelFlag;

    public VolumePanelNavigationInteractor(Context context, VolumePanelFlag volumePanelFlag) {
        this.context = context;
        this.volumePanelFlag = volumePanelFlag;
    }

    public final VolumePanelRoute getVolumePanelRoute() {
        this.volumePanelFlag.getClass();
        return VolumePanelRoute.COMPOSE_VOLUME_PANEL;
    }
}
