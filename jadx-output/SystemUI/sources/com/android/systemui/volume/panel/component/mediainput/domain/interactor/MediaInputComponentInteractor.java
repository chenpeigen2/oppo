package com.android.systemui.volume.panel.component.mediainput.domain.interactor;

import com.android.systemui.volume.panel.component.mediainput.data.repository.MediaInputComponentRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaInputComponentInteractor {
    private final Flow currentInputDevice = FlowKt.flowOf((Object) null);

    public MediaInputComponentInteractor(MediaInputComponentRepository mediaInputComponentRepository) {
    }

    public final Flow getCurrentInputDevice() {
        return this.currentInputDevice;
    }
}
